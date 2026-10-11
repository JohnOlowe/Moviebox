/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.factory;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.postdetail.shorttv.factory.ShortTvDownloadProvider;
import kotlin.jvm.internal.Intrinsics;
import lj.a;

public final class ShortTvDownloadProvider$a
extends a {
    final /* synthetic */ ShortTvDownloadProvider a;

    ShortTvDownloadProvider$a(ShortTvDownloadProvider shortTvDownloadProvider) {
        this.a = shortTvDownloadProvider;
    }

    public void e(DownloadBean downloadBean, String object) {
        Intrinsics.h(downloadBean, "bean");
        object = ShortTvDownloadProvider.o(this.a);
        if (object != null) {
            String string2 = downloadBean.getSubjectId();
            int n8 = downloadBean.getEp();
            object.a(string2, n8);
        }
    }
}

