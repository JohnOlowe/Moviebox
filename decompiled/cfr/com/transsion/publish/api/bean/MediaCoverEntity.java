/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.api.bean;

import java.io.Serializable;

public final class MediaCoverEntity
implements Serializable {
    private int height;
    private long size;
    private String url;
    private int width;

    public final int getHeight() {
        return this.height;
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

    public final void setHeight(int n8) {
        this.height = n8;
    }

    public final void setSize(long l8) {
        this.size = l8;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }

    public final void setWidth(int n8) {
        this.width = n8;
    }

    public String toString() {
        String string2 = this.url;
        long l8 = this.size;
        int n8 = this.height;
        int n9 = this.width;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MediaCoverEntity(url=");
        stringBuilder.append(string2);
        stringBuilder.append(", size=");
        stringBuilder.append(l8);
        stringBuilder.append(", height=");
        stringBuilder.append(n8);
        stringBuilder.append(", width=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

