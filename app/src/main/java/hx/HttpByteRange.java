package hx;

/** A single HTTP byte range. GET bytes=0- is a body request, not a size probe. */
final class HttpByteRange {
    final long start, end, total;
    final boolean partial;

    private HttpByteRange(long start, long end, long total, boolean partial) {
        this.start = start; this.end = end; this.total = total; this.partial = partial;
    }

    long length() { return end - start + 1; }
    String contentRange() { return "bytes " + start + "-" + end + "/" + total; }

    static HttpByteRange parse(String header, long total, boolean head) {
        if (total <= 0) return null;
        if (head || header == null || header.trim().isEmpty()) return new HttpByteRange(0, total - 1, total, false);
        String value = header.trim();
        if (!value.regionMatches(true, 0, "bytes=", 0, 6)) return null;
        value = value.substring(6).trim();
        int dash = value.indexOf('-');
        if (dash < 0 || value.indexOf(',') >= 0 || value.indexOf('-', dash + 1) >= 0) return null;
        try {
            if (dash == 0) {
                long suffix = Long.parseLong(value.substring(1).trim());
                return suffix > 0 ? new HttpByteRange(Math.max(0, total - suffix), total - 1, total, true) : null;
            }
            long start = Long.parseLong(value.substring(0, dash).trim());
            String tail = value.substring(dash + 1).trim();
            long end = tail.isEmpty() ? total - 1 : Math.min(Long.parseLong(tail), total - 1);
            return start >= 0 && start < total && end >= start ? new HttpByteRange(start, end, total, true) : null;
        } catch (NumberFormatException e) { return null; }
    }

    /** Content-Length on a one-byte probe is 1; the complete object's length is after '/'. */
    static long totalFromContentRange(String header) {
        if (header == null || !header.regionMatches(true, 0, "bytes ", 0, 6)) return -1;
        int slash = header.lastIndexOf('/');
        if (slash < 0) return -1;
        try {
            long total = Long.parseLong(header.substring(slash + 1).trim());
            String range = header.substring(6, slash).trim();
            int dash = range.indexOf('-');
            if (dash < 1) return -1;
            long start = Long.parseLong(range.substring(0, dash));
            long end = Long.parseLong(range.substring(dash + 1));
            return total > 0 && start >= 0 && end >= start && end < total ? total : -1;
        } catch (NumberFormatException e) { return -1; }
    }

    boolean matchesContentRange(String header) {
        return header != null && header.trim().equals(contentRange());
    }
}
