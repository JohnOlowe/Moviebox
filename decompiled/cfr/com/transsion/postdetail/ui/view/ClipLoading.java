/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.ClipDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.core.content.b;
import com.transsion.postdetail.R$drawable;
import kotlin.jvm.internal.Intrinsics;

public final class ClipLoading
extends AppCompatImageView {
    private int d;
    private final int e;
    private ClipDrawable f;
    private final long g;
    private boolean h;
    private int i;

    public ClipLoading(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public ClipLoading(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public ClipLoading(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
        this.e = 10000;
        this.g = 13;
        this.a();
    }

    private final void a() {
        Object object = this.getContext();
        int n8 = R$drawable.post_detail_imm_video_clip_progress;
        object = b.getDrawable((Context)object, n8);
        Intrinsics.f(object, "null cannot be cast to non-null type android.graphics.drawable.ClipDrawable");
        this.f = object = (ClipDrawable)object;
        this.setImageDrawable((Drawable)object);
    }

    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.stop();
    }

    protected void onDraw(Canvas object) {
        String string2 = "canvas";
        Intrinsics.h(object, string2);
        super.onDraw((Canvas)object);
        int n8 = this.h;
        if (n8 != 0) {
            return;
        }
        n8 = this.d;
        int n9 = this.e;
        if (n8 >= n9) {
            this.i = 20;
            n8 = 0;
            object = null;
            this.d = 0;
        }
        if ((n8 = this.i) > 0) {
            this.i = n8 += -1;
        } else {
            this.d = n8 = this.d + 300;
        }
        object = this.f;
        if (object != null) {
            n9 = this.d;
            ((Drawable)object).setLevel(n9);
        }
        long l8 = this.g;
        this.postInvalidateDelayed(l8);
    }

    public final void start() {
        this.d = 0;
        this.h = false;
        this.postInvalidate();
    }

    public final void stop() {
        this.d = 0;
        this.h = true;
    }
}

