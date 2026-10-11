/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.commercialization.dialog;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.transsion.commercialization.dialog.TrendingFloatView;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class TrendingFloatView$b
implements RequestListener {
    final /* synthetic */ TrendingFloatView a;

    TrendingFloatView$b(TrendingFloatView trendingFloatView) {
        this.a = trendingFloatView;
    }

    public boolean a(Drawable object, Object object2, Target target, DataSource dataSource, boolean bl) {
        Intrinsics.h(object, "p0");
        Intrinsics.h(object2, "p1");
        Intrinsics.h((Object)dataSource, "p3");
        a$a a$a = lg.a.a;
        object = TrendingFloatView.access$getClassTag(this.a);
        object2 = new StringBuilder();
        ((StringBuilder)object2).append((String)object);
        ((StringBuilder)object2).append(" --> init() --> onResourceReady() --> \u56fe\u7247\u52a0\u8f7d\u6210\u529f");
        String string2 = ((StringBuilder)object2).toString();
        a$a.f(a$a, "zxb_popup", string2, false, 4, null);
        TrendingFloatView.access$reportShow(this.a);
        this.a.setVisibility(0);
        return false;
    }

    public boolean onLoadFailed(GlideException glideException, Object object, Target target, boolean bl) {
        Intrinsics.h(target, "p2");
        return true;
    }
}

