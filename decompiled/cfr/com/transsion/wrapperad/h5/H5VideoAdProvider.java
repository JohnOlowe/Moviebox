/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.h5;

import com.transsion.ad.bidding.video.BiddingVideoManager;
import com.transsion.wrapperad.h5.H5VideoAdProvider$a;
import com.transsion.wrapperad.h5.H5VideoAdProvider$h5OpenAd$1;
import jy.a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class H5VideoAdProvider {
    public static final H5VideoAdProvider a;
    private static a b;
    private static boolean c;
    private static BiddingVideoManager d;
    private static final H5VideoAdProvider$a e;

    static {
        Object object = new H5VideoAdProvider();
        a = object;
        e = object = new H5VideoAdProvider$a();
    }

    private H5VideoAdProvider() {
    }

    public static final /* synthetic */ void a(H5VideoAdProvider h5VideoAdProvider) {
        h5VideoAdProvider.g();
    }

    public static final /* synthetic */ a b() {
        return b;
    }

    public static final /* synthetic */ H5VideoAdProvider$a c() {
        return e;
    }

    public static final /* synthetic */ BiddingVideoManager d() {
        return d;
    }

    public static final /* synthetic */ boolean e() {
        return c;
    }

    public static final /* synthetic */ void f(boolean bl) {
        c = bl;
    }

    private final void g() {
        BiddingVideoManager biddingVideoManager = d;
        if (biddingVideoManager != null) {
            biddingVideoManager.V();
        }
        d = null;
    }

    public final void h(String string2, a a9) {
        Intrinsics.h(a9, "callback");
        Object object = d;
        if (object == null) {
            object = new BiddingVideoManager();
            d = object;
        }
        b = a9;
        c = false;
        object = o0.a(y0.b());
        H5VideoAdProvider$h5OpenAd$1 h5VideoAdProvider$h5OpenAd$1 = new H5VideoAdProvider$h5OpenAd$1(string2, null);
        i.d((n0)object, null, null, h5VideoAdProvider$h5OpenAd$1, 3, null);
    }
}

