/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;
import kotlin.jvm.internal.Intrinsics;

public class TRImageView
extends AppCompatImageView {
    public TRImageView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public TRImageView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public TRImageView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        super(context, attributeSet, n8);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected void onDraw(Canvas canvas) {
        block8: {
            Object object = "canvas";
            Intrinsics.h(canvas, (String)object);
            try {
                object = this.getDrawable();
            }
            catch (Exception exception) {
                return;
            }
            boolean bl = object instanceof BitmapDrawable;
            if (bl) {
                object = (BitmapDrawable)object;
                object = ((BitmapDrawable)object).getBitmap();
                if (object == null) break block8;
                boolean bl2 = ((Bitmap)object).isRecycled();
                if (!bl2) break block8;
                return;
            }
        }
        super.onDraw(canvas);
    }
}

