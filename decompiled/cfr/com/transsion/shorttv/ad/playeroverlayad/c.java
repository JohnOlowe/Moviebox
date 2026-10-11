/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.playeroverlayad;

import com.transsion.shorttv.ad.playeroverlayad.ShortTvPlayerOverlayAdContainer;
import com.transsion.shorttv.ad.playeroverlayad.e;

public final class c
implements Runnable {
    public final /* synthetic */ ShortTvPlayerOverlayAdContainer a;
    public final /* synthetic */ e b;

    public /* synthetic */ c(ShortTvPlayerOverlayAdContainer shortTvPlayerOverlayAdContainer, e e9) {
        this.a = shortTvPlayerOverlayAdContainer;
        this.b = e9;
    }

    public final void run() {
        ShortTvPlayerOverlayAdContainer shortTvPlayerOverlayAdContainer = this.a;
        e e9 = this.b;
        e.b(shortTvPlayerOverlayAdContainer, e9);
    }
}

