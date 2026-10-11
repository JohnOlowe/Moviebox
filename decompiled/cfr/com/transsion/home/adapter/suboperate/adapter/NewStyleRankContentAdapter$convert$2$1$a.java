/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.graphics.Bitmap;
import com.google.android.material.imageview.ShapeableImageView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class NewStyleRankContentAdapter$convert$2$1$a
implements c {
    final /* synthetic */ ShapeableImageView a;

    NewStyleRankContentAdapter$convert$2$1$a(ShapeableImageView shapeableImageView) {
        this.a = shapeableImageView;
    }

    public final Object a(Bitmap bitmap2, Continuation continuation) {
        this.a.setImageBitmap(bitmap2);
        return Unit.a;
    }
}

