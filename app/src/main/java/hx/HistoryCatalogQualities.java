package hx;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/** Immutable quality choices shared by candidate cards and the match-confirmation dialog. */
final class HistoryCatalogQualities {
    static final HistoryCatalogQualities EMPTY = new HistoryCatalogQualities(Collections.<Integer, Choice>emptyMap());

    static final class Choice {
        final int resolution;
        final long size;
        final boolean average, conflicting;
        Choice(int resolution, long size, boolean average) { this(resolution, size, average, false); }
        private Choice(int resolution, long size, boolean average, boolean conflicting) {
            this.resolution = resolution; this.size = size > 1 ? size : 0; this.average = average; this.conflicting = conflicting;
        }
        String label() {
            return resolution + "P" + (size > 0 ? " · " + DownloadHistoryManager.formatBytes(size) + (average ? " avg" : "") : "");
        }
    }

    private final Map<Integer, Choice> values;
    private HistoryCatalogQualities(Map<Integer, Choice> choices) {
        TreeMap<Integer, Choice> copy = new TreeMap<Integer, Choice>(Collections.reverseOrder());
        copy.putAll(choices); values = Collections.unmodifiableMap(copy);
    }
    boolean isEmpty() { return values.isEmpty(); }
    boolean hasMissingSizes() {
        for (Choice choice : values.values()) if (choice.size <= 1 || choice.conflicting) return true;
        return false;
    }
    List<Choice> choices() { return Collections.unmodifiableList(new ArrayList<Choice>(values.values())); }
    Choice get(int quality) { return values.get(Integer.valueOf(quality)); }
    String summary() {
        StringBuilder text = new StringBuilder();
        for (Choice choice : values.values()) {
            if (text.length() > 0) text.append(" · ");
            text.append(choice.resolution).append("P");
            if (choice.size > 0) text.append(": ").append(DownloadHistoryManager.formatBytes(choice.size)).append(choice.average ? " avg" : "");
        }
        return text.toString();
    }

    HistoryCatalogQualities merge(HistoryCatalogQualities other) {
        if (other == null || other.isEmpty()) return this;
        Map<Integer, Choice> merged = new TreeMap<Integer, Choice>(values);
        for (Choice choice : other.values.values()) {
            Choice old = merged.get(choice.resolution);
            if (old != null && old.conflicting && !(choice.average && choice.size > 0)) continue;
            if (old == null || old.size <= 0 || (choice.size > 0 && (old.average || !choice.average))) merged.put(choice.resolution, choice);
        }
        return new HistoryCatalogQualities(merged);
    }

    static HistoryCatalogQualities parse(String raw, String subjectId) {
        if (raw == null || raw.isEmpty() || subjectId == null || subjectId.isEmpty()) return EMPTY;
        try {
            JSONObject root = new JSONObject(raw);
            if (root.has("code") && !"0".equals(root.optString("code", ""))) return EMPTY;
            Object data = root.opt("data");
            Map<Integer, Choice> choices = new TreeMap<Integer, Choice>();
            read(data == null ? root : data, subjectId, subjectId, 0, false, 0, choices, new int[]{2048});
            return choices.isEmpty() ? EMPTY : new HistoryCatalogQualities(choices);
        } catch (Exception e) { return EMPTY; }
    }

    private static void read(Object node, String expected, String owner, int inheritedQuality,
                             boolean declaration, int depth, Map<Integer, Choice> out, int[] budget) {
        if (depth > 10 || --budget[0] < 0) return;
        if (node instanceof JSONArray) {
            JSONArray array = (JSONArray) node;
            for (int i = 0; i < array.length() && budget[0] > 0; i++) {
                Object value = array.opt(i);
                if (declaration && value instanceof Number) add(out, ((Number) value).intValue(), 0, false);
                else if (declaration && value instanceof String && ((String) value).matches("[0-9]{2,4}")) {
                    add(out, Integer.parseInt((String) value), 0, false);
                } else read(value, expected, owner, inheritedQuality, declaration, depth + 1, out, budget);
            }
            return;
        }
        if (!(node instanceof JSONObject)) return;
        JSONObject item = (JSONObject) node;
        String sid = item.optString("subjectId", owner);
        if (!expected.equals(sid)) return;
        int quality = item.optInt("resolution", inheritedQuality);
        if (quality > 0 && (item.has("size") || item.has("averageSize") || declaration)) {
            long bytes = item.optLong("size", 0);
            boolean average = bytes <= 1 && item.has("averageSize");
            if (average) bytes = item.optLong("averageSize", 0);
            add(out, quality, bytes, average);
        }
        // No arbitrary recursive walk into recommendations, trailers, or another movie's records.
        for (String key : new String[]{"subject", "resourceDetectors", "resolutionList", "resolutions", "list", "items", "downloads", "collectionResolutions"}) {
            Object child = item.opt(key);
            if (child instanceof JSONObject || child instanceof JSONArray) {
                read(child, expected, sid, quality, ("collectionResolutions".equals(key) || "resolutionList".equals(key) || "resolutions".equals(key)), depth + 1, out, budget);
            }
        }
    }

    private static void add(Map<Integer, Choice> values, int quality, long bytes, boolean average) {
        if (quality <= 0) return;
        Choice old = values.get(quality), next = new Choice(quality, bytes, average);
        if (old != null && old.conflicting && !(average && next.size > 0)) return;
        if (old == null || old.size <= 0 || (next.size > 0 && old.average && !next.average)) values.put(quality, next);
        else if (old.size > 0 && next.size > 0 && !old.average && !next.average && old.size != next.size) {
            // Several episodes/releases at one quality do not have a single per-file byte count.
            values.put(quality, new Choice(quality, 0, false, true));
        }
    }
}
