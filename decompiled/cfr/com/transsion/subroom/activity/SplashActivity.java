/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import ak.g;
import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mmkv.MMKV;
import com.therouter.TheRouter;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.splash.b;
import com.transsion.ad.scene.a;
import com.transsion.baseui.activity.k;
import com.transsion.home.viewmodel.TrendingUGCViewModel;
import com.transsion.home.viewmodel.TrendingUGCViewModel$a;
import com.transsion.home.viewmodel.preload.PreloadTrendingData;
import com.transsion.home.viewmodel.preload.PreloadTrendingData$a;
import com.transsion.push.f;
import com.transsion.startup.pref.consume.AppStartDotState;
import com.transsion.startup.pref.consume.AppStartReport;
import com.transsion.startup.pref.consume.c;
import com.transsion.subroom.activity.MainActivity;
import com.transsion.subroom.activity.SplashActivity$a;
import com.transsion.subroom.activity.SplashActivity$fetchAppConfig$1;
import com.transsion.subroom.activity.SplashActivity$toMain$1;
import com.transsion.subroom.activity.j0;
import com.transsion.subroom.activity.k0;
import com.transsnet.loginapi.ILoginApi;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import rm.e;

public final class SplashActivity
extends AppCompatActivity {
    public static final SplashActivity$a f;
    private b a;
    private final Lazy b;
    private boolean c;
    private boolean d;
    private long e;

    static {
        SplashActivity$a splashActivity$a;
        f = splashActivity$a = new SplashActivity$a(null);
    }

    public SplashActivity() {
        Object object = new k0();
        this.b = object = LazyKt.b((Function0)object);
    }

    public static /* synthetic */ Handler R() {
        return SplashActivity.a0();
    }

    public static /* synthetic */ void T(SplashActivity splashActivity) {
        SplashActivity.b0(splashActivity);
    }

    public static final /* synthetic */ b U(SplashActivity splashActivity) {
        return splashActivity.a;
    }

    public static final /* synthetic */ void V(SplashActivity splashActivity, String string2, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        splashActivity.Z(string2, biddingIntermediateMaterialBean);
    }

    public static final /* synthetic */ void W(SplashActivity splashActivity, b b9) {
        splashActivity.a = b9;
    }

    private final void X() {
        Object object = com.transsion.baselib.report.launch.b.a;
        Object object2 = ((com.transsion.baselib.report.launch.b)object).b();
        long l8 = 0L;
        String string2 = "app_config_fetch_time";
        long l9 = ((MMKV)object2).getLong(string2, l8);
        long l10 = System.currentTimeMillis() - l9;
        long l11 = l10 - (l9 = 1800000L);
        long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
        if (l12 > 0) {
            object2 = rm.e.a;
            int n8 = 3;
            rm.e.p((e)object2, null, null, n8, null);
            object2 = y0.b();
            n0 n02 = o0.a((CoroutineContext)object2);
            SplashActivity$fetchAppConfig$1 splashActivity$fetchAppConfig$1 = new SplashActivity$fetchAppConfig$1(null);
            int n9 = 3;
            i.d(n02, null, null, splashActivity$fetchAppConfig$1, n9, null);
            object = ((com.transsion.baselib.report.launch.b)object).b();
            l9 = System.currentTimeMillis();
            ((MMKV)object).putLong(string2, l9);
        }
    }

    private final Handler Y() {
        return (Handler)this.b.getValue();
    }

    private final void Z(String object, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        Object object2;
        Object object3;
        Object object4;
        Object object5 = this.Y();
        Object object6 = null;
        ((Handler)object5).removeCallbacksAndMessages(null);
        object5 = AppStartReport.a;
        int n8 = 2;
        int n9 = 0;
        Object object7 = "ad_rendering";
        long l8 = 0L;
        Object object8 = object4;
        object4 = new AppStartDotState((String)object7, l8, n8, null);
        ((AppStartReport)object5).f((AppStartDotState)object4);
        boolean bl = this.c;
        if (bl) {
            return;
        }
        this.c = true;
        object8 = "success";
        bl = TextUtils.equals((CharSequence)object8, (CharSequence)object);
        object7 = "time_out";
        boolean bl2 = TextUtils.equals((CharSequence)object7, (CharSequence)object);
        if (bl2) {
            object7 = ri.c.a;
            object4 = "\u5f00\u5c4f\u5e7f\u544a\u52a0\u8f7d\u8d85\u65f6";
            object3 = "";
            object2 = "";
            n8 = 5;
            n9 = 105;
            ((ri.c)object7).k((String)object3, (String)object2, n8, n9, (String)object4, null);
        }
        if (!bl) {
            object = this.a;
            if (object != null) {
                ((AbsAdBidding)object).V();
            }
            this.a = null;
        }
        if (!bl) {
            object = com.transsion.startup.pref.consume.c.a;
            ((c)object).q();
        }
        this.setStatusBar();
        this.c0();
        this.X();
        ((AppStartReport)object5).l("splash_config");
        this.e0(bl);
        object = this.getIntent();
        object6 = "without_ad";
        object7 = null;
        bl2 = ((Intent)object).getBooleanExtra((String)object6, false);
        if (!bl2) {
            if (bl && (object7 = this.a) != null) {
                n9 = 4;
                object4 = null;
                n8 = 0;
                object3 = this;
                object2 = biddingIntermediateMaterialBean;
                AbsAdBidding.R0((AbsAdBidding)object7, this, biddingIntermediateMaterialBean, false, n9, null);
            }
        } else {
            com.transsion.startup.pref.consume.c.a.q();
            int n10 = 2;
            n8 = 0;
            object8 = "ad_end";
            long l9 = 0L;
            object6 = object;
            object = new AppStartDotState((String)object8, l9, n10, null);
            ((AppStartReport)object5).f((AppStartDotState)object);
        }
    }

    private static final Handler a0() {
        Looper looper = Looper.getMainLooper();
        Handler handler = new Handler(looper);
        return handler;
    }

    private static final void b0(SplashActivity splashActivity) {
        splashActivity.Z("time_out", null);
    }

    private final void c0() {
        PreloadTrendingData$a preloadTrendingData$a = PreloadTrendingData.n;
        preloadTrendingData$a.a().z();
        Object object = g.a;
        boolean bl = ((g)object).b();
        if (bl) {
            object = TrendingUGCViewModel.l;
            Application application = this.getApplication();
            String string2 = "getApplication(...)";
            Intrinsics.g(application, string2);
            object = ((TrendingUGCViewModel$a)object).a(application);
            if (object != null) {
                ((TrendingUGCViewModel)object).A(this);
            }
        } else {
            object = preloadTrendingData$a.a();
            ((PreloadTrendingData)object).U(this);
        }
        preloadTrendingData$a.a().G();
    }

    private final void d0() {
        this.e0(false);
    }

    private final void e0(boolean bl) {
        Object object = new Intent(this, MainActivity.class);
        ((Intent)object).putExtra("isSplashAdLoaded", bl);
        ((Context)this).startActivity((Intent)object);
        object = o0.a(y0.b());
        SplashActivity$toMain$1 splashActivity$toMain$1 = new SplashActivity$toMain$1(this, null);
        i.d((n0)object, null, null, splashActivity$toMain$1, 3, null);
        this.overridePendingTransition(0, 0);
        this.finish();
    }

    private final void setStatusBar() {
        this.getWindow().addFlags(-1 << -1);
        this.getWindow().clearFlags(0x4000000);
        this.getWindow().getDecorView().setSystemUiVisibility(13312);
    }

    public void onBackPressed() {
    }

    protected void onCreate(Bundle object) {
        String string2;
        long l8;
        String string3;
        long l9;
        Object object2;
        super.onCreate((Bundle)object);
        object = AppStartReport.a;
        int n8 = 2;
        Object object3 = "splash_start";
        long l10 = 0L;
        Object object4 = object2;
        object2 = new AppStartDotState((String)object3, l10, n8, null);
        ((AppStartReport)object).f((AppStartDotState)object2);
        e1.a.b.a(this);
        ((AppStartReport)object).l("splash_screen");
        this.e = l9 = System.currentTimeMillis();
        object4 = com.transsion.startup.pref.consume.c.a;
        ((c)object4).l(this);
        int n9 = this.isTaskRoot();
        if (n9 == 0 && (n9 = Intrinsics.c(object3 = this.getIntent().getStringExtra("from"), string3 = "deeplink")) == 0) {
            a$a.f(lg.a.a, "SplashActivity", "finish from TaskRoot", false, 4, null);
            this.finish();
            return;
        }
        boolean bl = false;
        string3 = null;
        Object object5 = new Object[0];
        object3 = (ILoginApi)TheRouter.d(ILoginApi.class, (Object[])object5);
        if (object3 != null) {
            l8 = object3.n();
            long l11 = 1L;
            object3.m(l8 += l11);
        }
        if (!(bl = ((MMKV)(object5 = ((com.transsion.baselib.report.launch.b)(object3 = com.transsion.baselib.report.launch.b.a)).b())).getBoolean(string2 = "first_start_not_show_cold_ad", false))) {
            ((c)object4).r();
            object4 = null;
            this.Z("skip", null);
            object = ((com.transsion.baselib.report.launch.b)object3).b();
            boolean bl2 = true;
            ((MMKV)object).putBoolean(string2, bl2);
        } else {
            ((c)object4).m();
            int n10 = 2;
            object2 = "ad_loading";
            long l12 = 0L;
            object4 = new AppStartDotState((String)object2, l12, n10, null);
            ((AppStartReport)object).f((AppStartDotState)object4);
            ((AppStartReport)object).l("splash_ad_load_begin");
            this.d0();
            object = this.Y();
            object4 = new j0(this);
            object3 = com.transsion.ad.scene.a.a;
            string3 = "ColdStartScene";
            n9 = ((a)object3).t(string3);
            long l13 = n9;
            l8 = 1000L;
            ((Handler)object).postDelayed((Runnable)object4, l13 *= l8);
        }
        com.transsion.push.f.a.d();
    }

    protected void onDestroy() {
        super.onDestroy();
        int n8 = 1;
        k.f(null, this, n8, null);
        b b9 = this.a;
        if (b9 != null) {
            b9.N0(null);
        }
    }

    protected void onPause() {
        super.onPause();
        k.k(null, this, 1, null);
    }

    protected void onResume() {
        super.onResume();
        k.o(null, this, 1, null);
    }

    public void onWindowFocusChanged(boolean bl) {
        if (bl) {
            AppStartReport appStartReport = AppStartReport.a;
            int n8 = 2;
            String string2 = "splash_resume";
            long l8 = 0L;
            AppStartDotState appStartDotState = new AppStartDotState(string2, l8, n8, null);
            appStartReport.f(appStartDotState);
        }
    }
}

