/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.download;

import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadTaskInfo {
    private String downloadInfoId;
    private List downloadRanges;
    private long end;
    private int id;
    private volatile long progress;
    private long start;
    private int threadId;
    private String uri;

    public DownloadTaskInfo(int n8, String string2, String string3, long l8, long l9) {
        int n9;
        CopyOnWriteArrayList copyOnWriteArrayList;
        Intrinsics.h(string2, "downloadInfoId");
        this.downloadRanges = copyOnWriteArrayList = new CopyOnWriteArrayList();
        this.id = n9 = string2.hashCode() + n8;
        this.threadId = n8;
        this.downloadInfoId = string2;
        this.uri = string3;
        this.start = l8;
        this.end = l9;
    }

    public final String getDownloadInfoId() {
        return this.downloadInfoId;
    }

    public final List getDownloadRanges() {
        return this.downloadRanges;
    }

    public final long getEnd() {
        return this.end;
    }

    public final int getId() {
        return this.id;
    }

    public final long getProgress() {
        return this.progress;
    }

    public final long getStart() {
        return this.start;
    }

    public final int getThreadId() {
        return this.threadId;
    }

    public final String getUri() {
        return this.uri;
    }

    public final void setDownloadInfoId(String string2) {
        this.downloadInfoId = string2;
    }

    public final void setDownloadRanges(List list2) {
        Intrinsics.h(list2, "<set-?>");
        this.downloadRanges = list2;
    }

    public final void setEnd(long l8) {
        this.end = l8;
    }

    public final void setId(int n8) {
        this.id = n8;
    }

    public final void setProgress(long l8) {
        this.progress = l8;
    }

    public final void setStart(long l8) {
        this.start = l8;
    }

    public final void setThreadId(int n8) {
        this.threadId = n8;
    }

    public final void setUri(String string2) {
        this.uri = string2;
    }
}

