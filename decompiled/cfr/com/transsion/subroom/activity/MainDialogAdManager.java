/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.activity;

import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.therouter.TheRouter;
import com.transsion.ad.bidding.base.AbsAdBidding;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.memberapi.IPremiumApi;
import com.transsion.subroom.activity.MainActivity;
import com.transsion.subroom.activity.MainDialogAdManager$loadAd$1;
import com.transsion.subroom.activity.a0;
import com.transsion.subroom.activity.y;
import com.transsion.subroom.activity.z;
import di.a;
import hi.c;
import ii.b;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import lg.a$a;

public final class MainDialogAdManager
extends a {
    private MainActivity d;
    private BiddingInterstitialManager e;
    private boolean f;
    private final String g;

    public MainDialogAdManager() {
        this.g = "MainDialogInterstitialScene";
    }

    public static final /* synthetic */ BiddingInterstitialManager A(MainDialogAdManager mainDialogAdManager) {
        return mainDialogAdManager.e;
    }

    public static final /* synthetic */ String B(MainDialogAdManager mainDialogAdManager) {
        return mainDialogAdManager.g;
    }

    public static final /* synthetic */ void C(MainDialogAdManager mainDialogAdManager, BiddingInterstitialManager biddingInterstitialManager) {
        mainDialogAdManager.e = biddingInterstitialManager;
    }

    private final void D(MainActivity object) {
        b b9 = b.a;
        Object object2 = this.g;
        boolean bl = b9.a((String)object2);
        if (!bl) {
            return;
        }
        object2 = c.a;
        bl = ((c)object2).a();
        int n8 = 2;
        if (bl) {
            object = this.g;
            b.d(b9, (String)object, false, n8, null);
            return;
        }
        object2 = this.e;
        if (object2 != null) {
            object = this.g;
            b.d(b9, (String)object, false, n8, null);
            return;
        }
        this.d = object;
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a((u)object);
        MainDialogAdManager$loadAd$1 mainDialogAdManager$loadAd$1 = new MainDialogAdManager$loadAd$1(this, null);
        i.d(lifecycleCoroutineScope, null, null, mainDialogAdManager$loadAd$1, 3, null);
    }

    private static final Unit F(MainDialogAdManager object) {
        ((MainDialogAdManager)object).f = true;
        b b9 = b.a;
        object = ((MainDialogAdManager)object).g;
        b.g(b9, (String)object, null, 2, null);
        return Unit.a;
    }

    private static final Unit G(MainDialogAdManager object) {
        ((MainDialogAdManager)object).f = false;
        b b9 = b.a;
        object = ((MainDialogAdManager)object).g;
        b9.e((String)object, true);
        return Unit.a;
    }

    private static final Unit H(MainDialogAdManager mainDialogAdManager, MainActivity mainActivity, Throwable object) {
        Intrinsics.h(object, "it");
        a$a a$a = lg.a.a;
        object = ((Throwable)object).getMessage();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\u4f1a\u5458\u4fc3\u9500\u5f39\u7a97\u5c55\u793a\u5931\u8d25 --> ");
        stringBuilder.append((String)object);
        stringBuilder.append(" --> \u7ee7\u7eed\u5c55\u793a\u9996\u9875\u5e7f\u544a");
        String string2 = stringBuilder.toString();
        a$a.f(a$a, "premium_discount", string2, false, 4, null);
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

    public static /* synthetic */ Unit x(MainDialogAdManager mainDialogAdManager) {
        return MainDialogAdManager.F(mainDialogAdManager);
    }

    public static /* synthetic */ Unit y(MainDialogAdManager mainDialogAdManager) {
        return MainDialogAdManager.G(mainDialogAdManager);
    }

    public static /* synthetic */ Unit z(MainDialogAdManager mainDialogAdManager, MainActivity mainActivity, Throwable throwable) {
        return MainDialogAdManager.H(mainDialogAdManager, mainActivity, throwable);
    }

    public final void E(MainActivity mainActivity) {
        Object object = "activity";
        Intrinsics.h(mainActivity, (String)object);
        boolean bl = this.f;
        if (bl) {
            a$a.f(lg.a.a, "premium_discount", "\u9996\u9875\u5f39\u7a97 --> \u5df2\u6709\u5f39\u7a97\u6b63\u5728\u5c55\u793a", false, 4, null);
            return;
        }
        object = b.a;
        Object object2 = this.g;
        bl = object.a((String)object2);
        if (!bl) {
            a$a.f(lg.a.a, "premium_discount", "\u9996\u9875\u5f39\u7a97 --> \u4e0d\u6ee1\u8db3\u5c55\u793a\u6761\u4ef6", false, 4, null);
            return;
        }
        bl = false;
        object = new Object[]{};
        object = TheRouter.d(IPremiumApi.class, object);
        object2 = object;
        object2 = (IPremiumApi)object;
        if (object2 != null) {
            String string2 = this.g;
            y y8 = new y(this);
            z z8 = new z(this);
            a0 a02 = new a0(this, mainActivity);
            object2.d(mainActivity, string2, null, y8, z8, a02);
        }
    }

    public void i(TAdErrorCode object) {
        super.i((TAdErrorCode)object);
        object = b.a;
        String string2 = this.g;
        ((b)object).e(string2, false);
        this.I();
    }

    public void j(BiddingIntermediateMaterialBean object) {
        super.j((BiddingIntermediateMaterialBean)object);
        b b9 = b.a;
        String string2 = this.g;
        boolean bl = b9.a(string2);
        if (!bl) {
            return;
        }
        BiddingInterstitialManager biddingInterstitialManager = this.e;
        if (biddingInterstitialManager != null) {
            MainActivity mainActivity = this.d;
            int n8 = 4;
            AbsAdBidding.R0(biddingInterstitialManager, mainActivity, (BiddingIntermediateMaterialBean)object, false, n8, null);
        }
        this.f = true;
        object = this.g;
        b.g(b9, (String)object, null, 2, null);
    }

    public void m(BiddingIntermediateMaterialBean object) {
        super.m((BiddingIntermediateMaterialBean)object);
        object = b.a;
        String string2 = this.g;
        ((b)object).e(string2, true);
        this.I();
    }

    public void p(BiddingIntermediateMaterialBean object) {
        super.p((BiddingIntermediateMaterialBean)object);
        object = b.a;
        String string2 = this.g;
        ((b)object).e(string2, false);
        this.I();
    }
}

