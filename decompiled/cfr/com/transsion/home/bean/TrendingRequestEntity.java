/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import java.io.Serializable;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

public final class TrendingRequestEntity
implements Serializable {
    public static final int $stable = 8;
    private String deepLink;
    private Boolean disablePlaylist;
    private String grade;
    private Queue latest_events;
    private String page = "1";
    private int perPage = 12;
    private String sessionId;
    private String tabCode;
    private String tabId;

    public TrendingRequestEntity() {
        Object object = "";
        this.deepLink = object;
        this.sessionId = object;
        this.disablePlaylist = object = Boolean.TRUE;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final Boolean getDisablePlaylist() {
        return this.disablePlaylist;
    }

    public final String getGrade() {
        return this.grade;
    }

    public final Queue getLatest_events() {
        return this.latest_events;
    }

    public final String getPage() {
        return this.page;
    }

    public final int getPerPage() {
        return this.perPage;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getTabCode() {
        return this.tabCode;
    }

    public final String getTabId() {
        return this.tabId;
    }

    public final void setDeepLink(String string2) {
        this.deepLink = string2;
    }

    public final void setDisablePlaylist(Boolean bl) {
        this.disablePlaylist = bl;
    }

    public final void setGrade(String string2) {
        this.grade = string2;
    }

    public final void setLatest_events(Queue queue) {
        this.latest_events = queue;
    }

    public final void setPage(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.page = string2;
    }

    public final void setPerPage(int n8) {
        this.perPage = n8;
    }

    public final void setSessionId(String string2) {
        this.sessionId = string2;
    }

    public final void setTabCode(String string2) {
        this.tabCode = string2;
    }

    public final void setTabId(String string2) {
        this.tabId = string2;
    }
}

