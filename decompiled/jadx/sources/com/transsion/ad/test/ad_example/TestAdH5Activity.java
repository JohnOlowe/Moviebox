package com.transsion.ad.test.ad_example;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.lifecycle.v;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanUtil;
import com.transsion.ad.test.TestBaseActivity;
import java.util.Map;
import ji.l;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import oi.b;

@Metadata(d1 = {"\u0000I\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b*\u0001\u001a\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\r\u0010\f\u001a\u00020\t¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\tH\u0014¢\u0006\u0004\b\r\u0010\u0003J\u0015\u0010\u0010\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0015\u001a\u00020\u00128\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001d\u001a\u00020\u001a8\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR$\u0010%\u001a\u0004\u0018\u00010\u001e8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006&"}, d2 = {"Lcom/transsion/ad/test/ad_example/TestAdH5Activity;", "Lcom/transsion/ad/test/TestBaseActivity;", "<init>", "()V", "", "getLogTag", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "a0", "onDestroy", "Landroid/webkit/WebView;", "webview", "b0", "(Landroid/webkit/WebView;)V", "Lcom/transsion/ad/bidding/interstitial/BiddingInterstitialManager;", "a", "Lcom/transsion/ad/bidding/interstitial/BiddingInterstitialManager;", "interstitialManager", "Lji/l;", "b", "Lji/l;", "binding", "com/transsion/ad/test/ad_example/TestAdH5Activity$a", "c", "Lcom/transsion/ad/test/ad_example/TestAdH5Activity$a;", "splashListener", "Landroid/os/Handler;", "d", "Landroid/os/Handler;", "getStatusHandler", "()Landroid/os/Handler;", "setStatusHandler", "(Landroid/os/Handler;)V", "statusHandler", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"CustomSplashScreen"})
/* compiled from: source */
public final class TestAdH5Activity extends TestBaseActivity {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public BiddingInterstitialManager f51638a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public l f51639b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final a f51640c = new a(this);

    /* renamed from: d  reason: collision with root package name */
    private Handler f51641d;

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TestAdH5Activity f51642d;

        a(TestAdH5Activity testAdH5Activity) {
            this.f51642d = testAdH5Activity;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            String str;
            super.i(tAdErrorCode);
            TestAdH5Activity testAdH5Activity = this.f51642d;
            if (tAdErrorCode != null) {
                str = tAdErrorCode.getErrorMessage();
            } else {
                str = null;
            }
            b.a.c(testAdH5Activity, 6, "onBiddingError() --> p0 = " + str, (String) null, false, 12, (Object) null);
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            AdPlans adPlans;
            String str;
            BiddingInterstitialManager biddingInterstitialManager;
            super.j(biddingIntermediateMaterialBean);
            oi.a aVar = oi.a.f62864a;
            AdPlanUtil adPlanUtil = AdPlanUtil.f51525a;
            if (biddingIntermediateMaterialBean != null) {
                adPlans = biddingIntermediateMaterialBean.getPlans();
            } else {
                adPlans = null;
            }
            AdMaterialList a11 = adPlanUtil.a(adPlans);
            if (a11 != null) {
                str = a11.getH5Link();
            } else {
                str = null;
            }
            oi.a.g(aVar, "SplashH5", "h5:" + str, 0, false, 12, (Object) null);
            BiddingInterstitialManager Y = this.f51642d.f51638a;
            if (Y == null) {
                Intrinsics.z("interstitialManager");
                biddingInterstitialManager = null;
            } else {
                biddingInterstitialManager = Y;
            }
            AbsAdBidding.R0(biddingInterstitialManager, this.f51642d, biddingIntermediateMaterialBean, false, 4, (Object) null);
        }

        public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.m(biddingIntermediateMaterialBean);
            this.f51642d.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final void c0(TestAdH5Activity testAdH5Activity, View view) {
        t1 unused = k.d(v.a(testAdH5Activity), (CoroutineContext) null, (CoroutineStart) null, new TestAdH5Activity$onCreate$1$1(testAdH5Activity, (Continuation<? super TestAdH5Activity$onCreate$1$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final boolean d0(TestAdH5Activity testAdH5Activity, Message message) {
        Intrinsics.h(message, "it");
        testAdH5Activity.a0();
        Handler handler = testAdH5Activity.f51641d;
        if (handler == null) {
            return true;
        }
        handler.sendEmptyMessageDelayed(0, 1000);
        return true;
    }

    /* access modifiers changed from: private */
    public static final void f0(TestAdH5Activity testAdH5Activity, View view) {
        l lVar = testAdH5Activity.f51639b;
        l lVar2 = null;
        if (lVar == null) {
            Intrinsics.z("binding");
            lVar = null;
        }
        BridgeWebView bridgeWebView = lVar.f62167i;
        Intrinsics.g(bridgeWebView, "webview");
        testAdH5Activity.b0(bridgeWebView);
        l lVar3 = testAdH5Activity.f51639b;
        if (lVar3 == null) {
            Intrinsics.z("binding");
            lVar3 = null;
        }
        String obj = lVar3.f62166h.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            obj = "https://www.baidu.com";
        }
        l lVar4 = testAdH5Activity.f51639b;
        if (lVar4 == null) {
            Intrinsics.z("binding");
        } else {
            lVar2 = lVar4;
        }
        lVar2.f62167i.loadUrl(obj);
    }

    /* access modifiers changed from: private */
    public static final void g0(TestAdH5Activity testAdH5Activity, View view) {
        l lVar = testAdH5Activity.f51639b;
        l lVar2 = null;
        if (lVar == null) {
            Intrinsics.z("binding");
            lVar = null;
        }
        WebView webView = lVar.f62164f;
        Intrinsics.g(webView, "sysWebview");
        testAdH5Activity.b0(webView);
        l lVar3 = testAdH5Activity.f51639b;
        if (lVar3 == null) {
            Intrinsics.z("binding");
            lVar3 = null;
        }
        String obj = lVar3.f62166h.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            obj = "https://www.baidu.com";
        }
        l lVar4 = testAdH5Activity.f51639b;
        if (lVar4 == null) {
            Intrinsics.z("binding");
        } else {
            lVar2 = lVar4;
        }
        lVar2.f62164f.loadUrl(obj);
    }

    public final void a0() {
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new TestAdH5Activity$checkStatus$1(this, (Continuation<? super TestAdH5Activity$checkStatus$1>) null), 3, (Object) null);
    }

    public final void b0(WebView webView) {
        Intrinsics.h(webView, "webview");
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setDomStorageEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setBlockNetworkImage(false);
        settings.setMixedContentMode(0);
        settings.setCacheMode(-1);
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setUseWideViewPort(true);
        settings.setLoadWithOverviewMode(true);
    }

    public String getLogTag() {
        return "ad_s";
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        l c11 = l.c(getLayoutInflater());
        this.f51639b = c11;
        l lVar = null;
        if (c11 == null) {
            Intrinsics.z("binding");
            c11 = null;
        }
        setContentView((View) c11.getRoot());
        this.f51638a = new BiddingInterstitialManager();
        l lVar2 = this.f51639b;
        if (lVar2 == null) {
            Intrinsics.z("binding");
            lVar2 = null;
        }
        lVar2.f62162d.setOnClickListener(new n(this));
        this.f51641d = new Handler(new o(this));
        BiddingInterstitialManager.Companion.b(BiddingInterstitialManager.f51323w, "MBInterstitialTestId", (Map) null, 2, (Object) null);
        Handler handler = this.f51641d;
        if (handler != null) {
            handler.sendEmptyMessageDelayed(0, 1000);
        }
        l lVar3 = this.f51639b;
        if (lVar3 == null) {
            Intrinsics.z("binding");
            lVar3 = null;
        }
        lVar3.f62161c.setOnClickListener(new p());
        l lVar4 = this.f51639b;
        if (lVar4 == null) {
            Intrinsics.z("binding");
            lVar4 = null;
        }
        lVar4.f62160b.setOnClickListener(new q(this));
        l lVar5 = this.f51639b;
        if (lVar5 == null) {
            Intrinsics.z("binding");
        } else {
            lVar = lVar5;
        }
        lVar.f62163e.setOnClickListener(new r(this));
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        l lVar = this.f51639b;
        l lVar2 = null;
        if (lVar == null) {
            Intrinsics.z("binding");
            lVar = null;
        }
        lVar.f62167i.destroy();
        l lVar3 = this.f51639b;
        if (lVar3 == null) {
            Intrinsics.z("binding");
        } else {
            lVar2 = lVar3;
        }
        lVar2.f62164f.destroy();
    }

    /* access modifiers changed from: private */
    public static final void e0(View view) {
    }
}
