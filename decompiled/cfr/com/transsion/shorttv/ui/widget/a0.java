/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import android.graphics.drawable.BitmapDrawable;
import androidx.appcompat.widget.AppCompatImageView;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;
import kotlin.jvm.functions.Function1;

public final class a0
implements Function1 {
    public final /* synthetic */ AppCompatImageView a;

    public /* synthetic */ a0(AppCompatImageView appCompatImageView) {
        this.a = appCompatImageView;
    }

    public final Object invoke(Object object) {
        AppCompatImageView appCompatImageView = this.a;
        object = (BitmapDrawable)object;
        return ShortTvVideoItemView.x(appCompatImageView, (BitmapDrawable)object);
    }
}

