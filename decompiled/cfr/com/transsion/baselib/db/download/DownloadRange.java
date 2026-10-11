/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.download;

public final class DownloadRange {
    private long end;
    private volatile boolean isDownloading;
    private volatile long progress;
    private int rangeId;
    private boolean reDownload;
    private String resourceId;
    private long start;
    private int threadId;
    private int threadIndex;

    public final boolean contains(long l8) {
        long l9;
        long l10 = this.start;
        long l11 = this.end;
        long l12 = l8 == l11 ? 0 : (l8 < l11 ? -1 : 1);
        boolean bl = false;
        if (l12 <= 0 && (l9 = l10 == l8 ? 0 : (l10 < l8 ? -1 : 1)) <= 0) {
            bl = true;
        }
        return bl;
    }

    public final long getEnd() {
        return this.end;
    }

    public final long getProgress() {
        return this.progress;
    }

    public final int getRangeId() {
        return this.rangeId;
    }

    public final long getRangeSize() {
        long l8 = this.end;
        long l9 = this.start;
        return l8 - l9 + 1L;
    }

    public final boolean getReDownload() {
        return this.reDownload;
    }

    public final String getResourceId() {
        return this.resourceId;
    }

    public final long getStart() {
        return this.start;
    }

    public final int getThreadId() {
        return this.threadId;
    }

    public final int getThreadIndex() {
        return this.threadIndex;
    }

    public final boolean isDownloading() {
        return this.isDownloading;
    }

    public final boolean isRangeDownloadSuccess() {
        long l8 = this.progress;
        long l9 = this.end;
        long l10 = this.start;
        long l11 = l8 - (l9 -= l10);
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        l12 = l12 > 0 ? (long)1 : (long)0;
        return (boolean)l12;
    }

    public final void setDownloading(boolean bl) {
        this.isDownloading = bl;
    }

    public final void setEnd(long l8) {
        this.end = l8;
    }

    public final void setProgress(long l8) {
        this.progress = l8;
    }

    public final void setRangeId(int n8) {
        this.rangeId = n8;
    }

    public final void setReDownload(boolean bl) {
        this.reDownload = bl;
    }

    public final void setResourceId(String string2) {
        this.resourceId = string2;
    }

    public final void setStart(long l8) {
        this.start = l8;
    }

    public final void setThreadId(int n8) {
        this.threadId = n8;
    }

    public final void setThreadIndex(int n8) {
        this.threadIndex = n8;
    }

    public String toString() {
        int n8 = this.threadId;
        int n9 = this.rangeId;
        String string2 = this.resourceId;
        long l8 = this.start;
        long l9 = this.end;
        long l10 = this.progress;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DownloadRange {threadId=");
        stringBuilder.append(n8);
        stringBuilder.append(", rangeId=");
        stringBuilder.append(n9);
        stringBuilder.append(", resourceId=");
        stringBuilder.append(string2);
        stringBuilder.append(", start=");
        stringBuilder.append(l8);
        stringBuilder.append(", end=");
        stringBuilder.append(l9);
        stringBuilder.append(", progress=");
        stringBuilder.append(l10);
        stringBuilder.append("}");
        return stringBuilder.toString();
    }

    public final long totalProgress() {
        long l8 = this.start;
        long l9 = this.progress;
        return l8 + l9;
    }
}

