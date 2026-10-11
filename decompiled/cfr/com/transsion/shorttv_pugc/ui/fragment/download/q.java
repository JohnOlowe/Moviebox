/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment.download;

import com.transsion.shorttv_pugc.bean.DownloadListBean;
import com.transsion.shorttv_pugc.ui.fragment.download.ShortTVDownloadReFragment;
import kotlin.jvm.functions.Function1;

public final class q
implements Function1 {
    public final /* synthetic */ ShortTVDownloadReFragment a;

    public /* synthetic */ q(ShortTVDownloadReFragment shortTVDownloadReFragment) {
        this.a = shortTVDownloadReFragment;
    }

    public final Object invoke(Object object) {
        ShortTVDownloadReFragment shortTVDownloadReFragment = this.a;
        object = (DownloadListBean)object;
        return ShortTVDownloadReFragment.q0(shortTVDownloadReFragment, (DownloadListBean)object);
    }
}

