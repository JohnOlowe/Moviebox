/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.adapter;

import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsnet.downloader.ugc.adapter.c;
import kotlin.jvm.internal.Intrinsics;

public final class c$e
extends c {
    private final UGCVideo a;

    public c$e(UGCVideo uGCVideo) {
        Intrinsics.h(uGCVideo, "video");
        super(null);
        this.a = uGCVideo;
    }

    public final UGCVideo a() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof c$e;
        if (!bl2) {
            return false;
        }
        object = (c$e)object;
        UGCVideo uGCVideo = this.a;
        object = ((c$e)object).a;
        boolean bl3 = Intrinsics.c(uGCVideo, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        UGCVideo uGCVideo = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ForYouItem(video=");
        stringBuilder.append(uGCVideo);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

