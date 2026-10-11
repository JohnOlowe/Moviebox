/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view;

import com.transsion.wrapperad.view.NativeSlideshowView;
import com.transsion.wrapperad.view.NativeSlideshowView$loadBottomAd$1;

public final class m
implements Runnable {
    public final /* synthetic */ NativeSlideshowView a;

    public /* synthetic */ m(NativeSlideshowView nativeSlideshowView) {
        this.a = nativeSlideshowView;
    }

    public final void run() {
        NativeSlideshowView$loadBottomAd$1.x(this.a);
    }
}

