/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.strategy;

import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager$Companion;
import com.transsion.ad.scene.d;
import com.transsion.ad.strategy.HotSplashManager$loadHotSplashAd$1;
import com.transsion.ad.strategy.HotSplashManager$onBiddingLoad$1$1$1;
import com.transsion.ad.strategy.j;
import hi.c;
import ii.b;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import oi.a;
import ti.o;

public final class HotSplashManager
extends di.a {
    public static final HotSplashManager d;
    private static long e;
    private static boolean f;
    private static BiddingInterstitialManager g;
    private static final Handler h;

    static {
        Object object = new HotSplashManager();
        d = object;
        Looper looper = Looper.getMainLooper();
        h = object = new Handler(looper);
    }

    private HotSplashManager() {
    }

    public static final /* synthetic */ void A(BiddingInterstitialManager biddingInterstitialManager) {
        g = biddingInterstitialManager;
    }

    private final String B() {
        int n8;
        Object object = com.blankj.utilcode.util.a.b();
        if (object == null) {
            return "topAct is null";
        }
        boolean bl = ((Activity)object).isDestroyed();
        if (bl) {
            return "topAct?.isDestroyed == true";
        }
        o o8 = o.a;
        int n9 = o8.a((Context)object) ? 1 : 0;
        if (n9 != 0 && (n8 = o8.b((Context)object)) == 0) {
            object = c.a;
            bl = ((c)object).a();
            if (bl) {
                ((c)object).b(false);
                return "\u5168\u641c\u7684\u65f6\u5019\u70ed\u542f\u52a8\u4e0d\u5c55\u793a\u70ed\u542f\u52a8\u5e7f\u544a";
            }
            long l8 = e;
            long l9 = 0L;
            long l10 = l8 - l9;
            n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
            if (n8 <= 0) {
                return "inBackgroundTime <= 0";
            }
            l8 = SystemClock.elapsedRealtime();
            l9 = e;
            Object object2 = com.transsion.ad.scene.d.a;
            CharSequence charSequence = hi.d.a.a();
            n9 = (object2 = ((d)object2).b((String)charSequence)) != null && (object2 = ((JsonObject)object2).get((String)(charSequence = "hotSplashInterval"))) != null ? ((JsonElement)object2).getAsInt() : 1;
            long l11 = n9 *= 60000;
            long l12 = (l8 -= l9) - l11;
            long l13 = l12 == 0L ? 0 : (l12 < 0L ? -1 : 1);
            if (l13 < 0) {
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append("\u4e0d\u6ee1\u8db3\u6700\u5c0f\u95f4\u9694\u65f6\u95f4 -- background_time = ");
                ((StringBuilder)charSequence).append(l8);
                ((StringBuilder)charSequence).append(" --- TIME_IN_THE_BACKGROUND = ");
                ((StringBuilder)charSequence).append(n9);
                return ((StringBuilder)charSequence).toString();
            }
            return "";
        }
        return "\u5904\u7406App\u5728\u9501\u5c4f\u72b6\u6001\u4e0b\u88ab\u62c9\u6d3b";
    }

    private final void C() {
        b b9 = b.a;
        String string2 = hi.d.a.a();
        boolean bl = b9.a(string2);
        if (!bl) {
            return;
        }
        Object object = this.B();
        boolean bl2 = TextUtils.isEmpty((CharSequence)object);
        int n8 = 2;
        n0 n02 = null;
        if (!bl2) {
            a a9 = a.a;
            String string3 = this.getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append(" --> loadHotSplashAd() --> msg = ");
            stringBuilder.append((String)object);
            object = stringBuilder.toString();
            a9.n("ad_int", (String)object, 6, false);
            b.d(b9, string2, false, n8, null);
            return;
        }
        object = g;
        if (object != null) {
            b.d(b9, string2, false, n8, null);
            return;
        }
        n02 = o0.a(y0.b());
        HotSplashManager$loadHotSplashAd$1 hotSplashManager$loadHotSplashAd$1 = new HotSplashManager$loadHotSplashAd$1(null);
        i.d(n02, null, null, hotSplashManager$loadHotSplashAd$1, 3, null);
    }

    private static final void E() {
        d.C();
    }

    private final void G() {
        BiddingInterstitialManager biddingInterstitialManager = g;
        if (biddingInterstitialManager != null) {
            biddingInterstitialManager.V();
        }
        g = null;
    }

    private final String getClassTag() {
        String string2 = HotSplashManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public static /* synthetic */ void x() {
        HotSplashManager.E();
    }

    public static final /* synthetic */ String y(HotSplashManager hotSplashManager) {
        return hotSplashManager.getClassTag();
    }

    public static final /* synthetic */ BiddingInterstitialManager z() {
        return g;
    }

    public final void D() {
        Object object = hi.d.a;
        boolean bl = ((hi.d)object).b();
        if (!bl) {
            return;
        }
        Object object2 = a.a;
        object = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> onStop() --> App\u8fdb\u5165\u524d\u53f0");
        String string2 = stringBuilder.toString();
        a.o((a)object2, "ad_int", string2, 0, false, 4, null);
        f = false;
        object = h;
        ((Handler)object).removeCallbacksAndMessages(null);
        object2 = new j();
        ((Handler)object).postDelayed((Runnable)object2, 300L);
    }

    public final void F() {
        Object object = hi.d.a;
        boolean bl = ((hi.d)object).b();
        if (!bl) {
            return;
        }
        a a9 = a.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onStop() --> App\u8fdb\u5165\u540e\u53f0");
        String string3 = stringBuilder.toString();
        a.o(a9, "ad_int", string3, 0, false, 4, null);
        e = SystemClock.elapsedRealtime();
        f = true;
        h.removeCallbacksAndMessages(null);
        object = ((hi.d)object).a();
        b.a.h((String)object);
        BiddingInterstitialManager$Companion.b(BiddingInterstitialManager.w, (String)object, null, 2, null);
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        object = b.a;
        String string2 = hi.d.a.a();
        ((b)object).e(string2, false);
        this.G();
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        Object object = hi.d.a.a();
        Object object2 = b.a;
        boolean bl = ((b)object2).a((String)object);
        if (!bl) {
            this.G();
            return;
        }
        object = com.blankj.utilcode.util.a.b();
        if (object != null) {
            boolean bl2 = object instanceof AppCompatActivity;
            if (bl2) {
                object2 = object;
                object2 = (AppCompatActivity)object;
            } else {
                bl2 = false;
                object2 = null;
            }
            if (object2 != null) {
                LifecycleCoroutineScope lifecycleCoroutineScope = v.a((u)object2);
                HotSplashManager$onBiddingLoad$1$1$1 hotSplashManager$onBiddingLoad$1$1$1 = new HotSplashManager$onBiddingLoad$1$1$1((Activity)object, biddingIntermediateMaterialBean, null);
                int n8 = 3;
                i.d(lifecycleCoroutineScope, null, null, hotSplashManager$onBiddingLoad$1$1$1, n8, null);
            }
        }
    }

    public void m(BiddingIntermediateMaterialBean object) {
        super.m((BiddingIntermediateMaterialBean)object);
        object = b.a;
        String string2 = hi.d.a.a();
        ((b)object).e(string2, true);
        this.G();
    }

    public void p(BiddingIntermediateMaterialBean object) {
        super.p((BiddingIntermediateMaterialBean)object);
        object = b.a;
        String string2 = hi.d.a.a();
        ((b)object).e(string2, false);
        this.G();
    }
}

