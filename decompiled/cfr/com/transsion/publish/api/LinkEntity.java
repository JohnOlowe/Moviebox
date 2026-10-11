/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.api;

import in.a;
import java.io.Serializable;

public final class LinkEntity
extends a
implements Serializable {
    private String cover;
    private boolean loading;
    private String title;
    private String url;

    public final String getCover() {
        return this.cover;
    }

    public final boolean getLoading() {
        return this.loading;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUrl() {
        return this.url;
    }

    public final void setCover(String string2) {
        this.cover = string2;
    }

    public final void setLoading(boolean bl) {
        this.loading = bl;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public final void setUrl(String string2) {
        this.url = string2;
    }
}

