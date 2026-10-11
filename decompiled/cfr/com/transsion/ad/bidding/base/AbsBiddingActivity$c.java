/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import android.graphics.drawable.Drawable;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.transsion.ad.bidding.base.AbsBiddingActivity;
import com.transsion.ad.bidding.base.p;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;

public final class AbsBiddingActivity$c
implements RequestListener {
    final /* synthetic */ AbsBiddingActivity a;
    final /* synthetic */ AppCompatImageView b;

    AbsBiddingActivity$c(AbsBiddingActivity absBiddingActivity, AppCompatImageView appCompatImageView) {
        this.a = absBiddingActivity;
        this.b = appCompatImageView;
    }

    public static /* synthetic */ void a(AbsBiddingActivity absBiddingActivity, AppCompatImageView appCompatImageView, int n8, int n9) {
        AbsBiddingActivity$c.c(absBiddingActivity, appCompatImageView, n8, n9);
    }

    private static final void c(AbsBiddingActivity absBiddingActivity, AppCompatImageView appCompatImageView, int n8, int n9) {
        Integer n10 = n8;
        Integer n11 = n9;
        absBiddingActivity.B0(appCompatImageView, n10, n11);
    }

    public boolean b(Drawable drawable2, Object object, Target object2, DataSource object3, boolean bl) {
        Intrinsics.h(drawable2, "resource");
        object2 = "model";
        Intrinsics.h(object, (String)object2);
        object = "dataSource";
        Intrinsics.h(object3, (String)object);
        int n8 = drawable2 instanceof GifDrawable;
        if (n8 != 0) {
            object = drawable2;
            object = (GifDrawable)drawable2;
            ((GifDrawable)object).start();
        }
        object = this.a.y0();
        boolean bl2 = true;
        ((AtomicBoolean)object).set(bl2);
        n8 = drawable2.getIntrinsicWidth();
        int n9 = drawable2.getIntrinsicHeight();
        if (n8 > 0 && n9 > 0) {
            object2 = this.b;
            object3 = this.a;
            p p8 = new p((AbsBiddingActivity)object3, (AppCompatImageView)object2, n8, n9);
            ((View)object2).post(p8);
        }
        return false;
    }

    public boolean onLoadFailed(GlideException object, Object object2, Target object3, boolean bl) {
        Intrinsics.h(object3, "target");
        object2 = this.a;
        object = object != null ? ((GlideException)object).getMessage() : null;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("\u56fe\u7247\u52a0\u8f7d\u5931\u8d25 --> ");
        ((StringBuilder)object3).append((String)object);
        object = ((StringBuilder)object3).toString();
        ((AbsBiddingActivity)object2).C0((String)object);
        return false;
    }
}

