/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.transsion.home.adapter.suboperate.adapter.SubBannerADViewHolder;
import com.transsion.home.adapter.suboperate.adapter.SubBannerADViewHolder$renderHiADMask$1$onResourceReady$1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.i0;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

public final class SubBannerADViewHolder$renderHiADMask$1
extends CustomTarget {
    final /* synthetic */ SubBannerADViewHolder a;

    SubBannerADViewHolder$renderHiADMask$1(SubBannerADViewHolder subBannerADViewHolder) {
        this.a = subBannerADViewHolder;
    }

    public void onLoadCleared(Drawable drawable2) {
    }

    public void onLoadFailed(Drawable drawable2) {
        a$a.f(lg.a.a, "BannerADDataHelper", "onLoadFailed", false, 4, null);
        SubBannerADViewHolder.h(this.a, -16777216);
    }

    public void onResourceReady(Bitmap bitmap2, Transition object) {
        Intrinsics.h(bitmap2, "resource");
        object = this.a;
        n0 n02 = SubBannerADViewHolder.g((SubBannerADViewHolder)object);
        if (n02 != null) {
            i0 i02 = y0.b();
            object = this.a;
            SubBannerADViewHolder$renderHiADMask$1$onResourceReady$1 subBannerADViewHolder$renderHiADMask$1$onResourceReady$1 = new SubBannerADViewHolder$renderHiADMask$1$onResourceReady$1(bitmap2, (SubBannerADViewHolder)object, null);
            int n8 = 2;
            i.d(n02, i02, null, subBannerADViewHolder$renderHiADMask$1$onResourceReady$1, n8, null);
        }
    }
}

