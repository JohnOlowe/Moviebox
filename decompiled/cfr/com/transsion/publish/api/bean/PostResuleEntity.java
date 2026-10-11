/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.api.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class PostResuleEntity
implements Serializable {
    private String postId = "";

    public final String getPostId() {
        return this.postId;
    }

    public final void setPostId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.postId = string2;
    }
}

