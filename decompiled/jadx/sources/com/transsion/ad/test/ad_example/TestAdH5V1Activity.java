package com.transsion.ad.test.ad_example;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebSettings;
import android.webkit.WebView;
import androidx.lifecycle.v;
import com.github.lzyzsd.jsbridge.BridgeWebView;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.splash.b;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanUtil;
import com.transsion.ad.test.TestBaseActivity;
import ji.l;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import oi.b;

@Metadata(d1 = {"\u0000A\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001\u0019\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\u0003J\u0015\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001d"}, d2 = {"Lcom/transsion/ad/test/ad_example/TestAdH5V1Activity;", "Lcom/transsion/ad/test/TestBaseActivity;", "<init>", "()V", "", "getLogTag", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Landroid/webkit/WebView;", "webview", "Y", "(Landroid/webkit/WebView;)V", "Lcom/transsion/ad/bidding/splash/b;", "a", "Lcom/transsion/ad/bidding/splash/b;", "splashManager", "Lji/l;", "b", "Lji/l;", "binding", "com/transsion/ad/test/ad_example/TestAdH5V1Activity$a", "c", "Lcom/transsion/ad/test/ad_example/TestAdH5V1Activity$a;", "splashListener", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"CustomSplashScreen"})
/* compiled from: source */
public final class TestAdH5V1Activity extends TestBaseActivity {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public b f51643a;

    /* renamed from: b  reason: collision with root package name */
    private l f51644b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final a f51645c = new a(this);

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TestAdH5V1Activity f51646d;

        a(TestAdH5V1Activity testAdH5V1Activity) {
            this.f51646d = testAdH5V1Activity;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            String str;
            super.i(tAdErrorCode);
            TestAdH5V1Activity testAdH5V1Activity = this.f51646d;
            if (tAdErrorCode != null) {
                str = tAdErrorCode.getErrorMessage();
            } else {
                str = null;
            }
            b.a.c(testAdH5V1Activity, 6, "onBiddingError() --> p0 = " + str, (String) null, false, 12, (Object) null);
        }

        public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            AdPlans adPlans;
            String str;
            com.transsion.ad.bidding.splash.b bVar;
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
            com.transsion.ad.bidding.splash.b X2 = this.f51646d.f51643a;
            if (X2 == null) {
                Intrinsics.z("splashManager");
                bVar = null;
            } else {
                bVar = X2;
            }
            AbsAdBidding.R0(bVar, this.f51646d, biddingIntermediateMaterialBean, false, 4, (Object) null);
        }

        public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.m(biddingIntermediateMaterialBean);
            this.f51646d.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final void Z(TestAdH5V1Activity testAdH5V1Activity, View view) {
        t1 unused = k.d(v.a(testAdH5V1Activity), (CoroutineContext) null, (CoroutineStart) null, new TestAdH5V1Activity$onCreate$1$1(testAdH5V1Activity, (Continuation<? super TestAdH5V1Activity$onCreate$1$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void a0(TestAdH5V1Activity testAdH5V1Activity, View view) {
        t1 unused = k.d(v.a(testAdH5V1Activity), (CoroutineContext) null, (CoroutineStart) null, new TestAdH5V1Activity$onCreate$2$1(testAdH5V1Activity, (Continuation<? super TestAdH5V1Activity$onCreate$2$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void b0(TestAdH5V1Activity testAdH5V1Activity, View view) {
        l lVar = testAdH5V1Activity.f51644b;
        l lVar2 = null;
        if (lVar == null) {
            Intrinsics.z("binding");
            lVar = null;
        }
        BridgeWebView bridgeWebView = lVar.f62167i;
        Intrinsics.g(bridgeWebView, "webview");
        testAdH5V1Activity.Y(bridgeWebView);
        l lVar3 = testAdH5V1Activity.f51644b;
        if (lVar3 == null) {
            Intrinsics.z("binding");
            lVar3 = null;
        }
        String obj = lVar3.f62166h.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            obj = "https://www.baidu.com";
        }
        l lVar4 = testAdH5V1Activity.f51644b;
        if (lVar4 == null) {
            Intrinsics.z("binding");
        } else {
            lVar2 = lVar4;
        }
        lVar2.f62167i.loadUrl(obj);
    }

    /* access modifiers changed from: private */
    public static final void c0(TestAdH5V1Activity testAdH5V1Activity, View view) {
        l lVar = testAdH5V1Activity.f51644b;
        l lVar2 = null;
        if (lVar == null) {
            Intrinsics.z("binding");
            lVar = null;
        }
        WebView webView = lVar.f62164f;
        Intrinsics.g(webView, "sysWebview");
        testAdH5V1Activity.Y(webView);
        l lVar3 = testAdH5V1Activity.f51644b;
        if (lVar3 == null) {
            Intrinsics.z("binding");
            lVar3 = null;
        }
        String obj = lVar3.f62166h.getText().toString();
        if (TextUtils.isEmpty(obj)) {
            obj = "https://www.baidu.com";
        }
        l lVar4 = testAdH5V1Activity.f51644b;
        if (lVar4 == null) {
            Intrinsics.z("binding");
        } else {
            lVar2 = lVar4;
        }
        lVar2.f62164f.loadUrl(obj);
    }

    public final void Y(WebView webView) {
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
        this.f51644b = c11;
        l lVar = null;
        if (c11 == null) {
            Intrinsics.z("binding");
            c11 = null;
        }
        setContentView((View) c11.getRoot());
        this.f51643a = new com.transsion.ad.bidding.splash.b();
        l lVar2 = this.f51644b;
        if (lVar2 == null) {
            Intrinsics.z("binding");
            lVar2 = null;
        }
        lVar2.f62162d.setOnClickListener(new s(this));
        l lVar3 = this.f51644b;
        if (lVar3 == null) {
            Intrinsics.z("binding");
            lVar3 = null;
        }
        lVar3.f62161c.setOnClickListener(new t(this));
        l lVar4 = this.f51644b;
        if (lVar4 == null) {
            Intrinsics.z("binding");
            lVar4 = null;
        }
        lVar4.f62160b.setOnClickListener(new u(this));
        l lVar5 = this.f51644b;
        if (lVar5 == null) {
            Intrinsics.z("binding");
        } else {
            lVar = lVar5;
        }
        lVar.f62163e.setOnClickListener(new v(this));
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        l lVar = this.f51644b;
        l lVar2 = null;
        if (lVar == null) {
            Intrinsics.z("binding");
            lVar = null;
        }
        lVar.f62167i.destroy();
        l lVar3 = this.f51644b;
        if (lVar3 == null) {
            Intrinsics.z("binding");
        } else {
            lVar2 = lVar3;
        }
        lVar2.f62164f.destroy();
    }
}
