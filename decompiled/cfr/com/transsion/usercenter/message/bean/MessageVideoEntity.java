/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.message.bean;

import java.io.Serializable;

public final class MessageVideoEntity
implements Serializable {
    private String pictureUrl;
    private String videoId;

    public final String getPictureUrl() {
        return this.pictureUrl;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final void setPictureUrl(String string2) {
        this.pictureUrl = string2;
    }

    public final void setVideoId(String string2) {
        this.videoId = string2;
    }
}

