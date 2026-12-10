package hx;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.LinkedHashMap;
import java.util.Map;

/** Carries exact per-file catalog metadata across the detail -> download-popup API boundary. */
final class DownloadResourceMetadata {
    interface Routes {
        long knownLength(String subjectId, int se, int ep, int quality);
        String url(String subjectId, int se, int ep, int quality, long size, String origin);
    }

    private static final long TTL_MS = 10 * 60 * 1000L;
    private static final Map<String, Entry> FILES = new LinkedHashMap<String, Entry>(128, 0.75f, true) {
        @Override protected boolean removeEldestEntry(Map.Entry<String, DownloadResourceMetadata.Entry> e) { return size() > 2048; }
    };
    private static final Map<String, Subject> SUBJECTS = new LinkedHashMap<String, Subject>(64, 0.75f, true) {
        @Override protected boolean removeEldestEntry(Map.Entry<String, Subject> e) { return size() > 256; }
    };

    private static final class Subject {
        int type;
        long duration;
        long time = System.currentTimeMillis();
    }
    private static final class Entry {
        String id, origin;
        int se, ep, quality;
        long size, time = System.currentTimeMillis();
        boolean ambiguous;
    }

    private DownloadResourceMetadata() {}

    static void observeSubject(String raw, String fallbackSubjectId) {
        if (raw == null || !raw.contains("resourceDetectors")) return;
        try {
            JSONObject root = new JSONObject(raw);
            if (root.has("code") && !"0".equals(root.optString("code", ""))) return;
            observe(root.opt("data") == null ? root : root.opt("data"), text(fallbackSubjectId), 0, -1, -1, 0, new int[]{2048});
        } catch (Exception ignored) { /* Incomplete catalog data is not evidence. */ }
    }

    private static void observe(Object node, String parentId, int parentType, int parentSe, int parentEp,
                                int depth, int[] budget) throws Exception {
        if (depth > 12 || --budget[0] < 0) return;
        if (node instanceof JSONArray) {
            JSONArray array = (JSONArray) node;
            for (int i = 0; i < array.length() && budget[0] > 0; i++)
                observe(array.opt(i), parentId, parentType, parentSe, parentEp, depth + 1, budget);
            return;
        }
        if (!(node instanceof JSONObject)) return;
        JSONObject object = (JSONObject) node;
        String sid = object.optString("subjectId", parentId);
        int type = object.optInt("subjectType", parentType);
        JSONObject nestedSubject = object.optJSONObject("subject");
        if (sid.isEmpty() && nestedSubject != null) sid = nestedSubject.optString("subjectId", "");
        if (type <= 0 && nestedSubject != null) type = nestedSubject.optInt("subjectType", 0);
        int singleMovieQuality = (type == 1 || (nestedSubject != null && nestedSubject.optInt("subjectType", 0) == 1))
                ? singleDeclaredQuality(object, nestedSubject) : 0;
        int se = object.has("se") ? object.optInt("se", parentSe) : parentSe;
        int ep = object.has("ep") ? object.optInt("ep", parentEp) : parentEp;
        JSONArray detectors = object.optJSONArray("resourceDetectors");
        if (!sid.isEmpty() && detectors != null) {
            Subject info = new Subject();
            info.type = type;
            if (info.type <= 0 && detectors.length() > 0 && detectors.optJSONObject(0) != null) {
                int detectorType = detectors.optJSONObject(0).optInt("type", -1);
                if (detectorType == 0 || detectorType == 1) info.type = detectorType + 1;
            }
            info.duration = object.optLong("durationSeconds", nestedSubject != null ? nestedSubject.optLong("duration", 0) : 0);
            synchronized (DownloadResourceMetadata.class) {
                Subject previous = SUBJECTS.get(sid);
                if (info.type <= 0 && previous != null) info.type = previous.type;
                if (info.duration <= 0 && previous != null) info.duration = previous.duration;
                SUBJECTS.put(sid, info);
            }
            for (int i = 0; i < detectors.length(); i++) {
                JSONObject detector = detectors.optJSONObject(i);
                if (detector == null) continue;
                // Detector type is 0=movie / 1=series, unlike subjectType's 1 / 2.
                int kind = info.type > 0 ? info.type : detector.has("type") ? detector.optInt("type", -2) + 1 : 0;
                int detectorSe = detector.has("se") ? detector.optInt("se", se) : se;
                int detectorEp = detector.has("ep") ? detector.optInt("ep", ep) : ep;
                // Some normal search/detail responses expose only the selected detector, with
                // firstSize/resourceId/downloadUrl instead of resolutionList[]. Cache it as the
                // exact file when its enclosing season/episode or single-quality movie supplies coordinates.
                JSONObject direct = new JSONObject(detector.toString());
                if (!direct.has("size")) {
                    long sz = direct.optLong("firstSize", 0);
                    if (sz <= 1 && direct.optInt("totalEpisode", 0) == 1) sz = direct.optLong("totalSize", 0);
                    if (sz > 0) direct.put("size", sz);
                }
                JSONArray variants = detector.optJSONArray("resolutionList");
                if (direct.optInt("resolution", 0) <= 0 && kind == 1 && singleMovieQuality > 0
                        && detectors.length() == 1 && (variants == null || variants.length() == 0)) {
                    direct.put("resolution", singleMovieQuality);
                }
                remember(sid, kind, direct, detectorSe, detectorEp);
                if (variants != null) for (int j = 0; j < variants.length(); j++) {
                    remember(sid, kind, variants.optJSONObject(j), detectorSe, detectorEp);
                }
            }
        }
        JSONArray names = object.names();
        if (names == null) return;
        for (int i = 0; i < names.length() && budget[0] > 0; i++) {
            String name = names.optString(i, "");
            if (!"resourceDetectors".equals(name))
                observe(object.opt(name), sid, type, se, ep, depth + 1, budget);
        }
    }

    private static synchronized void remember(String sid, int type, JSONObject item, int inheritedSe, int inheritedEp) {
        if (item == null || !sid.equals(item.optString("subjectId", sid))) return;
        Entry entry = new Entry();
        entry.quality = item.optInt("resolution", 0);
        entry.size = item.optLong("size", 0);
        entry.se = item.has("se") ? item.optInt("se", inheritedSe) : inheritedSe >= 0 ? inheritedSe : type == 1 ? 0 : -1;
        entry.ep = item.has("ep") ? item.optInt("ep", inheritedEp) : inheritedEp >= 0 ? inheritedEp : type == 1 ? 0 : -1;
        entry.id = item.optString("resourceId", "");
        entry.origin = DashServer.unwrapOrigin(link(item));
        if (entry.quality <= 0 || entry.size <= 1 || entry.se < 0 || entry.ep < 0
                || (type == 2 && (entry.se <= 0 || entry.ep <= 0))) return;
        if (!entry.id.isEmpty()) {
            String key = idKey(sid, entry.id, entry.quality);
            Entry old = fresh(FILES.get(key));
            if (old != null && (old.ambiguous || old.se != entry.se || old.ep != entry.ep)) {
                Entry ambiguous = new Entry(); ambiguous.ambiguous = true; FILES.put(key, ambiguous);
            } else FILES.put(key, entry);
            String identity = sid + ":identity:" + entry.id;
            Entry previous = fresh(FILES.get(identity));
            if (previous != null && (previous.ambiguous || previous.quality != entry.quality
                    || previous.se != entry.se || previous.ep != entry.ep)) {
                Entry ambiguous = new Entry(); ambiguous.ambiguous = true; FILES.put(identity, ambiguous);
            } else FILES.put(identity, entry);
        }
        if (entry.se >= 0 && entry.ep >= 0) {
            String key = fileKey(sid, entry.se, entry.ep, entry.quality);
            Entry old = fresh(FILES.get(key));
            if (old != null && (old.ambiguous || (!old.id.equals(entry.id) && old.size != entry.size))) {
                Entry ambiguous = new Entry();
                ambiguous.ambiguous = true;
                FILES.put(key, ambiguous);
            } else FILES.put(key, entry);
        }
    }

    private static Entry fresh(Entry entry) {
        return entry != null && System.currentTimeMillis() - entry.time < TTL_MS ? entry : null;
    }
    private static synchronized Entry lookup(String sid, String id, int se, int ep, int quality) {
        Entry entry = id.isEmpty() ? null : fresh(FILES.get(idKey(sid, id, quality)));
        if (entry != null && ((se >= 0 && entry.se != se) || (ep >= 0 && entry.ep != ep))) entry = null;
        if (entry == null && se >= 0 && ep >= 0) entry = fresh(FILES.get(fileKey(sid, se, ep, quality)));
        return entry == null || entry.ambiguous ? null : entry;
    }
    private static synchronized Entry identity(String sid, String id) {
        Entry entry = fresh(FILES.get(sid + ":identity:" + id));
        return entry != null && !entry.ambiguous ? entry : null;
    }
    private static String idKey(String sid, String id, int quality) { return sid + ":id:" + id + ":" + quality; }
    private static String fileKey(String sid, int se, int ep, int quality) { return sid + ":file:" + se + ":" + ep + ":" + quality; }
    private static String text(String s) { return s == null ? "" : s; }

    static synchronized int subjectType(String sid) {
        Subject subject = SUBJECTS.get(sid);
        return subject != null && System.currentTimeMillis() - subject.time < TTL_MS ? subject.type : 0;
    }
    static synchronized long expectedDuration(String sid) {
        Subject subject = SUBJECTS.get(sid);
        // A series' aggregate duration is not an individual episode's duration.
        return subject != null && subject.type == 1 && System.currentTimeMillis() - subject.time < TTL_MS ? subject.duration : 0;
    }

    static int rewriteResources(JSONObject data, String sid, int requestedQuality, int requestedSe,
                                int requestedEp, Routes routes) throws Exception {
        int type = data.optInt("subjectType", subjectType(sid));
        if (type <= 0) type = subjectType(sid);
        int quality = data.optInt("resolution", requestedQuality);
        if (quality <= 0) quality = requestedQuality;
        int se = data.optInt("se", type == 1 ? 0 : requestedSe);
        int ep = data.optInt("ep", type == 1 ? 0 : requestedEp);
        int changed = 0;
        JSONArray list = data.optJSONArray("list");
        // Before anything is rewritten: this answer is a list of real download rows, with real
        // signed links and real sizes. Keep them, so the byte path has rows even when our own
        // copy of the same call comes back empty.
        if (list != null) DownloadResourceDoor.observe(sid, list);
        if (list != null) for (int i = 0; i < list.length(); i++) {
            JSONObject row = list.optJSONObject(i);
            if (row != null) changed += routeItem(sid, row, quality, se, ep, routes);
        }
        if (type == 1 && list != null && list.length() == 1 && data.optInt("totalEpisode", 1) <= 1) {
            JSONObject single = list.optJSONObject(0);
            long singleTotal = data.optLong("totalSize", 0);
            if (single != null && single.optLong("size", 0) <= 1 && singleTotal > 1
                    && single.optInt("se", 0) == 0 && single.optInt("ep", 0) == 0
                    && single.optInt("resolution", 0) > 0) {
                int sq = single.optInt("resolution", 0);
                String origin = DashServer.unwrapOrigin(single.optString("resourceLink", ""));
                single.put("size", singleTotal);
                single.put("resourceLink", routes.url(sid, 0, 0, sq, singleTotal, origin));
                changed++;
            }
        }
        int pruned = pruneUnservable(data, sid);
        if (pruned > 0) changed += pruned;
        // The popup uses collectionResolutions.averageSize, not just list[].size.
        // Only a standalone movie has a per-quality single-file size. Never divide series totals.
        if (type == 1) {
            JSONArray choices = data.optJSONArray("collectionResolutions");
            if (choices != null) for (int i = 0; i < choices.length(); i++) {
                JSONObject choice = choices.optJSONObject(i);
                if (choice == null) continue;
                int q = choice.optInt("resolution", 0);
                Entry known = lookup(sid, "", 0, 0, q);
                long size = routes.knownLength(sid, 0, 0, q);
                if (size <= 1 && known != null) size = known.size;
                if (size > 1) { choice.put("averageSize", size); changed++; }
                else if (hasUnresolvedNotice(list)) { choice.put("averageSize", 0); changed++; }
            }
        }
        return changed;
    }

    /**
     * Remove rows for qualities the catalogue does not actually have.
     *
     * "Why are some of the qualities still not available?" - because they were offered by a
     * manifest ladder that does not exist. The download list is the authority on what can be
     * fetched, so a quality it does not carry is not offered at 0 B or at a size that will not
     * arrive; it is not offered at all. Rows for coordinates the list says nothing about (a page
     * holds ten episodes) are left alone.
     */
    /**
     * Say which chips the list disagrees with - but keep them.
     *
     * fix10 deleted them, and the field log for fix11 shows what that costs: the San Andreas sheet
     * offers 360p and 480p to the list, so the 720p and 1080p chips disappeared from the popup and
     * the only qualities left were the two the list happens to carry. A thin list is not proof that
     * higher qualities do not exist - the 1080p file for that very film was fetched by hand and
     * answered 206 with 1,000,156,881 bytes. Deleting a chip is a worse answer than offering it and
     * serving what is available, so this now only records the disagreement.
     */
    static int pruneUnservable(JSONObject data, String sid) {
        if (data == null) return 0;
        JSONArray list = data.optJSONArray("list");
        if (list == null || list.length() == 0) return 0;
        StringBuilder missing = new StringBuilder();
        int disagree = 0;
        for (int i = 0; i < list.length(); i++) {
            JSONObject row = list.optJSONObject(i);
            if (row == null) continue;
            int se = row.optInt("se", -1);
            int ep = row.optInt("ep", -1);
            int quality = row.optInt("resolution", 0);
            if (se < 0 || ep < 0 || quality <= 0) continue;
            java.util.Set<Integer> available = DownloadResourceDoor.availableQualities(sid, se, ep);
            if (available == null || available.isEmpty() || available.contains(quality)) continue;
            disagree++;
            if (missing.length() > 0) missing.append(", ");
            missing.append(quality).append("p");
        }
        if (disagree == 0) return 0;
        try {
            DashServer.logI("DashServer routeF keeps " + disagree + " chip(s) the list omits for "
                    + sid + ": " + missing);
        } catch (Throwable ignored) {
        }
        return 0;
    }

    static int routeItem(String sid, JSONObject item, int parentQuality, int parentSe,
                         int parentEp, Routes routes) throws Exception {
        if (!sid.equals(item.optString("subjectId", sid))) return 0;
        Entry identity = identity(sid, item.optString("resourceId", ""));
        int quality = item.optInt("resolution", 0);
        if (quality <= 0) quality = identity != null ? identity.quality : parentQuality;
        int se = item.optInt("se", parentSe), ep = item.optInt("ep", parentEp);
        int changed = 0;
        for (String key : new String[]{"resolutions", "resolutionList"}) {
            JSONArray variants = item.optJSONArray(key);
            if (variants != null) for (int i = 0; i < variants.length(); i++) {
                JSONObject child = variants.optJSONObject(i);
                if (child != null) changed += routeItem(sid, child, quality, se, ep, routes);
            }
        }
        String original = link(item);
        if (original.isEmpty()) return changed;
        Entry known = lookup(sid, item.optString("resourceId", ""), se, ep, quality);
        if (known != null) {
            if (se < 0) se = known.se;
            if (ep < 0) ep = known.ep;
        }
        if (quality <= 0 || se < 0 || ep < 0) {
            // Do not relabel an unknown episode/quality as movie 0:0 / 720p.
            if (DashServer.isPlaceholderUrl(original)) {
                item.put("resourceLink", ""); item.put("size", 0); return changed + 1;
            }
            return changed;
        }
        long size = item.optLong("size", 0);
        original = DashServer.unwrapOrigin(original);
        boolean placeholder = DashServer.isPlaceholderUrl(original);
        // An opaque new notice URL may not match the known notice hashes. A drastic size
        // collapse against this exact catalog file is not evidence of a real smaller movie.
        boolean collapsed = known != null && size > 1 && size < known.size / 8;
        if (known != null && (placeholder || size <= 1 || collapsed)) {
            size = known.size;
            if (!known.origin.isEmpty() && !DashServer.isPlaceholderUrl(known.origin)) original = known.origin;
        } else if (placeholder) size = 0; // Unknown is safer than a notice clip's byte count.
        long exact = routes.knownLength(sid, se, ep, quality);
        if (exact > 1) size = exact;
        if (size <= 1) size = 0;
        item.put("resolution", quality);
        item.put("se", se); item.put("ep", ep);
        item.put("size", size);
        item.put("resourceLink", routes.url(sid, se, ep, quality, size, original));
        return changed + 1;
    }

    private static boolean hasUnresolvedNotice(JSONArray list) {
        if (list == null) return false;
        for (int i = 0; i < list.length(); i++) {
            JSONObject item = list.optJSONObject(i);
            if (item != null && item.optLong("size", 0) <= 1 && DashServer.isPlaceholderUrl(link(item))) return true;
        }
        return false;
    }

    private static int singleDeclaredQuality(JSONObject data, JSONObject subject) {
        int found = 0;
        JSONArray[] arrays = new JSONArray[]{
                data != null ? data.optJSONArray("collectionResolutions") : null,
                data != null ? data.optJSONArray("resolutions") : null,
                subject != null ? subject.optJSONArray("collectionResolutions") : null,
                subject != null ? subject.optJSONArray("resolutions") : null
        };
        for (JSONArray arr : arrays) {
            if (arr == null) continue;
            for (int i = 0; i < arr.length(); i++) {
                JSONObject o = arr.optJSONObject(i);
                int q = o != null ? o.optInt("resolution", 0) : arr.optInt(i, 0);
                if (q <= 0) continue;
                if (found == 0) found = q;
                else if (found != q) return 0;
            }
        }
        return found;
    }

    static String link(JSONObject item) {
        String dl = item.optString("downloadUrl", "");
        if (!dl.isEmpty() && !DashServer.isPlaceholderUrl(dl)) return dl;
        for (String name : new String[]{"resourceLink", "downloadUrl", "url"}) {
            String link = item.optString(name, "");
            if (!link.isEmpty()) return link;
        }
        return "";
    }

    static synchronized void clear() { FILES.clear(); SUBJECTS.clear(); }
}
