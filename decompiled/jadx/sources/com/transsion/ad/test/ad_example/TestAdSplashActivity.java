package com.transsion.ad.test.ad_example;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.splash.b;
import com.transsion.ad.monopoly.model.AdMaterialList;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.plan.AdPlanUtil;
import com.transsion.ad.test.TestBaseActivity;
import ji.a0;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import oi.b;

@Metadata(d1 = {"\u00009\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\b\u0005*\u0001\u0015\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0014¢\u0006\u0004\b\f\u0010\u0003R\u0016\u0010\u0010\u001a\u00020\r8\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0014\u001a\u00020\u00118\u0002@\u0002X.¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/transsion/ad/test/ad_example/TestAdSplashActivity;", "Lcom/transsion/ad/test/TestBaseActivity;", "<init>", "()V", "", "getLogTag", "()Ljava/lang/String;", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onDestroy", "Lcom/transsion/ad/bidding/splash/b;", "a", "Lcom/transsion/ad/bidding/splash/b;", "splashManager", "Lji/a0;", "b", "Lji/a0;", "binding", "com/transsion/ad/test/ad_example/TestAdSplashActivity$a", "c", "Lcom/transsion/ad/test/ad_example/TestAdSplashActivity$a;", "splashListener", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SuppressLint({"CustomSplashScreen"})
/* compiled from: source */
public final class TestAdSplashActivity extends TestBaseActivity {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public b f51676a;

    /* renamed from: b  reason: collision with root package name */
    private a0 f51677b;
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public final a f51678c = new a(this);

    /* compiled from: source */
    public static final class a extends di.a {

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ TestAdSplashActivity f51679d;

        a(TestAdSplashActivity testAdSplashActivity) {
            this.f51679d = testAdSplashActivity;
        }

        public void i(TAdErrorCode tAdErrorCode) {
            String str;
            super.i(tAdErrorCode);
            TestAdSplashActivity testAdSplashActivity = this.f51679d;
            if (tAdErrorCode != null) {
                str = tAdErrorCode.getErrorMessage();
            } else {
                str = null;
            }
            b.a.c(testAdSplashActivity, 6, "onBiddingError() --> p0 = " + str, (String) null, false, 12, (Object) null);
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
            com.transsion.ad.bidding.splash.b U = this.f51679d.f51676a;
            if (U == null) {
                Intrinsics.z("splashManager");
                bVar = null;
            } else {
                bVar = U;
            }
            AbsAdBidding.R0(bVar, this.f51679d, biddingIntermediateMaterialBean, false, 4, (Object) null);
        }

        public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
            super.m(biddingIntermediateMaterialBean);
            this.f51679d.finish();
        }
    }

    /* access modifiers changed from: private */
    public static final void V(TestAdSplashActivity testAdSplashActivity, View view) {
        t1 unused = k.d(v.a(testAdSplashActivity), (CoroutineContext) null, (CoroutineStart) null, new TestAdSplashActivity$onCreate$1$1(testAdSplashActivity, (Continuation<? super TestAdSplashActivity$onCreate$1$1>) null), 3, (Object) null);
    }

    public String getLogTag() {
        return "ad_s";
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        a0 c11 = a0.c(getLayoutInflater());
        this.f51677b = c11;
        a0 a0Var = null;
        if (c11 == null) {
            Intrinsics.z("binding");
            c11 = null;
        }
        setContentView((View) c11.getRoot());
        this.f51676a = new com.transsion.ad.bidding.splash.b();
        a0 a0Var2 = this.f51677b;
        if (a0Var2 == null) {
            Intrinsics.z("binding");
        } else {
            a0Var = a0Var2;
        }
        a0Var.f62046b.setOnClickListener(new d0(this));
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
    }
}
