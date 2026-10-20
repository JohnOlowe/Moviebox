package hx;

/** Pure post-verification selection rules, independent of drawer visibility and Android views. */
final class HistoryMatcherNavigation {
    static final int KEEP_CURRENT = -1;
    static final int QUEUE_COMPLETE = 0;

    interface Rows {
        int size();
        int rankAt(int index);
        boolean includes(int index);
    }

    private HistoryMatcherNavigation() {}

    static int afterVerification(Rows rows, int currentRank, int savedRank,
            boolean saved, boolean currentOperation, boolean unverifiedView) {
        if (!saved || !currentOperation || !unverifiedView || currentRank != savedRank)
            return KEEP_CURRENT;
        int position = -1;
        for (int i = 0; i < rows.size(); i++) if (rows.rankAt(i) == savedRank) { position = i; break; }
        if (position < 0) return KEEP_CURRENT;
        // Use screenshot/list order, not rank arithmetic or only the 80 currently rendered rows.
        // Wrap once to an earlier unfinished item, but never reload the row just verified.
        for (int step = 1; step < rows.size(); step++) {
            int index = (position + step) % rows.size();
            if (rows.includes(index)) return rows.rankAt(index);
        }
        return QUEUE_COMPLETE;
    }

    static boolean savedSelectionMatches(DownloadHistoryManager.MatchRecord saved, String subjectId,
            int subjectType, String episodes, int quality) {
        return saved != null && saved.userConfirmed && !saved.markedRemoved
                && subjectId != null && !subjectId.isEmpty() && !subjectId.startsWith("ported_")
                && subjectId.equals(saved.subjectId) && saved.matchedSubjectType == subjectType
                && (subjectType != 2 || episodes != null && episodes.equals(saved.selectedEpisodesSpec))
                && (subjectType != 1 || quality <= 0 || saved.selectedMovieResolution == quality);
    }
}
