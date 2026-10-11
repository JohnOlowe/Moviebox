/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.fragment.download;

import com.transsion.shorttv.ui.fragment.download.ShortTVDownloadReFragment;
import java.util.List;

public final class h
implements Runnable {
    public final /* synthetic */ ShortTVDownloadReFragment a;
    public final /* synthetic */ List b;

    public /* synthetic */ h(ShortTVDownloadReFragment shortTVDownloadReFragment, List list2) {
        this.a = shortTVDownloadReFragment;
        this.b = list2;
    }

    public final void run() {
        ShortTVDownloadReFragment shortTVDownloadReFragment = this.a;
        List list2 = this.b;
        ShortTVDownloadReFragment.u0(shortTVDownloadReFragment, list2);
    }
}

