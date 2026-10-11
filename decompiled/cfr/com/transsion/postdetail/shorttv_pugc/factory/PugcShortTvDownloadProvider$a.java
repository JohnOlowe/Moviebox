/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv_pugc.factory;

import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.postdetail.shorttv_pugc.factory.PugcShortTvDownloadProvider;
import kotlin.jvm.internal.Intrinsics;
import lj.a;

public final class PugcShortTvDownloadProvider$a
extends a {
    final /* synthetic */ PugcShortTvDownloadProvider a;

    PugcShortTvDownloadProvider$a(PugcShortTvDownloadProvider pugcShortTvDownloadProvider) {
        this.a = pugcShortTvDownloadProvider;
    }

    public void e(DownloadBean downloadBean, String object) {
        Intrinsics.h(downloadBean, "bean");
        object = PugcShortTvDownloadProvider.g(this.a);
        if (object != null) {
            String string2 = downloadBean.getUgcVideoId();
            Integer n8 = downloadBean.getUgcVideoPosition();
            int n9 = n8 != null ? n8.intValue() : downloadBean.getEp();
            object.a(string2, n9);
        }
    }
}

