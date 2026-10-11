/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.ui.render;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.SurfaceTexture;
import android.util.AttributeSet;
import android.view.Surface;
import android.view.SurfaceView;
import android.view.View;
import com.transsion.player.config.RenderType;
import com.transsion.player.ui.render.RenderScaleMode;
import kotlin.jvm.internal.Intrinsics;
import no.a;

public final class SurfaceRenderView
extends SurfaceView {
    private final a a;
    private SurfaceTexture b;
    private Surface c;

    public SurfaceRenderView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, null);
    }

    public SurfaceRenderView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, null);
    }

    public SurfaceRenderView(Context object, AttributeSet attributeSet, int n8, RenderType renderType) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        this.a = object = new a();
    }

    public SurfaceRenderView(Context context, AttributeSet attributeSet, RenderType renderType) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, renderType);
    }

    public SurfaceRenderView(Context context, RenderType renderType) {
        Intrinsics.h(context, "context");
        this(context, null, renderType);
    }

    public Bitmap doScreenShot() {
        return null;
    }

    public View getView() {
        return this;
    }

    protected void onMeasure(int n8, int n9) {
        int[] nArray = this.a.a(n8, n9);
        n9 = nArray[0];
        n8 = nArray[1];
        this.setMeasuredDimension(n9, n8);
    }

    public void release() {
        Object object = this.c;
        if (object != null) {
            ((Surface)object).release();
        }
        if ((object = this.b) != null) {
            ((SurfaceTexture)object).release();
        }
    }

    public void setScaleType(RenderScaleMode renderScaleMode) {
        Intrinsics.h((Object)renderScaleMode, "scaleType");
        this.a.b(renderScaleMode);
        this.requestLayout();
    }

    public void setVideoRotation(int n8) {
        this.a.c(n8);
        float f9 = n8;
        this.setRotation(f9);
    }

    public void setVideoSize(int n8, int n9) {
        if (n8 > 0 && n9 > 0) {
            a a9 = this.a;
            a9.d(n8, n9);
            this.requestLayout();
        }
    }
}

