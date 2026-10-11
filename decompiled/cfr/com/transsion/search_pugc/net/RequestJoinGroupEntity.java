/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.net;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class RequestJoinGroupEntity
implements Serializable {
    private String groupId;

    public RequestJoinGroupEntity(String string2) {
        Intrinsics.h(string2, "groupId");
        this.groupId = string2;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final void setGroupId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.groupId = string2;
    }
}

