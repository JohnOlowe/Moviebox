/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.flow.event.sync.event;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class PublishEvent
implements Serializable {
    private final String groupId;
    private String postId;
    private final int sourceType;

    public PublishEvent(String string2, String string3, int n8) {
        Intrinsics.h(string2, "postId");
        this.postId = string2;
        this.groupId = string3;
        this.sourceType = n8;
    }

    public static /* synthetic */ PublishEvent copy$default(PublishEvent publishEvent, String string2, String string3, int n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = publishEvent.postId;
        }
        if ((n10 = n9 & 2) != 0) {
            string3 = publishEvent.groupId;
        }
        if ((n9 &= 4) != 0) {
            n8 = publishEvent.sourceType;
        }
        return publishEvent.copy(string2, string3, n8);
    }

    public final String component1() {
        return this.postId;
    }

    public final String component2() {
        return this.groupId;
    }

    public final int component3() {
        return this.sourceType;
    }

    public final PublishEvent copy(String string2, String string3, int n8) {
        Intrinsics.h(string2, "postId");
        PublishEvent publishEvent = new PublishEvent(string2, string3, n8);
        return publishEvent;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof PublishEvent;
        if (n8 == 0) {
            return false;
        }
        object = (PublishEvent)object;
        String string2 = this.postId;
        String string3 = ((PublishEvent)object).postId;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.groupId;
        string3 = ((PublishEvent)object).groupId;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.sourceType;
        int n9 = ((PublishEvent)object).sourceType;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final String getPostId() {
        return this.postId;
    }

    public final int getSourceType() {
        return this.sourceType;
    }

    public int hashCode() {
        int n8;
        String string2 = this.postId;
        int n9 = string2.hashCode() * 31;
        String string3 = this.groupId;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = this.sourceType;
        return n9 + n8;
    }

    public final void setPostId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.postId = string2;
    }

    public String toString() {
        String string2 = this.postId;
        String string3 = this.groupId;
        int n8 = this.sourceType;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PublishEvent(postId=");
        stringBuilder.append(string2);
        stringBuilder.append(", groupId=");
        stringBuilder.append(string3);
        stringBuilder.append(", sourceType=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

