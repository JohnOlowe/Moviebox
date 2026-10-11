/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.adapter;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsnet.downloader.ugc.adapter.c;
import kotlin.jvm.internal.Intrinsics;

public final class c$c
extends c {
    private final DownloadBean a;

    public c$c(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "bean");
        super(null);
        this.a = downloadBean;
    }

    public final c$c a(DownloadBean downloadBean) {
        Intrinsics.h(downloadBean, "bean");
        c$c c$c = new c$c(downloadBean);
        return c$c;
    }

    public final DownloadBean b() {
        return this.a;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof c$c;
        if (!bl2) {
            return false;
        }
        object = (c$c)object;
        DownloadBean downloadBean = this.a;
        object = ((c$c)object).a;
        boolean bl3 = Intrinsics.c(downloadBean, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        DownloadBean downloadBean = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DownloadingItem(bean=");
        stringBuilder.append(downloadBean);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

