/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.api.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class MediaVideoEntity
implements Serializable {
    private int bitrate;
    private int definition;
    private long duration;
    private int fps;
    private int height;
    private String imagePath;
    private long size;
    private String url = "";
    private int width;

    public final int getBitrate() {
        return this.bitrate;
    }

    public final int getDefinition() {
        return this.definition;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final int getFps() {
        return this.fps;
    }

    public final int getHeight() {
        return this.height;
    }

    public final String getImagePath() {
        return this.imagePath;
    }

    public final long getSize() {
        return this.size;
    }

    public final String getUrl() {
        return this.url;
    }

    public final int getWidth() {
        return this.width;
    }

    public final void setBitrate(int n8) {
        this.bitrate = n8;
    }

    public final void setDefinition(int n8) {
        this.definition = n8;
    }

    public final void setDuration(long l8) {
        this.duration = l8;
    }

    public final void setFps(int n8) {
        this.fps = n8;
    }

    public final void setHeight(int n8) {
        this.height = n8;
    }

    public final void setImagePath(String string2) {
        this.imagePath = string2;
    }

    public final void setSize(long l8) {
        this.size = l8;
    }

    public final void setUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.url = string2;
    }

    public final void setWidth(int n8) {
        this.width = n8;
    }

    public String toString() {
        String string2 = this.url;
        long l8 = this.size;
        long l9 = this.duration;
        int n8 = this.height;
        int n9 = this.width;
        int n10 = this.fps;
        int n11 = this.bitrate;
        String string3 = this.imagePath;
        int n12 = this.definition;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MediaVideoEntity(url='");
        stringBuilder.append(string2);
        stringBuilder.append("', size=");
        stringBuilder.append(l8);
        stringBuilder.append(", duration=");
        stringBuilder.append(l9);
        stringBuilder.append(", height=");
        stringBuilder.append(n8);
        stringBuilder.append(", width=");
        stringBuilder.append(n9);
        stringBuilder.append(", fps=");
        stringBuilder.append(n10);
        stringBuilder.append(", bitrate=");
        stringBuilder.append(n11);
        stringBuilder.append(", imagePath=");
        stringBuilder.append(string3);
        stringBuilder.append(", definition=");
        stringBuilder.append(n12);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

