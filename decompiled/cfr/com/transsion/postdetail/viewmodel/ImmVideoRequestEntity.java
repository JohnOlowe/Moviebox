/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.viewmodel;

import java.io.Serializable;
import java.util.Queue;
import kotlin.jvm.internal.Intrinsics;

public final class ImmVideoRequestEntity
implements Serializable {
    private String deepLink;
    private int immersiveRecType;
    private Queue latest_events;
    private String page = "1";
    private int perPage = 6;
    private String postId;
    private String sessionId;
    private int tabId;
    private String userPrefer;

    public ImmVideoRequestEntity() {
        String string2;
        this.userPrefer = string2 = "";
        this.deepLink = string2;
        this.sessionId = string2;
        this.postId = string2;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final int getImmersiveRecType() {
        return this.immersiveRecType;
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

    public final String getPostId() {
        return this.postId;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final int getTabId() {
        return this.tabId;
    }

    public final String getUserPrefer() {
        return this.userPrefer;
    }

    public final void setDeepLink(String string2) {
        this.deepLink = string2;
    }

    public final void setImmersiveRecType(int n8) {
        this.immersiveRecType = n8;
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

    public final void setPostId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.postId = string2;
    }

    public final void setSessionId(String string2) {
        this.sessionId = string2;
    }

    public final void setTabId(int n8) {
        this.tabId = n8;
    }

    public final void setUserPrefer(String string2) {
        this.userPrefer = string2;
    }
}

