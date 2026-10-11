/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.bean;

import com.transsion.publish.bean.PublishResult$a;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class PublishResult
implements Serializable {
    public static final int CANCEL = 4;
    public static final PublishResult$a Companion;
    public static final int FAIL = 2;
    public static final int START = 0;
    public static final int SUCCEED = 1;
    public static final int UPLOADING = 3;
    private String postId = "";
    private int progress;
    private int source;
    private int state;

    static {
        PublishResult$a publishResult$a;
        Companion = publishResult$a = new PublishResult$a(null);
    }

    public final String getPostId() {
        return this.postId;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final int getSource() {
        return this.source;
    }

    public final int getState() {
        return this.state;
    }

    public final void setPostId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.postId = string2;
    }

    public final void setProgress(int n8) {
        this.progress = n8;
    }

    public final void setSource(int n8) {
        this.source = n8;
    }

    public final void setState(int n8) {
        this.state = n8;
    }

    public String toString() {
        int n8 = this.state;
        int n9 = this.progress;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PublishResult(state=");
        stringBuilder.append(n8);
        stringBuilder.append(", progress=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

