/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.api.bean;

import com.transsion.publish.api.bean.MediaCoverEntity;
import java.io.Serializable;
import java.util.List;

public final class RequestPostMediaEntity
implements Serializable {
    private List audio;
    private MediaCoverEntity cover;
    private List image;
    private int mediaType;
    private String tempBucket;
    private List video;

    public final List getAudio() {
        return this.audio;
    }

    public final MediaCoverEntity getCover() {
        return this.cover;
    }

    public final List getImage() {
        return this.image;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    public final String getTempBucket() {
        return this.tempBucket;
    }

    public final List getVideo() {
        return this.video;
    }

    public final void setAudio(List list2) {
        this.audio = list2;
    }

    public final void setCover(MediaCoverEntity mediaCoverEntity) {
        this.cover = mediaCoverEntity;
    }

    public final void setImage(List list2) {
        this.image = list2;
    }

    public final void setMediaType(int n8) {
        this.mediaType = n8;
    }

    public final void setTempBucket(String string2) {
        this.tempBucket = string2;
    }

    public final void setVideo(List list2) {
        this.video = list2;
    }

    public String toString() {
        int n8 = this.mediaType;
        MediaCoverEntity mediaCoverEntity = this.cover;
        List list2 = this.video;
        List list3 = this.audio;
        List list4 = this.image;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RequestPostMediaEntity(mediaType=");
        stringBuilder.append(n8);
        stringBuilder.append(", cover=");
        stringBuilder.append(mediaCoverEntity);
        stringBuilder.append(", video=");
        stringBuilder.append(list2);
        stringBuilder.append(", audio=");
        stringBuilder.append(list3);
        stringBuilder.append(", image=");
        stringBuilder.append(list4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

