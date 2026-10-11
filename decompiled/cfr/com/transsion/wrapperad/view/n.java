/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import com.transsion.wrapperad.view.NativeSlideshowView;
import com.transsion.wrapperad.view.NativeSlideshowView$loadTopAd$1;

public final class n
implements Runnable {
    public final /* synthetic */ NativeSlideshowView a;

    public /* synthetic */ n(NativeSlideshowView nativeSlideshowView) {
        this.a = nativeSlideshowView;
    }

    public final void run() {
        NativeSlideshowView$loadTopAd$1.x(this.a);
    }
}

