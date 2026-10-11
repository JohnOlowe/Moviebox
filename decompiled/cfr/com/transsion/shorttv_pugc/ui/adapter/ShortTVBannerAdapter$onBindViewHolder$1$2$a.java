/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter;

import android.graphics.Bitmap;
import com.transsion.shorttv_pugc.ui.adapter.b;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.c;

final class ShortTVBannerAdapter$onBindViewHolder$1$2$a
implements c {
    final /* synthetic */ b a;

    ShortTVBannerAdapter$onBindViewHolder$1$2$a(b b9) {
        this.a = b9;
    }

    public final Object a(Bitmap bitmap2, Continuation continuation) {
        this.a.f().b.setImageBitmap(bitmap2);
        return Unit.a;
    }
}

