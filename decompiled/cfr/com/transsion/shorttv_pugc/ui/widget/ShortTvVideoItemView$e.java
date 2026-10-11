/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import com.transsion.shorttv_pugc.ui.widget.ShortTvVideoItemView;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import lg.a$a;

public final class ShortTvVideoItemView$e
implements RequestListener {
    final /* synthetic */ ShortTvVideoItemView a;

    ShortTvVideoItemView$e(ShortTvVideoItemView shortTvVideoItemView) {
        this.a = shortTvVideoItemView;
    }

    public boolean a(Drawable object, Object object2, Target target, DataSource dataSource, boolean bl) {
        Intrinsics.h(object, "resource");
        Intrinsics.h(object2, "model");
        Intrinsics.h((Object)dataSource, "dataSource");
        a$a a$a = lg.a.a;
        String string2 = ShortTvVideoItemView.access$getTAG$p(this.a);
        object = this.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("onResourceReady  ");
        ((StringBuilder)object2).append(object);
        String string3 = ((StringBuilder)object2).toString();
        a$a.f(a$a, string2, string3, false, 4, null);
        return false;
    }

    public boolean onLoadFailed(GlideException object, Object object2, Target target, boolean bl) {
        Intrinsics.h(target, "target");
        a$a a$a = lg.a.a;
        String string2 = ShortTvVideoItemView.access$getTAG$p(this.a);
        object = this.a;
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("onLoadFailed  ");
        ((StringBuilder)object2).append(object);
        String string3 = ((StringBuilder)object2).toString();
        a$a.f(a$a, string2, string3, false, 4, null);
        return false;
    }
}

