package com.transsion.wrapperad.view;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.hisavana.common.bean.TAdErrorCode;
import com.transsion.ad.bidding.base.BiddingIntermediateMaterialBean;
import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.ad.view.native_ad.NativeWrapperAdView;
import di.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class NativeSlideshowView$loadTopAd$1 extends a {

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ NativeSlideshowView f70388d;

    NativeSlideshowView$loadTopAd$1(NativeSlideshowView nativeSlideshowView) {
        this.f70388d = nativeSlideshowView;
    }

    /* access modifiers changed from: private */
    public static final void y(NativeSlideshowView nativeSlideshowView) {
        NativeWrapperAdView access$getVTop$p = nativeSlideshowView.f70386j;
        if (access$getVTop$p != null) {
            access$getVTop$p.setVisibility(0);
        }
        NativeWrapperAdView access$getVBottom$p = nativeSlideshowView.f70385i;
        if (access$getVBottom$p != null) {
            access$getVBottom$p.setVisibility(8);
        }
        BiddingNativeManager access$getBottomNative$p = nativeSlideshowView.f70381e;
        if (access$getBottomNative$p != null) {
            access$getBottomNative$p.V();
        }
        nativeSlideshowView.f70381e = null;
    }

    public void i(TAdErrorCode tAdErrorCode) {
        super.i(tAdErrorCode);
        this.f70388d.i(true);
    }

    public void j(BiddingIntermediateMaterialBean biddingIntermediateMaterialBean) {
        AppCompatActivity appCompatActivity;
        LifecycleCoroutineScope a11;
        super.j(biddingIntermediateMaterialBean);
        Context context = this.f70388d.getContext();
        if (context != null) {
            NativeSlideshowView nativeSlideshowView = this.f70388d;
            Context context2 = nativeSlideshowView.getContext();
            if (context2 instanceof AppCompatActivity) {
                appCompatActivity = (AppCompatActivity) context2;
            } else {
                appCompatActivity = null;
            }
            if (!(appCompatActivity == null || (a11 = v.a(appCompatActivity)) == null)) {
                t1 unused = k.d(a11, (CoroutineContext) null, (CoroutineStart) null, new NativeSlideshowView$loadTopAd$1$onBiddingLoad$1$1(context, nativeSlideshowView, biddingIntermediateMaterialBean, (Continuation<? super NativeSlideshowView$loadTopAd$1$onBiddingLoad$1$1>) null), 3, (Object) null);
            }
        }
        this.f70388d.f70382f.postDelayed(new n(this.f70388d), 300);
        NativeSlideshowView.j(this.f70388d, false, 1, (Object) null);
    }
}
