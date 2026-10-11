/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event.sync.event;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class PostListRefreshEvent
implements Serializable {
    private Integer tabId;

    public PostListRefreshEvent(Integer n8) {
        this.tabId = n8;
    }

    public static /* synthetic */ PostListRefreshEvent copy$default(PostListRefreshEvent postListRefreshEvent, Integer n8, int n9, Object object) {
        if ((n9 &= 1) != 0) {
            n8 = postListRefreshEvent.tabId;
        }
        return postListRefreshEvent.copy(n8);
    }

    public final Integer component1() {
        return this.tabId;
    }

    public final PostListRefreshEvent copy(Integer n8) {
        PostListRefreshEvent postListRefreshEvent = new PostListRefreshEvent(n8);
        return postListRefreshEvent;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PostListRefreshEvent;
        if (!bl2) {
            return false;
        }
        object = (PostListRefreshEvent)object;
        Integer n8 = this.tabId;
        object = ((PostListRefreshEvent)object).tabId;
        boolean bl3 = Intrinsics.c(n8, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getTabId() {
        return this.tabId;
    }

    public int hashCode() {
        int n8;
        Integer n9 = this.tabId;
        if (n9 == null) {
            n8 = 0;
            n9 = null;
        } else {
            n8 = ((Object)n9).hashCode();
        }
        return n8;
    }

    public final void setTabId(Integer n8) {
        this.tabId = n8;
    }

    public String toString() {
        Integer n8 = this.tabId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PostListRefreshEvent(tabId=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

