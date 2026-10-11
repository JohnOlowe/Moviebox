/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.widget;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.transsion.ugcvideodetail.widget.UGCImmVideoItemView;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class UGCImmVideoItemView$f
implements RequestListener {
    final /* synthetic */ UGCImmVideoItemView a;

    UGCImmVideoItemView$f(UGCImmVideoItemView uGCImmVideoItemView) {
        this.a = uGCImmVideoItemView;
    }

    public boolean a(Drawable drawable2, Object object, Target target, DataSource dataSource, boolean bl) {
        Intrinsics.h(drawable2, "resource");
        Intrinsics.h(object, "model");
        Intrinsics.h((Object)dataSource, "dataSource");
        a$a a$a = lg.a.a;
        String string2 = UGCImmVideoItemView.access$getTAG$p(this.a);
        a$a.f(a$a, string2, "onResourceReady ", false, 4, null);
        return false;
    }

    public boolean onLoadFailed(GlideException glideException, Object object, Target target, boolean bl) {
        Intrinsics.h(target, "target");
        a$a a$a = lg.a.a;
        String string2 = UGCImmVideoItemView.access$getTAG$p(this.a);
        a$a.f(a$a, string2, "onLoadFailed ", false, 4, null);
        return false;
    }
}

