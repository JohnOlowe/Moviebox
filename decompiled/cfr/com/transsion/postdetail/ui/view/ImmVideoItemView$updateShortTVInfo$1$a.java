/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.graphics.Bitmap;
import com.transsion.postdetail.ui.view.ImmVideoItemView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class ImmVideoItemView$updateShortTVInfo$1$a
implements c {
    final /* synthetic */ ImmVideoItemView a;

    ImmVideoItemView$updateShortTVInfo$1$a(ImmVideoItemView immVideoItemView) {
        this.a = immVideoItemView;
    }

    public final Object a(Bitmap bitmap2, Continuation continuation) {
        ImmVideoItemView.access$getViewBinding$p((ImmVideoItemView)this.a).p.setImageBitmap(bitmap2);
        return Unit.a;
    }
}

