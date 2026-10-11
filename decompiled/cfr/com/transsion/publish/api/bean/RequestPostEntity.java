/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.api.bean;

import com.transsion.publish.api.bean.MediaLinkEntity;
import com.transsion.publish.api.bean.RequestPostMediaEntity;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class RequestPostEntity
implements Serializable {
    private String content;
    private String groupId;
    private double lat;
    private MediaLinkEntity link;
    private double lon;
    private RequestPostMediaEntity media;
    private String poiName;
    private int publishType;
    private String score;
    private String subjectId;
    private String title;

    public RequestPostEntity() {
        String string2;
        String string3;
        this.title = string3 = "";
        this.content = string3;
        this.groupId = string3;
        this.subjectId = string2 = "0";
        this.score = string2;
        this.poiName = string3;
    }

    public final String getContent() {
        return this.content;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public final double getLat() {
        return this.lat;
    }

    public final MediaLinkEntity getLink() {
        return this.link;
    }

    public final double getLon() {
        return this.lon;
    }

    public final RequestPostMediaEntity getMedia() {
        return this.media;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final int getPublishType() {
        return this.publishType;
    }

    public final String getScore() {
        return this.score;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setContent(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.content = string2;
    }

    public final void setGroupId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.groupId = string2;
    }

    public final void setLat(double d9) {
        this.lat = d9;
    }

    public final void setLink(MediaLinkEntity mediaLinkEntity) {
        this.link = mediaLinkEntity;
    }

    public final void setLon(double d9) {
        this.lon = d9;
    }

    public final void setMedia(RequestPostMediaEntity requestPostMediaEntity) {
        this.media = requestPostMediaEntity;
    }

    public final void setPoiName(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.poiName = string2;
    }

    public final void setPublishType(int n8) {
        this.publishType = n8;
    }

    public final void setScore(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.score = string2;
    }

    public final void setSubjectId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.subjectId = string2;
    }

    public final void setTitle(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.title = string2;
    }

    public String toString() {
        String string2 = this.title;
        String string3 = this.content;
        String string4 = this.groupId;
        String string5 = this.subjectId;
        String string6 = this.score;
        MediaLinkEntity mediaLinkEntity = this.link;
        RequestPostMediaEntity requestPostMediaEntity = this.media;
        int n8 = this.publishType;
        double d9 = this.lon;
        double d10 = this.lat;
        String string7 = this.poiName;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RequestPostEntity(title='");
        stringBuilder.append(string2);
        stringBuilder.append("', content='");
        stringBuilder.append(string3);
        stringBuilder.append("', groupId='");
        stringBuilder.append(string4);
        stringBuilder.append("', subjectId='");
        stringBuilder.append(string5);
        stringBuilder.append("', score='");
        stringBuilder.append(string6);
        stringBuilder.append("', link=");
        stringBuilder.append(mediaLinkEntity);
        stringBuilder.append(", media=");
        stringBuilder.append(requestPostMediaEntity);
        stringBuilder.append(", publishType=");
        stringBuilder.append(n8);
        stringBuilder.append(",lon=");
        stringBuilder.append(d9);
        stringBuilder.append(",lat=");
        stringBuilder.append(d10);
        stringBuilder.append(",poiName=");
        stringBuilder.append(string7);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

