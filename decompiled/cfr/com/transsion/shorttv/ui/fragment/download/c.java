/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment.download;

import com.transsion.shorttv.bean.DownloadListBean;
import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment;
import kotlin.jvm.functions.Function1;

public final class c
implements Function1 {
    public final /* synthetic */ ShortTVDownloadReFragment a;

    public /* synthetic */ c(ShortTVDownloadReFragment shortTVDownloadReFragment) {
        this.a = shortTVDownloadReFragment;
    }

    public final Object invoke(Object object) {
        ShortTVDownloadReFragment shortTVDownloadReFragment = this.a;
        object = (DownloadListBean)object;
        return ShortTVDownloadReFragment.F0(shortTVDownloadReFragment, (DownloadListBean)object);
    }
}

