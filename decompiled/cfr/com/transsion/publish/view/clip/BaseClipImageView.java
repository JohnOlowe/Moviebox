/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.view.clip;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import androidx.appcompat.widget.AppCompatImageView;

public class BaseClipImageView
extends AppCompatImageView {
    public BaseClipImageView(Context context) {
        super(context);
    }

    public BaseClipImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public BaseClipImageView(Context context, AttributeSet attributeSet, int n8) {
        super(context, attributeSet, n8);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    protected void onDraw(Canvas canvas) {
        block8: {
            Object object;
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

