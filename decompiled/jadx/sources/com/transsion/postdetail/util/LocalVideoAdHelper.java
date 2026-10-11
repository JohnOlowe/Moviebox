package com.transsion.postdetail.util;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.lifecycle.LifecycleCoroutineScope;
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
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import so.b0;
import so.l;

/* compiled from: source */
public final class LocalVideoAdHelper extends BaseVideoAdHelper {
    private l S;
    /* access modifiers changed from: private */
    public DownloadBean T;

    /* access modifiers changed from: private */
    public static final Unit p2(LocalVideoAdHelper localVideoAdHelper) {
        LifecycleCoroutineScope v02 = localVideoAdHelper.v0();
        if (v02 != null) {
            t1 unused = k.d(v02, (CoroutineContext) null, (CoroutineStart) null, new LocalVideoAdHelper$onCompletion$1$1(localVideoAdHelper, (Continuation<? super LocalVideoAdHelper$onCompletion$1$1>) null), 3, (Object) null);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: protected */
    public ViewGroup B0() {
        b0 b0Var;
        l lVar = this.S;
        if (lVar == null || (b0Var = lVar.f63424l) == null) {
            return null;
        }
        return b0Var.S;
    }

    /* access modifiers changed from: protected */
    public NativeWrapperAdView V() {
        l lVar = this.S;
        if (lVar != null) {
            return lVar.f63415c;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public AdCountDownView W() {
        l lVar = this.S;
        if (lVar != null) {
            return lVar.f63416d;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public AdInterceptTimerView d0() {
        l lVar = this.S;
        if (lVar != null) {
            return lVar.f63417e;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public NativeWrapperAdView e0() {
        l lVar = this.S;
        if (lVar != null) {
            return lVar.f63418f;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public ViewGroup f0() {
        l lVar = this.S;
        if (lVar != null) {
            return lVar.f63419g;
        }
        return null;
    }

    public void f2() {
        Context context;
        AppCompatActivity appCompatActivity;
        ConstraintLayout b11;
        l lVar = this.S;
        if (lVar == null || (b11 = lVar.getRoot()) == null) {
            context = null;
        } else {
            context = b11.getContext();
        }
        if (context instanceof AppCompatActivity) {
            appCompatActivity = (AppCompatActivity) context;
        } else {
            appCompatActivity = null;
        }
        if (appCompatActivity != null) {
            t1 unused = k.d(v.a(appCompatActivity), (CoroutineContext) null, (CoroutineStart) null, new LocalVideoAdHelper$updateAdStartLastShowTime$1$1(this, (Continuation<? super LocalVideoAdHelper$updateAdStartLastShowTime$1$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: protected */
    public ViewGroup g0() {
        l lVar = this.S;
        if (lVar != null) {
            return lVar.f63420h;
        }
        return null;
    }

    /* access modifiers changed from: protected */
    public View j0() {
        l lVar = this.S;
        if (lVar != null) {
            return lVar.f63421i;
        }
        return null;
    }

    public final void l2() {
        BiddingNativeManager t02 = t0();
        if (t02 != null) {
            t02.V();
        }
        o1((BiddingNativeManager) null);
        BiddingInterstitialManager u02 = u0();
        if (u02 != null) {
            u02.V();
        }
        s1((BiddingInterstitialManager) null);
        this.S = null;
        Q();
        R();
    }

    public final void m2() {
        x1(w0() + ((System.currentTimeMillis() - A0()) / ((long) 1000)));
        C1(System.currentTimeMillis());
        w1(true);
        N1();
    }

    public final void n2(l lVar, String str, Function1 function1) {
        Intrinsics.h(function1, "adShowCallback");
        this.S = lVar;
        D0(lVar, str, function1);
    }

    public final void o2() {
        x1(0);
        C1(0);
        R();
        X1(new b(this));
    }

    public final void q2() {
        e1((Function0) null);
        P();
        y1(0);
    }

    public final void r2(LocalUiType localUiType, g gVar) {
        boolean z10;
        Intrinsics.h(localUiType, "uiType");
        if (localUiType == LocalUiType.LAND) {
            z10 = true;
        } else {
            z10 = false;
        }
        u1(z10);
        a1();
        if (!M0()) {
            O();
            if (gVar != null && !gVar.isPlaying() && !gVar.isComplete() && P0()) {
                N1();
            }
            if (L0()) {
                R0();
                g1(false);
            }
        }
    }

    /* access modifiers changed from: protected */
    public ImageView s0() {
        l lVar = this.S;
        if (lVar != null) {
            return lVar.f63422j;
        }
        return null;
    }

    public final void s2() {
        C1(System.currentTimeMillis());
        w1(false);
        O();
    }

    public final void t2() {
        Q();
        R();
    }

    public final void u2() {
        if (L0()) {
            I(b0());
        }
    }

    public final void v2(DownloadBean downloadBean) {
        long j11;
        Long lastAdEndTimeStamp;
        Long lastAdStartTimeStamp;
        this.T = downloadBean;
        long j12 = 0;
        if (downloadBean == null || (lastAdStartTimeStamp = downloadBean.getLastAdStartTimeStamp()) == null) {
            j11 = 0;
        } else {
            j11 = lastAdStartTimeStamp.longValue();
        }
        if (!(downloadBean == null || (lastAdEndTimeStamp = downloadBean.getLastAdEndTimeStamp()) == null)) {
            j12 = lastAdEndTimeStamp.longValue();
        }
        C0(j11, j12);
        E0("localVideo");
    }

    /* access modifiers changed from: protected */
    public ImageView y0() {
        l lVar = this.S;
        if (lVar != null) {
            return lVar.f63426n;
        }
        return null;
    }
}
