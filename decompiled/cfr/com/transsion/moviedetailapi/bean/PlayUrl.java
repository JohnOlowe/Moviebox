/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class PlayUrl
implements Serializable {
    private final String playUrl;
    private final String urlType;

    public PlayUrl(String string2, String string3) {
        Intrinsics.h(string2, "playUrl");
        Intrinsics.h(string3, "urlType");
        this.playUrl = string2;
        this.urlType = string3;
    }

    public static /* synthetic */ PlayUrl copy$default(PlayUrl playUrl, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = playUrl.playUrl;
        }
        if ((n8 &= 2) != 0) {
            string3 = playUrl.urlType;
        }
        return playUrl.copy(string2, string3);
    }

    public final String component1() {
        return this.playUrl;
    }

    public final String component2() {
        return this.urlType;
    }

    public final PlayUrl copy(String string2, String string3) {
        Intrinsics.h(string2, "playUrl");
        Intrinsics.h(string3, "urlType");
        PlayUrl playUrl = new PlayUrl(string2, string3);
        return playUrl;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PlayUrl;
        if (!bl2) {
            return false;
        }
        object = (PlayUrl)object;
        String string2 = this.playUrl;
        String string3 = ((PlayUrl)object).playUrl;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.urlType;
        object = ((PlayUrl)object).urlType;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getPlayUrl() {
        return this.playUrl;
    }

    public final String getUrlType() {
        return this.urlType;
    }

    public int hashCode() {
        int n8 = this.playUrl.hashCode() * 31;
        int n9 = this.urlType.hashCode();
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.playUrl;
        String string3 = this.urlType;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PlayUrl(playUrl=");
        stringBuilder.append(string2);
        stringBuilder.append(", urlType=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

