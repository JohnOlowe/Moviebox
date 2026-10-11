/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.bean;

import java.io.Serializable;

public final class CoverEntity
implements Serializable {
    private Integer height;
    private Long size;
    private String url;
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
        this.url = string2;
    }

    public final void setWidth(Integer n8) {
        this.width = n8;
    }
}

