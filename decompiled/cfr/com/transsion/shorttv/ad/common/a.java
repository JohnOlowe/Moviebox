/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ad.common;

import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.shorttv.ad.common.STCommonNativeAdHelper$showAd$1;

public final class a
implements Runnable {
    public final /* synthetic */ NativeWrapperAdView a;

    public /* synthetic */ a(NativeWrapperAdView nativeWrapperAdView) {
        this.a = nativeWrapperAdView;
    }

    public final void run() {
        STCommonNativeAdHelper$showAd$1.a(this.a);
    }
}

