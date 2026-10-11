/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.util;

import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import com.transsion.ad.bidding.interstitial.BiddingInterstitialManager;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.player.orplayer.g;
import com.transsion.postdetail.ad.AdInterceptTimerView;
import com.transsion.postdetail.ad.BaseVideoAdHelper;
import com.transsion.postdetail.layer.local.LocalUiType;
import com.transsion.postdetail.ui.view.AdCountDownView;
import com.transsion.postdetail.util.LocalVideoAdHelper$onCompletion$1$1;
import com.transsion.postdetail.util.LocalVideoAdHelper$updateAdStartLastShowTime$1$1;
import com.transsion.postdetail.util.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import so.b0;
import so.l;

public final class LocalVideoAdHelper
extends BaseVideoAdHelper {
    private l S;
    private DownloadBean T;

    public static /* synthetic */ Unit h2(LocalVideoAdHelper localVideoAdHelper) {
        return LocalVideoAdHelper.p2(localVideoAdHelper);
    }

    public static final /* synthetic */ DownloadBean i2(LocalVideoAdHelper localVideoAdHelper) {
        return localVideoAdHelper.T;
    }

    public static final /* synthetic */ void j2(LocalVideoAdHelper localVideoAdHelper, boolean bl) {
        localVideoAdHelper.A1(bl);
    }

    public static final /* synthetic */ void k2(LocalVideoAdHelper localVideoAdHelper, boolean bl) {
        localVideoAdHelper.B1(bl);
    }

    private static final Unit p2(LocalVideoAdHelper localVideoAdHelper) {
        LifecycleCoroutineScope lifecycleCoroutineScope = localVideoAdHelper.v0();
        if (lifecycleCoroutineScope != null) {
            LocalVideoAdHelper$onCompletion$1$1 localVideoAdHelper$onCompletion$1$1 = new LocalVideoAdHelper$onCompletion$1$1(localVideoAdHelper, null);
            int n8 = 3;
            i.d(lifecycleCoroutineScope, null, null, localVideoAdHelper$onCompletion$1$1, n8, null);
        }
        return Unit.a;
    }

    protected ViewGroup B0() {
        Object object = this.S;
        object = object != null && (object = ((l)object).l) != null ? ((b0)object).S : null;
        return object;
    }

    protected NativeWrapperAdView V() {
        Object object = this.S;
        object = object != null ? ((l)object).c : null;
        return object;
    }

    protected AdCountDownView W() {
        Object object = this.S;
        object = object != null ? ((l)object).d : null;
        return object;
    }

    protected AdInterceptTimerView d0() {
        Object object = this.S;
        object = object != null ? ((l)object).e : null;
        return object;
    }

    protected NativeWrapperAdView e0() {
        Object object = this.S;
        object = object != null ? ((l)object).f : null;
        return object;
    }

    protected ViewGroup f0() {
        Object object = this.S;
        object = object != null ? ((l)object).g : null;
        return object;
    }

    public void f2() {
        Object object = this.S;
        object = object != null && (object = ((l)object).b()) != null ? ((View)object).getContext() : null;
        boolean bl = object instanceof AppCompatActivity;
        if ((object = bl ? (AppCompatActivity)object : null) != null) {
            LifecycleCoroutineScope lifecycleCoroutineScope = v.a((u)object);
            LocalVideoAdHelper$updateAdStartLastShowTime$1$1 localVideoAdHelper$updateAdStartLastShowTime$1$1 = new LocalVideoAdHelper$updateAdStartLastShowTime$1$1(this, null);
            int n8 = 3;
            i.d(lifecycleCoroutineScope, null, null, localVideoAdHelper$updateAdStartLastShowTime$1$1, n8, null);
        }
    }

    protected ViewGroup g0() {
        Object object = this.S;
        object = object != null ? ((l)object).h : null;
        return object;
    }

    protected View j0() {
        Object object = this.S;
        object = object != null ? ((l)object).i : null;
        return object;
    }

    public final void l2() {
        BiddingNativeManager biddingNativeManager = this.t0();
        if (biddingNativeManager != null) {
            biddingNativeManager.V();
        }
        biddingNativeManager = null;
        this.o1(null);
        BiddingInterstitialManager biddingInterstitialManager = this.u0();
        if (biddingInterstitialManager != null) {
            biddingInterstitialManager.V();
        }
        this.s1(null);
        this.S = null;
        this.Q();
        this.R();
    }

    public final void m2() {
        long l8 = this.w0();
        long l9 = System.currentTimeMillis();
        long l10 = this.A0();
        l9 -= l10;
        l10 = 1000;
        this.x1(l8 += (l9 /= l10));
        l8 = System.currentTimeMillis();
        this.C1(l8);
        this.w1(true);
        this.N1();
    }

    public final void n2(l l8, String string2, Function1 function1) {
        Intrinsics.h(function1, "adShowCallback");
        this.S = l8;
        this.D0(l8, string2, function1);
    }

    public final void o2() {
        long l8 = 0L;
        this.x1(l8);
        this.C1(l8);
        this.R();
        b b9 = new b(this);
        this.X1(b9);
    }

    public final void q2() {
        this.e1(null);
        this.P();
        this.y1(0);
    }

    public final void r2(LocalUiType localUiType, g g9) {
        boolean bl;
        Intrinsics.h((Object)localUiType, "uiType");
        LocalUiType localUiType2 = LocalUiType.LAND;
        if (localUiType == localUiType2) {
            bl = true;
        } else {
            bl = false;
            localUiType = null;
        }
        this.u1(bl);
        this.a1();
        bl = this.M0();
        if (bl) {
            return;
        }
        this.O();
        if (g9 != null && !(bl = g9.isPlaying()) && !(bl = g9.isComplete()) && (bl = this.P0())) {
            this.N1();
        }
        if (bl = this.L0()) {
            this.R0();
            this.g1(false);
        }
    }

    protected ImageView s0() {
        Object object = this.S;
        object = object != null ? ((l)object).j : null;
        return object;
    }

    public final void s2() {
        long l8 = System.currentTimeMillis();
        this.C1(l8);
        this.w1(false);
        this.O();
    }

    public final void t2() {
        this.Q();
        this.R();
    }

    public final void u2() {
        boolean bl = this.L0();
        if (bl) {
            String string2 = this.b0();
            this.I(string2);
        }
    }

    public final void v2(DownloadBean object) {
        Long l8;
        this.T = object;
        long l9 = 0L;
        long l10 = object != null && (l8 = ((DownloadBean)object).getLastAdStartTimeStamp()) != null ? l8 : l9;
        if (object != null && (object = ((DownloadBean)object).getLastAdEndTimeStamp()) != null) {
            l9 = (Long)object;
        }
        this.C0(l10, l9);
        this.E0("localVideo");
    }

    protected ImageView y0() {
        Object object = this.S;
        object = object != null ? ((l)object).n : null;
        return object;
    }
}

