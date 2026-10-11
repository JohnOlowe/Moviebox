package com.transsion.ad.strategy;

import android.app.Activity;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.v;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.scene.d;
import di.a;
import hi.c;
import ii.b;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import ti.o;

/* compiled from: source */
public final class HotSplashManager extends a {

    /* renamed from: d  reason: collision with root package name */
    public static final HotSplashManager f51577d = new HotSplashManager();

    /* renamed from: e  reason: collision with root package name */
    private static long f51578e;

    /* renamed from: f  reason: collision with root package name */
    private static boolean f51579f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public static BiddingInterstitialManager f51580g;

    /* renamed from: h  reason: collision with root package name */
    private static final Handler f51581h = new Handler(Looper.getMainLooper());

    private HotSplashManager() {
    }

    private final String B() {
        int i11;
        JsonElement jsonElement;
        Activity b11 = com.blankj.utilcode.util.a.b();
        if (b11 == null) {
            return "topAct is null";
        }
        if (b11.isDestroyed()) {
            return "topAct?.isDestroyed == true";
        }
        o oVar = o.f63666a;
        if (!oVar.a(b11) || oVar.b(b11)) {
            return "处理App在锁屏状态下被拉活";
        }
        c cVar = c.f61635a;
        if (cVar.a()) {
            cVar.b(false);
            return "全搜的时候热启动不展示热启动广告";
        } else if (f51578e <= 0) {
            return "inBackgroundTime <= 0";
        } else {
            long elapsedRealtime = SystemClock.elapsedRealtime() - f51578e;
            JsonObject b12 = d.f51562a.b(hi.d.f61637a.a());
            if (b12 == null || (jsonElement = b12.get("hotSplashInterval")) == null) {
                i11 = 1;
            } else {
                i11 = jsonElement.getAsInt();
            }
            int i12 = i11 * 60000;
            if (elapsedRealtime >= ((long) i12)) {
                return "";
            }
            return "不满足最小间隔时间 -- background_time = " + elapsedRealtime + " --- TIME_IN_THE_BACKGROUND = " + i12;
        }
    }

    private final void C() {
        String a11 = hi.d.f61637a.a();
        b bVar = b.f61994a;
        if (bVar.a(a11)) {
            String B = B();
            if (!TextUtils.isEmpty(B)) {
                oi.a aVar = oi.a.f62864a;
                String classTag = getClassTag();
                aVar.n("ad_int", classTag + " --> loadHotSplashAd() --> msg = " + B, 6, false);
                b.d(bVar, a11, false, 2, (Object) null);
            } else if (f51580g != null) {
                b.d(bVar, a11, false, 2, (Object) null);
            } else {
                t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new HotSplashManager$loadHotSplashAd$1((Continuation<? super HotSplashManager$loadHotSplashAd$1>) null), 3, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void E() {
        f51577d.C();
    }

    private final void G() {
        BiddingInterstitialManager biddingInterstitialManager = f51580g;
        if (biddingInterstitialManager != null) {
            biddingInterstitialManager.V();
        }
        f51580g = null;
    }

    /* access modifiers changed from: private */
    public final String getClassTag() {
        String simpleName = HotSplashManager.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final void D() {
        if (hi.d.f61637a.b()) {
            oi.a aVar = oi.a.f62864a;
            String classTag = getClassTag();
            oi.a.o(aVar, "ad_int", classTag + " --> onStop() --> App进入前台", 0, false, 4, (Object) null);
            f51579f = false;
            Handler handler = f51581h;
            handler.removeCallbacksAndMessages((Object) null);
            handler.postDelayed(new j(), 300);
        }
    }

    public final void F() {
        hi.d dVar = hi.d.f61637a;
        if (dVar.b()) {
            oi.a aVar = oi.a.f62864a;
            String classTag = getClassTag();
            oi.a.o(aVar, "ad_int", classTag + " --> onStop() --> App进入后台", 0, false, 4, (Object) null);
            f51578e = SystemClock.elapsedRealtime();
            f51579f = true;
            f51581h.removeCallbacksAndMessages((Object) null);
            String a11 = dVar.a();
            b.f61994a.h(a11);
            BiddingInterstitialManager.Companion.b(BiddingInterstitialManager.f51323w, a11, (Map) null, 2, (Object) null);
        }
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        b.f61994a.e(hi.d.f61637a.a(), false);
        G();
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        AppCompatActivity appCompatActivity;
        super.j(biddingIntermediateMaterialBean);
        if (!b.f61994a.a(hi.d.f61637a.a())) {
            G();
            return;
        }
        Activity b11 = com.blankj.utilcode.util.a.b();
        if (b11 != null) {
            if (b11 instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) b11;
            } else {
                appCompatActivity = null;
            }
            if (appCompatActivity != null) {
                t1 unused = k.d(v.a(appCompatActivity), (CoroutineContext) null, (CoroutineStart) null, new HotSplashManager$onBiddingLoad$1$1$1(b11, biddingIntermediateMaterialBean, (Continuation<? super HotSplashManager$onBiddingLoad$1$1$1>) null), 3, (Object) null);
            }
        }
    }

    public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.m(biddingIntermediateMaterialBean);
        b.f61994a.e(hi.d.f61637a.a(), true);
        G();
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        b.f61994a.e(hi.d.f61637a.a(), false);
        G();
    }
}
