/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.h5;

import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.wrapperad.h5.H5InterstitialAdProvider$a;
import com.transsion.wrapperad.h5.H5InterstitialAdProvider$h5OpenAd$1;
import jy.a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class H5InterstitialAdProvider {
    public static final H5InterstitialAdProvider a;
    private static a b;
    private static BiddingInterstitialManager c;
    private static final H5InterstitialAdProvider$a d;

    static {
        Object object = new H5InterstitialAdProvider();
        a = object;
        d = object = new H5InterstitialAdProvider$a();
    }

    private H5InterstitialAdProvider() {
    }

    public static final /* synthetic */ void a(H5InterstitialAdProvider h5InterstitialAdProvider) {
        h5InterstitialAdProvider.e();
    }

    public static final /* synthetic */ a b() {
        return b;
    }

    public static final /* synthetic */ H5InterstitialAdProvider$a c() {
        return d;
    }

    public static final /* synthetic */ BiddingInterstitialManager d() {
        return c;
    }

    private final void e() {
        BiddingInterstitialManager biddingInterstitialManager = c;
        if (biddingInterstitialManager != null) {
            biddingInterstitialManager.V();
        }
        c = null;
    }

    public final void f(String string2, a a9) {
        Intrinsics.h(a9, "callback");
        Object object = c;
        if (object == null) {
            object = new BiddingInterstitialManager();
            c = object;
        }
        b = a9;
        object = o0.a(y0.b());
        H5InterstitialAdProvider$h5OpenAd$1 h5InterstitialAdProvider$h5OpenAd$1 = new H5InterstitialAdProvider$h5OpenAd$1(string2, null);
        i.d((n0)object, null, null, h5InterstitialAdProvider$h5OpenAd$1, 3, null);
    }
}

