/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.api.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class MediaImageEntity
implements Serializable {
    private Integer height;
    private Long size;
    private String url = "";
    private Integer width;

    public final Integer getHeight() {
        return this.height;
    }

    public final Long getSize() {
        return this.size;
    }

    public final String getUrl() {
        return this.url;
    }

    public final Integer getWidth() {
        return this.width;
    }

    public final void setHeight(Integer n8) {
        this.height = n8;
    }

    public final void setSize(Long l8) {
        this.size = l8;
    }

    public final void setUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.url = string2;
    }

    public final void setWidth(Integer n8) {
        this.width = n8;
    }

    public String toString() {
        String string2 = this.url;
        Long l8 = this.size;
        Integer n8 = this.height;
        Integer n9 = this.width;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MediaImageEntity(url='");
        stringBuilder.append(string2);
        stringBuilder.append("', size=");
        stringBuilder.append(l8);
        stringBuilder.append(", height=");
        stringBuilder.append(n8);
        stringBuilder.append(", width=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

