package hx;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStreamWriter;
import java.lang.reflect.Method;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Locale;

/**
 * Crash-safe target allocation for native downloader files.
 *
 * Hidden owner/assignment records beside the videos preserve the bean-to-path choice
 * across process death, even if Room has not persisted bean.path yet. Existing non-empty
 * media is never removed or overwritten; only unowned/owned 0-byte start stubs are reused
 * or cleaned up.
 */
public final class DownloadFileAllocator {
    private static final String OWNER_DIR = ".moviebox-download-targets";
    private static final Object LOCK = new Object();

    private DownloadFileAllocator() {}

    /** Entry used by the patched native DownloadUtil.s method. */
    public static File allocate(Object bean, String proposedPath) {
        if (proposedPath == null || proposedPath.length() == 0)
            return new File(proposedPath == null ? "" : proposedPath);
        File proposed = new File(proposedPath);
        String identity = identityFor(bean, proposed.getName());
        File allocated = allocateTarget(proposed.getParentFile(), proposed.getName(), identity);
        try {
            Method setter = bean.getClass().getMethod("setPath", String.class);
            setter.invoke(bean, allocated.getAbsolutePath());
        } catch (Throwable ignored) {}
        return allocated;
    }

    /** Pure-Java entry used by tests and tools. */
    public static File allocateTarget(File directory, String requestedName, String identity) {
        if (directory == null || requestedName == null || requestedName.length() == 0)
            throw new IllegalArgumentException("A target directory and filename are required");
        final String key = identity == null || identity.length() == 0
                ? "legacy:" + requestedName : identity;
        synchronized (LOCK) {
            if (!directory.exists() && !directory.mkdirs() && !directory.isDirectory())
                throw new IllegalStateException("Could not create download directory: " + directory);

            String[] name = splitName(requestedName);
            File selected = findAssigned(directory, key);
            int selectedIndex = -1;
            if (selected != null) selectedIndex = suffixIndex(name, selected.getName());
            if (selected == null) {
                for (int i = 0; i < 10000; i++) {
                    File candidate = new File(directory, filename(name, i));
                    String owner = readRecord(ownerFile(directory, candidate.getName()));
                    if (owner.length() != 0 && !key.equals(owner)) {
                        if (candidate.exists()) continue;
                        // No file remains for this stale owner; reclaim its filename.
                        ownerFile(directory, candidate.getName()).delete();
                        owner = "";
                    }
                    if (candidate.exists()) {
                        if (key.equals(owner)) {
                            selected = candidate;
                            selectedIndex = i;
                            break;
                        }
                        if (candidate.isFile() && candidate.length() == 0L && owner.length() == 0) {
                            // Adopt a legacy 0-byte stub left by the old allocator.
                            selected = candidate;
                            selectedIndex = i;
                            break;
                        }
                        continue; // preserve existing valid media
                    }
                    selected = candidate;
                    selectedIndex = i;
                    break;
                }
            }
            if (selected == null || selectedIndex < 0)
                throw new IllegalStateException("No free target name for " + requestedName);

            // Save the owner and reverse assignment before the stub exists; a crash after
            // either write is recoverable and a subsequent start chooses the same path.
            writeRecord(ownerFile(directory, selected.getName()), key);
            writeRecord(assignmentFile(directory, key), selected.getName());
            if (!selected.exists()) {
                try {
                    if (!selected.createNewFile()) {
                        // Another process won the filesystem race. Re-resolve ownership.
                        String winner = readRecord(ownerFile(directory, selected.getName()));
                        if (!key.equals(winner)) {
                            assignmentFile(directory, key).delete();
                            ownerFile(directory, selected.getName()).delete();
                            return allocateTarget(directory, requestedName, key);
                        }
                    }
                } catch (IOException e) {
                    throw new IllegalStateException("Could not create download target: " + selected, e);
                }
            }
            cleanupDuplicateStubs(directory, name, selectedIndex, selected, key);
            return selected;
        }
    }

    private static File findAssigned(File dir, String identity) {
        String basename = readRecord(assignmentFile(dir, identity));
        if (basename.length() == 0 || !basename.equals(new File(basename).getName())
                || ".".equals(basename) || "..".equals(basename)) return null;
        File target = new File(dir, basename);
        String owner = readRecord(ownerFile(dir, basename));
        if (owner.length() != 0 && !identity.equals(owner)) return null;
        return target;
    }

    private static int suffixIndex(String[] parts, String candidate) {
        for (int i = 0; i < 10000; i++) if (filename(parts, i).equals(candidate)) return i;
        return -1;
    }

    private static String identityFor(Object bean, String fallbackName) {
        String resource = value(bean, "getResourceId");
        String subject = value(bean, "getSubjectId");
        String season = value(bean, "getSe");
        String episode = value(bean, "getEp");
        String resolution = value(bean, "getResolution");
        String name = value(bean, "getFileName");
        if (name.length() == 0) name = fallbackName;
        // Signed URLs rotate and are intentionally excluded: resource/episode/quality are stable.
        String key = "v1|" + resource + "|" + subject + "|" + season + "|" + episode + "|" + resolution + "|" + name;
        if (resource.length() == 0 && subject.length() == 0) key += "|" + value(bean, "getUrl");
        return key;
    }

    private static String value(Object bean, String getter) {
        if (bean == null) return "";
        try {
            Object value = bean.getClass().getMethod(getter).invoke(bean);
            return value == null ? "" : String.valueOf(value);
        } catch (Throwable ignored) { return ""; }
    }

    private static String[] splitName(String name) {
        int dot = name.lastIndexOf('.');
        if (dot <= 0 || dot == name.length() - 1) return new String[]{name, ""};
        return new String[]{name.substring(0, dot), name.substring(dot)};
    }

    private static String filename(String[] parts, int suffix) {
        return parts[0] + (suffix == 0 ? "" : "_" + suffix) + parts[1];
    }

    private static File recordsDirectory(File directory) {
        return new File(directory, OWNER_DIR);
    }

    private static File ownerFile(File directory, String filename) {
        return new File(recordsDirectory(directory), sha256("file|" + filename) + ".owner");
    }

    private static File assignmentFile(File directory, String identity) {
        return new File(recordsDirectory(directory), sha256("identity|" + identity) + ".target");
    }

    private static String readRecord(File record) {
        if (!record.isFile()) return "";
        FileInputStream in = null;
        try {
            in = new FileInputStream(record);
            byte[] bytes = new byte[(int) Math.min(record.length(), 8192L)];
            int count = in.read(bytes);
            return count <= 0 ? "" : new String(bytes, 0, count, StandardCharsets.UTF_8);
        } catch (Throwable ignored) { return ""; }
        finally { if (in != null) try { in.close(); } catch (IOException ignored) {} }
    }

    private static void writeRecord(File record, String value) {
        File parent = record.getParentFile();
        if (!parent.exists() && !parent.mkdirs() && !parent.isDirectory())
            throw new IllegalStateException("Could not create target ownership directory: " + parent);
        if (value.equals(readRecord(record))) return;
        File temp = new File(parent, record.getName() + ".tmp");
        BufferedWriter writer = null;
        try {
            if (temp.exists()) temp.delete();
            writer = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(temp), StandardCharsets.UTF_8));
            writer.write(value);
            writer.flush();
            writer.close(); writer = null;
            if (record.exists() && !record.delete()) throw new IOException("Could not replace target record");
            if (!temp.renameTo(record)) throw new IOException("Could not atomically install target record");
        } catch (IOException e) {
            throw new IllegalStateException("Could not persist target ownership", e);
        } finally {
            if (writer != null) try { writer.close(); } catch (IOException ignored) {}
            if (temp.exists()) temp.delete();
        }
    }

    private static void cleanupDuplicateStubs(File dir, String[] name, int selectedIndex, File keep, String identity) {
        // Probe only nearby suffixes; this catches the historical _1 orphan without a
        // slow scan through thousands of absent names on the device's storage provider.
        int limit = Math.min(64, Math.max(16, selectedIndex + 1));
        for (int i = 0; i < limit; i++) {
            File candidate = new File(dir, filename(name, i));
            if (candidate.equals(keep) || !candidate.isFile() || candidate.length() != 0L) continue;
            String owner = readRecord(ownerFile(dir, candidate.getName()));
            if (owner.length() == 0 || identity.equals(owner)) {
                if (candidate.delete()) {
                    ownerFile(dir, candidate.getName()).delete();
                }
            }
        }
    }

    private static String sha256(String value) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA-256").digest(value.getBytes(StandardCharsets.UTF_8));
            StringBuilder result = new StringBuilder(digest.length * 2);
            for (byte b : digest) result.append(String.format(Locale.ROOT, "%02x", b & 0xff));
            return result.toString();
        } catch (Exception impossible) { throw new IllegalStateException(impossible); }
    }
}
