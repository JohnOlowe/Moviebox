/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import androidx.lifecycle.c0;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;
import js.f;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvVideoItemView$d
implements c0 {
    private f a;
    final /* synthetic */ ShortTvVideoItemView b;

    ShortTvVideoItemView$d(ShortTvVideoItemView shortTvVideoItemView) {
        this.b = shortTvVideoItemView;
    }

    public void a(f f9) {
        Object object = this.a;
        boolean bl = Intrinsics.c(object, f9);
        if (!bl) {
            object = this.b;
            ShortTvVideoItemView.access$favoriteResultToast((ShortTvVideoItemView)object, f9);
        }
    }

    public final void b(f f9) {
        this.a = f9;
    }
}

