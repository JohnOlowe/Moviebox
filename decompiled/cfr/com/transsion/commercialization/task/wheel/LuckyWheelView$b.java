/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.task.wheel;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.transsion.bean.lottery.LotteryUserActivityInfoPriceItemsBean;
import com.transsion.commercialization.task.wheel.LuckyWheelView;
import kotlin.jvm.internal.Intrinsics;

public final class LuckyWheelView$b
extends CustomTarget {
    final /* synthetic */ LuckyWheelView a;
    final /* synthetic */ LotteryUserActivityInfoPriceItemsBean b;

    LuckyWheelView$b(LuckyWheelView luckyWheelView, LotteryUserActivityInfoPriceItemsBean lotteryUserActivityInfoPriceItemsBean) {
        this.a = luckyWheelView;
        this.b = lotteryUserActivityInfoPriceItemsBean;
    }

    public void onLoadCleared(Drawable drawable2) {
    }

    public void onResourceReady(Bitmap bitmap2, Transition object) {
        Intrinsics.h(bitmap2, "resource");
        object = LuckyWheelView.access$getBitmapCache$p(this.a);
        String string2 = this.b.getImgUrl();
        if (string2 == null) {
            string2 = "";
        }
        object.put(string2, bitmap2);
        this.a.invalidate();
    }
}

