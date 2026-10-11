/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.api.bean;

import java.io.Serializable;

public final class MediaLinkEntity
implements Serializable {
    private String image;
    private String title;
    private String url;

    public MediaLinkEntity(String string2, String string3, String string4) {
        this.url = string2;
        this.title = string3;
        this.image = string4;
    }

    public final String getImage() {
        return this.image;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setImage(String string2) {
        this.image = string2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }
}

