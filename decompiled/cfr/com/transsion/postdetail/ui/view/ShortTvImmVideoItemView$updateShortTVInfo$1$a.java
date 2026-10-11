/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.graphics.Bitmap;
import com.transsion.postdetail.ui.view.ShortTvImmVideoItemView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class ShortTvImmVideoItemView$updateShortTVInfo$1$a
implements c {
    final /* synthetic */ ShortTvImmVideoItemView a;

    ShortTvImmVideoItemView$updateShortTVInfo$1$a(ShortTvImmVideoItemView shortTvImmVideoItemView) {
        this.a = shortTvImmVideoItemView;
    }

    public final Object a(Bitmap bitmap2, Continuation continuation) {
        ShortTvImmVideoItemView.access$getViewBinding$p((ShortTvImmVideoItemView)this.a).j.setImageBitmap(bitmap2);
        return Unit.a;
    }
}

