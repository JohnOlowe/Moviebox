/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import androidx.lifecycle.c0;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView;
import kotlin.jvm.internal.Intrinsics;

public final class ShortTvImmVideoItemView$b
implements c0 {
    private String a;
    final /* synthetic */ ShortTvImmVideoItemView b;

    ShortTvImmVideoItemView$b(ShortTvImmVideoItemView shortTvImmVideoItemView) {
        this.b = shortTvImmVideoItemView;
    }

    public void a(String string2) {
        Object object = this.a;
        boolean bl = Intrinsics.c(object, string2);
        if (!bl) {
            object = this.b;
            ShortTvImmVideoItemView.access$favoriteResultToast((ShortTvImmVideoItemView)object, string2);
        }
    }

    public final void b(String string2) {
        this.a = string2;
    }
}

