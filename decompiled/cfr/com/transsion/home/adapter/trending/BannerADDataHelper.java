/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending;

import android.widget.FrameLayout;
import android.widget.ImageView;
import com.hisavana.mediation.ad.TMediaView;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.base.r;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.home.adapter.trending.BannerADDataHelper$a;
import com.transsion.home.adapter.trending.BannerADDataHelper$fetchData$1;
import com.transsion.wrapperad.R$id;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;

public final class BannerADDataHelper {
    public static final BannerADDataHelper a;
    private static int b;
    private static BiddingNativeManager c;
    private static Function2 d;
    private static NativeWrapperAdView e;
    private static boolean f;
    private static boolean g;
    private static final BannerADDataHelper$a h;
    public static final int i;

    static {
        Object object = new BannerADDataHelper();
        a = object;
        b = 1;
        h = object = new BannerADDataHelper$a();
        i = 8;
    }

    private BannerADDataHelper() {
    }

    public static final /* synthetic */ Function2 a() {
        return d;
    }

    public static final /* synthetic */ int b() {
        return b;
    }

    public static final /* synthetic */ BiddingNativeManager c() {
        return c;
    }

    public static final /* synthetic */ BannerADDataHelper$a d() {
        return h;
    }

    public static final /* synthetic */ void e(int n8) {
        b = n8;
    }

    public static final /* synthetic */ void f(boolean bl) {
        f = bl;
    }

    public static final /* synthetic */ void g(BiddingNativeManager biddingNativeManager) {
        c = biddingNativeManager;
    }

    public static final /* synthetic */ void h(boolean bl) {
        g = bl;
    }

    public final void i(NativeWrapperAdView nativeWrapperAdView, r r8, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        Object object;
        e = nativeWrapperAdView;
        if (nativeWrapperAdView != null) {
            object = ImageView.ScaleType.CENTER_CROP;
            nativeWrapperAdView.setScaleType((ImageView.ScaleType)((Object)object));
        }
        if (nativeWrapperAdView != null) {
            object = c;
            nativeWrapperAdView.bindNativeView((BiddingNativeManager)object, r8, biddingIntermediateMaterialBean);
        }
    }

    public final void j() {
        BiddingNativeManager biddingNativeManager = c;
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        c = null;
    }

    public final void k(Function2 function2) {
        boolean bl = f;
        if (bl) {
            return;
        }
        f = true;
        d = function2;
        this.j();
        n0 n02 = o0.a(y0.b());
        BannerADDataHelper$fetchData$1 bannerADDataHelper$fetchData$1 = new BannerADDataHelper$fetchData$1(null);
        kotlinx.coroutines.i.d(n02, null, null, bannerADDataHelper$fetchData$1, 3, null);
    }

    public final void l() {
        int n8;
        FrameLayout frameLayout = e;
        if (frameLayout != null && (frameLayout = (TMediaView)frameLayout.findViewById(n8 = R$id.ad_media)) != null) {
            frameLayout.performClick();
        }
    }

    public final boolean m() {
        return g;
    }

    public final void n() {
        e = null;
    }
}

