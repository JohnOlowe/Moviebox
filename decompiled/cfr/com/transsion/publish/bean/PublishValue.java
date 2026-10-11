/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class PublishValue
implements Serializable {
    private int fileType;
    private int progress;
    private int state;
    private String uploadUrl = "";

    public PublishValue(int n8) {
        this.fileType = n8;
    }

    public final int getFileType() {
        return this.fileType;
    }

    public final int getProgress() {
        return this.progress;
    }

    public final int getState() {
        return this.state;
    }

    public final String getUploadUrl() {
        return this.uploadUrl;
    }

    public final void setFileType(int n8) {
        this.fileType = n8;
    }

    public final void setProgress(int n8) {
        this.progress = n8;
    }

    public final void setState(int n8) {
        this.state = n8;
    }

    public final void setUploadUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.uploadUrl = string2;
    }
}

