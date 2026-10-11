/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.adapter;

import android.graphics.Bitmap;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class ShortTVHeaderViewAdapter$loadBuiltInCover$1$a
implements c {
    final /* synthetic */ AppCompatImageView a;

    ShortTVHeaderViewAdapter$loadBuiltInCover$1$a(AppCompatImageView appCompatImageView) {
        this.a = appCompatImageView;
    }

    public final Object a(Bitmap bitmap2, Continuation continuation) {
        this.a.setImageBitmap(bitmap2);
        return Unit.a;
    }
}

