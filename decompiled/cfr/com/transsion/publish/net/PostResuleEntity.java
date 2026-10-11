/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.net;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class PostResuleEntity
implements Serializable {
    private String postId = "";
    private String score = "0";

    public final String getPostId() {
        return this.postId;
    }

    public final String getScore() {
        return this.score;
    }

    public final void setPostId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.postId = string2;
    }

    public final void setScore(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.score = string2;
    }
}

