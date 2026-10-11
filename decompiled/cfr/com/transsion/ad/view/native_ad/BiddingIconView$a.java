/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view.native_ad;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.transsion.ad.view.native_ad.BiddingIconView;
import kotlin.jvm.internal.Intrinsics;

public final class BiddingIconView$a
implements RequestListener {
    final /* synthetic */ BiddingIconView a;

    BiddingIconView$a(BiddingIconView biddingIconView) {
        this.a = biddingIconView;
    }

    public boolean a(Drawable drawable2, Object object, Target object2, DataSource dataSource, boolean bl) {
        Intrinsics.h(drawable2, "resource");
        object2 = "model";
        Intrinsics.h(object, (String)object2);
        object = "dataSource";
        Intrinsics.h((Object)dataSource, (String)object);
        boolean bl2 = drawable2 instanceof GifDrawable;
        if (bl2) {
            drawable2 = (GifDrawable)drawable2;
            ((GifDrawable)drawable2).start();
        }
        this.a.setAdMaterialShow(true);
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
        BiddingIconView.access$onShowErrorCallback((BiddingIconView)object2, (String)object);
        return false;
    }
}

