/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.transsion.ad.bidding.base.AbsBiddingBuyOutView;
import kotlin.jvm.internal.Intrinsics;

public final class AbsBiddingBuyOutView$b
implements RequestListener {
    final /* synthetic */ AbsBiddingBuyOutView a;

    AbsBiddingBuyOutView$b(AbsBiddingBuyOutView absBiddingBuyOutView) {
        this.a = absBiddingBuyOutView;
    }

    public boolean a(Drawable drawable2, Object object, Target target, DataSource dataSource, boolean bl) {
        Intrinsics.h(drawable2, "resource");
        String string2 = "model";
        Intrinsics.h(object, string2);
        Intrinsics.h(target, "target");
        object = "dataSource";
        Intrinsics.h((Object)dataSource, (String)object);
        boolean bl2 = drawable2 instanceof GifDrawable;
        if (bl2) {
            drawable2 = (GifDrawable)drawable2;
            ((GifDrawable)drawable2).start();
        }
        AbsBiddingBuyOutView.access$isAdMaterialShow$p(this.a).set(true);
        return false;
    }

    public boolean onLoadFailed(GlideException object, Object object2, Target object3, boolean bl) {
        Intrinsics.h(object3, "target");
        object2 = this.a;
        object = object != null ? ((GlideException)object).getMessage() : null;
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("\u56fe\u7247\u52a0\u8f7d\u5931\u8d25 -->");
        ((StringBuilder)object3).append((String)object);
        object = ((StringBuilder)object3).toString();
        ((AbsBiddingBuyOutView)object2).f((String)object);
        return false;
    }
}

