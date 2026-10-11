/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task;

import com.hisavana.common.bean.AdditionalInfo;
import com.hisavana.common.bean.TAdNativeInfo;
import com.transsion.ad.ps.model.RecommendInfo;
import com.transsion.commercialization.task.DownloadInterceptDialog;
import di.a;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadInterceptDialog$c
extends a {
    final /* synthetic */ DownloadInterceptDialog d;

    DownloadInterceptDialog$c(DownloadInterceptDialog downloadInterceptDialog) {
        this.d = downloadInterceptDialog;
    }

    public void onClick(TAdNativeInfo tAdNativeInfo, AdditionalInfo additionalInfo) {
        Intrinsics.h(additionalInfo, "p1");
        super.onClick(tAdNativeInfo, additionalInfo);
        DownloadInterceptDialog.H0(this.d);
    }

    public void r(RecommendInfo recommendInfo) {
        super.r(recommendInfo);
        DownloadInterceptDialog.H0(this.d);
    }

    public void w(List collection) {
        super.w((List)collection);
        Collection collection2 = DownloadInterceptDialog.y0(this.d);
        collection2.clear();
        if (collection != null) {
            collection2 = collection;
            collection2 = collection;
            boolean bl = collection2.isEmpty();
            boolean bl2 = true;
            if ((bl ^= bl2) == bl2) {
                collection2 = DownloadInterceptDialog.y0(this.d);
                collection = collection;
                collection2.addAll(collection);
            }
        }
        DownloadInterceptDialog.S0(this.d);
    }
}

