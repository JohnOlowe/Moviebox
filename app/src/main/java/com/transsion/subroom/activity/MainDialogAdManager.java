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

/* compiled from: source */
public final class MainDialogAdManager extends a {

    /* renamed from: d  reason: collision with root package name */
    private MainActivity d;
    /* access modifiers changed from: private */

    /* renamed from: e  reason: collision with root package name */
    public BiddingInterstitialManager e;

    /* renamed from: f  reason: collision with root package name */
    private boolean f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public final String g = "MainDialogInterstitialScene";

    private final void D(MainActivity mainActivity) {
        b bVar = b.a;
        if (bVar.a(this.g)) {
            if (c.a.a()) {
                b.d(bVar, this.g, false, 2, (Object) null);
            } else if (this.e != null) {
                b.d(bVar, this.g, false, 2, (Object) null);
            } else {
                this.d = mainActivity;
                t1 unused = kotlinx.coroutines.i.d(v.a(mainActivity), (CoroutineContext) null, (CoroutineStart) null, new MainDialogAdManager$loadAd$1(this, (Continuation) null), 3, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final Unit F(MainDialogAdManager mainDialogAdManager) {
        mainDialogAdManager.f = true;
        b.g(b.a, mainDialogAdManager.g, (Function0) null, 2, (Object) null);
        return Unit.a;
    }

    /* access modifiers changed from: private */
    public static final Unit G(MainDialogAdManager mainDialogAdManager) {
        mainDialogAdManager.f = false;
        b.a.e(mainDialogAdManager.g, true);
        return Unit.a;
    }

    /* access modifiers changed from: private */
    public static final Unit H(MainDialogAdManager mainDialogAdManager, MainActivity mainActivity, Throwable th2) {
        Intrinsics.h(th2, "it");
        lg.a.a aVar = lg.a.a;
        String message = th2.getMessage();
        lg.a.a.f(aVar, "premium_discount", "会员促销弹窗展示失败 --> " + message + " --> 继续展示首页广告", false, 4, (Object) null);
        mainDialogAdManager.D(mainActivity);
        return Unit.a;
    }

    private final void I() {
        BiddingInterstitialManager biddingInterstitialManager = this.e;
        if (biddingInterstitialManager != null) {
            biddingInterstitialManager.V();
        }
        this.e = null;
        this.d = null;
        this.f = false;
    }

    public final void E(MainActivity mainActivity) {
        Intrinsics.h(mainActivity, "activity");
        if (this.f) {
            lg.a.a.f(lg.a.a, "premium_discount", "首页弹窗 --> 已有弹窗正在展示", false, 4, (Object) null);
        } else if (!b.a.a(this.g)) {
            lg.a.a.f(lg.a.a, "premium_discount", "首页弹窗 --> 不满足展示条件", false, 4, (Object) null);
        } else {
            IPremiumApi iPremiumApi = (IPremiumApi) TheRouter.d(IPremiumApi.class, new Object[0]);
            if (iPremiumApi != null) {
                iPremiumApi.d(mainActivity, this.g, (Function0) null, new y(this), new z(this), new a0(this, mainActivity));
            }
        }
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        b.a.e(this.g, false);
        I();
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.j(biddingIntermediateMaterialBean);
        b bVar = b.a;
        if (bVar.a(this.g)) {
            BiddingInterstitialManager biddingInterstitialManager = this.e;
            if (biddingInterstitialManager != null) {
                AbsAdBidding.R0(biddingInterstitialManager, this.d, biddingIntermediateMaterialBean, false, 4, (Object) null);
            }
            this.f = true;
            b.g(bVar, this.g, (Function0) null, 2, (Object) null);
        }
    }

    public void m(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.m(biddingIntermediateMaterialBean);
        b.a.e(this.g, true);
        I();
    }

    public void p(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        super.p(biddingIntermediateMaterialBean);
        b.a.e(this.g, false);
        I();
    }
}
