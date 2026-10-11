package com.transsion.subroom.activity;

import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.therouter.TheRouter;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.memberapi.IPremiumApi;
import di.a;
import hi.c;
import ii.b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import lg.a;

/* compiled from: source */
public final class MainDialogAdManager extends a {

    /* renamed from: d  reason: collision with root package name */
    private MainActivity f66747d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public BiddingInterstitialManager f66748e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f66749f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final String f66750g = "MainDialogInterstitialScene";

    private final void D(MainActivity mainActivity) {
        b bVar = b.f61994a;
        if (bVar.a(this.f66750g)) {
            if (c.f61635a.a()) {
                b.d(bVar, this.f66750g, false, 2, (Object) null);
            } else if (this.f66748e != null) {
                b.d(bVar, this.f66750g, false, 2, (Object) null);
            } else {
                this.f66747d = mainActivity;
                t1 unused = k.d(v.a(mainActivity), (CoroutineContext) null, (CoroutineStart) null, new MainDialogAdManager$loadAd$1(this, (Continuation<? super MainDialogAdManager$loadAd$1>) null), 3, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit F(MainDialogAdManager mainDialogAdManager) {
        mainDialogAdManager.f66749f = true;
        b.g(b.f61994a, mainDialogAdManager.f66750g, (Function0) null, 2, (Object) null);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit G(MainDialogAdManager mainDialogAdManager) {
        mainDialogAdManager.f66749f = false;
        b.f61994a.e(mainDialogAdManager.f66750g, true);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit H(MainDialogAdManager mainDialogAdManager, MainActivity mainActivity, Throwable th2) {
        Intrinsics.h(th2, "it");
        a.C0299a aVar = lg.a.f27369a;
        String message = th2.getMessage();
        a.C0299a.f(aVar, "premium_discount", "会员促销弹窗展示失败 --> " + message + " --> 继续展示首页广告", false, 4, (Object) null);
        mainDialogAdManager.D(mainActivity);
        return Unit.f74408a;
    }

    private final void I() {
        BiddingInterstitialManager biddingInterstitialManager = this.f66748e;
        if (biddingInterstitialManager != null) {
            biddingInterstitialManager.V();
        }
        this.f66748e = null;
        this.f66747d = null;
        this.f66749f = false;
    }

    public final void E(MainActivity mainActivity) {
        Intrinsics.h(mainActivity, "activity");
        if (this.f66749f) {
            a.C0299a.f(lg.a.f27369a, "premium_discount", "首页弹窗 --> 已有弹窗正在展示", false, 4, (Object) null);
        } else if (!b.f61994a.a(this.f66750g)) {
            a.C0299a.f(lg.a.f27369a, "premium_discount", "首页弹窗 --> 不满足展示条件", false, 4, (Object) null);
        } else {
            IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
            if (iPremiumApi != null) {
                iPremiumApi.d(mainActivity, this.f66750g, (Function0) null, new y(this), new z(this), new a0(this, mainActivity));
            }
        }
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        b.f61994a.e(this.f66750g, false);
        I();
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        b bVar = b.f61994a;
        if (bVar.a(this.f66750g)) {
            BiddingInterstitialManager biddingInterstitialManager = this.f66748e;
            if (biddingInterstitialManager != null) {
                AbsAdBidding.R0(biddingInterstitialManager, this.f66747d, biddingIntermediateMaterialBean, false, 4, (Object) null);
            }
            this.f66749f = true;
            b.g(bVar, this.f66750g, (Function0) null, 2, (Object) null);
        }
    }

    public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.m(biddingIntermediateMaterialBean);
        b.f61994a.e(this.f66750g, true);
        I();
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        b.f61994a.e(this.f66750g, false);
        I();
    }
}
