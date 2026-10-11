package com.transsion.home.adapter.suboperate.adapter;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import androidx.core.view.ViewCompat;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;

/* compiled from: source */
public final class SubBannerADViewHolder$renderHiADMask$1 extends CustomTarget {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ SubBannerADViewHolder f53555a;

    SubBannerADViewHolder$renderHiADMask$1(SubBannerADViewHolder subBannerADViewHolder) {
        this.f53555a = subBannerADViewHolder;
    }

    public void onLoadFailed(Drawable drawable) {
        a.C0299a.f(a.f27369a, "BannerADDataHelper", "onLoadFailed", false, 4, (Object) null);
        this.f53555a.m(ViewCompat.MEASURED_STATE_MASK);
    }

    public void onResourceReady(Bitmap bitmap, Transition transition) {
        Intrinsics.h(bitmap, "resource");
        n0 g11 = this.f53555a.f53554g;
        if (g11 != null) {
            t1 unused = k.d(g11, y0.b(), (CoroutineStart) null, new SubBannerADViewHolder$renderHiADMask$1$onResourceReady$1(bitmap, this.f53555a, (Continuation<? super SubBannerADViewHolder$renderHiADMask$1$onResourceReady$1>) null), 2, (Object) null);
        }
    }

    public void onLoadCleared(Drawable drawable) {
    }
}
