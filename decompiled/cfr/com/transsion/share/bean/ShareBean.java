/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.share.bean;

import com.transsion.share.bean.ShareType;
import kotlin.jvm.internal.Intrinsics;

public final class ShareBean {
    private String coverUrl;
    private String desc;
    private String downUrl;
    private ShareType shareType;
    private String shortUrl;
    private String title;

    public ShareBean() {
        String string2;
        this.title = string2 = "";
        this.desc = string2;
        this.downUrl = string2;
        this.coverUrl = string2;
    }

    public final String getCoverUrl() {
        return this.coverUrl;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getDownUrl() {
        return this.downUrl;
    }

    public final ShareType getShareType() {
        return this.shareType;
    }

    public final String getShortUrl() {
        return this.shortUrl;
    }

    public final String getTitle() {
        return this.title;
    }

    public final void setCoverUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.coverUrl = string2;
    }

    public final void setDesc(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.desc = string2;
    }

    public final void setDownUrl(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.downUrl = string2;
    }

    public final void setShareType(ShareType shareType) {
        this.shareType = shareType;
    }

    public final void setShortUrl(String string2) {
        this.shortUrl = string2;
    }

    public final void setTitle(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.title = string2;
    }
}

