package com.transsion.subroom.activity;

import ak.g;
import android.annotation.SuppressLint;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import com.cloud.tmc.kernel.minicover.NativeComponentConstants;
import com.therouter.TheRouter;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.splash.b;
import com.transsion.baseui.activity.k;
import com.transsion.home.viewmodel.TrendingUGCViewModel;
import com.transsion.home.viewmodel.preload.PreloadTrendingData;
import com.transsion.push.f;
import com.transsion.startup.pref.consume.AppStartDotState;
import com.transsion.startup.pref.consume.AppStartReport;
import com.transsnet.loginapi.ILoginApi;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import ri.c;
import rm.e;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\t\n\u0002\b\u0005\b\u0007\u0018\u0000 /2\u00020\u0001:\u0001\u001eB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\n\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0003J\u0019\u0010\u0010\u001a\u00020\u00042\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u0019\u0010\u0015\u001a\u00020\u00042\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0019\u0010\u0011J\u000f\u0010\u001a\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001b\u0010\u0003J\u000f\u0010\u001c\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u001c\u0010\u0003R\u0018\u0010 \u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u001b\u0010&\u001a\u00020!8BX\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0016\u0010(\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010\nR\u0016\u0010*\u001a\u00020\u000e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010\nR\u0016\u0010.\u001a\u00020+8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u00060"}, d2 = {"Lcom/transsion/subroom/activity/SplashActivity;", "Landroidx/appcompat/app/AppCompatActivity;", "<init>", "()V", "", "d0", "", "state", "Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;", "maxEcpmObject", "Z", "(Ljava/lang/String;Lcom/transsion/ad/bidding/base/BiddingIntermediateMaterialBean;)V", "c0", "X", "", "isSplashAdLoaded", "e0", "(Z)V", "setStatusBar", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onBackPressed", "hasFocus", "onWindowFocusChanged", "onResume", "onPause", "onDestroy", "Lcom/transsion/ad/bidding/splash/b;", "a", "Lcom/transsion/ad/bidding/splash/b;", "splashManager", "Landroid/os/Handler;", "b", "Lkotlin/Lazy;", "Y", "()Landroid/os/Handler;", "mHandler", "c", "isBackups", "d", "isAdLoadStarted", "", "e", "J", "startTime", "f", "app_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"CustomSplashScreen"})
/* compiled from: source */
public final class SplashActivity extends AppCompatActivity {

    /* renamed from: f  reason: collision with root package name */
    public static final a f82f = new a((DefaultConstructorMarker) null);
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public b f83a;

    /* renamed from: b  reason: collision with root package name */
    private final Lazy f84b = LazyKt.b(new k0());

    /* renamed from: c  reason: collision with root package name */
    private boolean f85c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f86d;

    /* renamed from: e  reason: collision with root package name */
    private long f87e;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    private final void d0() {
        e0(false);
    }

    public void onBackPressed() {
    }

    private final void X() {
        com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
        if (System.currentTimeMillis() - bVar.b().getLong("app_config_fetch_time", 0) > 1800000) {
            e.p(e.f2496a, (String) null, (String) null, 3, (Object) null);
            t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new SplashActivity$fetchAppConfig$1((Continuation<? super SplashActivity$fetchAppConfig$1>) null), 3, (Object) null);
            bVar.b().putLong("app_config_fetch_time", System.currentTimeMillis());
        }
    }

    private final Handler Y() {
        return (Handler) this.f84b.getValue();
    }

    /* access modifiers changed from: private */
    public static final Handler a0() {
        return new Handler(Looper.getMainLooper());
    }

    /* access modifiers changed from: private */
    public static final void b0(SplashActivity splashActivity) {
        splashActivity.Z("time_out", (BiddingIntermediateMaterialBean) null);
    }

    private final void c0() {
        PreloadTrendingData.a aVar = PreloadTrendingData.f1831n;
        aVar.a().z();
        if (g.f50097a.b()) {
            TrendingUGCViewModel.a aVar2 = TrendingUGCViewModel.f54911l;
            Application application = getApplication();
            Intrinsics.g(application, "getApplication(...)");
            TrendingUGCViewModel a11 = aVar2.a(application);
            if (a11 != null) {
                a11.A(this);
            }
        } else {
            aVar.a().U(this);
        }
        aVar.a().G();
    }

    private final void e0(boolean z10) {
        Intent intent = new Intent(this, MainActivity.class);
        intent.putExtra("isSplashAdLoaded", z10);
        startActivity(intent);
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new SplashActivity$toMain$1(this, (Continuation<? super SplashActivity$toMain$1>) null), 3, (Object) null);
        overridePendingTransition(0, 0);
        finish();
    }

    public void onWindowFocusChanged(boolean z10) {
        if (z10) {
            AppStartReport.f2065a.f(new AppStartDotState(AppStartDotState.SPLASH_RESUME, 0, 2, (DefaultConstructorMarker) null));
        }
    }

    /* access modifiers changed from: private */
    public final void Z(String str, BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        b bVar;
        Y().removeCallbacksAndMessages((Object) null);
        AppStartReport appStartReport = AppStartReport.f2065a;
        appStartReport.f(new AppStartDotState(AppStartDotState.AD_RENDERING, 0, 2, (DefaultConstructorMarker) null));
        if (!this.f85c) {
            this.f85c = true;
            boolean equals = TextUtils.equals(NativeComponentConstants.KEY_COMPONENT_RESULT_SUCCESS, str);
            if (TextUtils.equals("time_out", str)) {
                c.f63032a.k("", "", 5, 105, "开屏广告加载超时", (String) null);
            }
            if (!equals) {
                b bVar2 = this.f83a;
                if (bVar2 != null) {
                    bVar2.V();
                }
                this.f83a = null;
            }
            if (!equals) {
                com.transsion.startup.pref.consume.c.f66723a.q();
            }
            setStatusBar();
            c0();
            X();
            appStartReport.l("splash_config");
            e0(equals);
            if (getIntent().getBooleanExtra("without_ad", false)) {
                com.transsion.startup.pref.consume.c.f66723a.q();
                appStartReport.f(new AppStartDotState(AppStartDotState.AD_END, 0, 2, (DefaultConstructorMarker) null));
            } else if (equals && (bVar = this.f83a) != null) {
                AbsAdBidding.R0(bVar, this, biddingIntermediateMaterialBean, false, 4, (Object) null);
            }
        }
    }

    private final void setStatusBar() {
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().clearFlags(67108864);
        getWindow().getDecorView().setSystemUiVisibility(13312);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        AppStartReport appStartReport = AppStartReport.f2065a;
        appStartReport.f(new AppStartDotState(AppStartDotState.SPLASH_START, 0, 2, (DefaultConstructorMarker) null));
        e1.a.f17776b.a(this);
        appStartReport.l("splash_screen");
        this.f87e = System.currentTimeMillis();
        com.transsion.startup.pref.consume.c cVar = com.transsion.startup.pref.consume.c.f66723a;
        cVar.l(this);
        if (isTaskRoot() || Intrinsics.c(getIntent().getStringExtra("from"), "deeplink")) {
            ILoginApi iLoginApi = (ILoginApi) TheRouter.d(ILoginApi.class, new Object[0]);
            if (iLoginApi != null) {
                iLoginApi.m(iLoginApi.n() + 1);
            }
            com.transsion.baselib.report.launch.b bVar = com.transsion.baselib.report.launch.b.f1681a;
            if (!bVar.b().getBoolean("first_start_not_show_cold_ad", false)) {
                cVar.r();
                Z("skip", (BiddingIntermediateMaterialBean) null);
                bVar.b().putBoolean("first_start_not_show_cold_ad", true);
            } else {
                cVar.m();
                appStartReport.f(new AppStartDotState(AppStartDotState.AD_LOADING, 0, 2, (DefaultConstructorMarker) null));
                appStartReport.l("splash_ad_load_begin");
                d0();
                Y().postDelayed(new j0(this), ((long) com.transsion.ad.scene.a.f51559a.t("ColdStartScene")) * 1000);
            }
            f.f59682a.d();
            return;
        }
        a.C0299a.f(lg.a.f27369a, "SplashActivity", "finish from TaskRoot", false, 4, (Object) null);
        finish();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        k.f((String) null, this, 1, (Object) null);
        b bVar = this.f83a;
        if (bVar != null) {
            bVar.N0((di.a) null);
        }
    }

    /* access modifiers changed from: protected */
    public void onPause() {
        super.onPause();
        k.k((String) null, this, 1, (Object) null);
    }

    /* access modifiers changed from: protected */
    public void onResume() {
        super.onResume();
        k.o((String) null, this, 1, (Object) null);
    }
}
