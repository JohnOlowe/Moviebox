/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.ui;

import android.content.Context;
import android.graphics.Color;
import android.util.AttributeSet;
import android.view.SurfaceView;
import android.view.TextureView;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import bo.b;
import com.transsion.player.config.RenderType;
import com.transsion.player.ui.ORPlayerView$a;
import com.transsion.player.ui.render.SurfaceRenderView;
import com.transsion.player.ui.render.TextureRenderView;
import kotlin.jvm.internal.Intrinsics;

public final class ORPlayerView
extends FrameLayout {
    private TextureRenderView a;
    private SurfaceRenderView b;

    public ORPlayerView(Context context) {
        Intrinsics.h(context, "context");
        this(context, (RenderType)null);
    }

    public ORPlayerView(Context context, AttributeSet object, int n8, RenderType renderType) {
        int n9;
        Object object2;
        int n10;
        String string2 = "context";
        Intrinsics.h(context, string2);
        super(context, (AttributeSet)object, n8);
        int n11 = Color.parseColor("#FF000000");
        this.setBackgroundColor(n11);
        n8 = -1;
        object = new FrameLayout.LayoutParams(n8, n8);
        ((FrameLayout.LayoutParams)object).gravity = n10 = 17;
        if (renderType != null) {
            object2 = ORPlayerView$a.a;
            n9 = renderType.ordinal();
            n8 = object2[n9];
        }
        n9 = 1;
        if (n8 != n9) {
            n9 = 2;
            if (n8 != n9) {
                object2 = bo.b.a;
                n8 = ((b)object2).b() ? 1 : 0;
                if (n8 != 0) {
                    this.b = object2 = new SurfaceRenderView(context);
                    this.addView((View)object2, (ViewGroup.LayoutParams)object);
                } else {
                    this.a = object2 = new TextureRenderView(context);
                    this.addView((View)object2, (ViewGroup.LayoutParams)object);
                }
            } else {
                object2 = new TextureRenderView;
                this.a = object2 = new TextureRenderView(context);
                this.addView((View)object2, (ViewGroup.LayoutParams)object);
            }
        } else {
            object2 = new SurfaceRenderView;
            super(context);
            this.b = object2;
            this.addView((View)object2, (ViewGroup.LayoutParams)object);
        }
    }

    public ORPlayerView(Context context, AttributeSet attributeSet, RenderType renderType) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, renderType);
    }

    public ORPlayerView(Context context, RenderType renderType) {
        Intrinsics.h(context, "context");
        this(context, null, renderType);
    }

    public final SurfaceView getSurface() {
        return this.b;
    }

    public final TextureView getTextureView() {
        return this.a;
    }

    public final void updateSurface(ViewGroup.LayoutParams layoutParams) {
        Intrinsics.h(layoutParams, "lp");
        Object object = bo.b.a;
        boolean bl = ((b)object).b();
        if (bl) {
            object = this.b;
            if (object != null) {
                ((View)object).setLayoutParams(layoutParams);
            }
        } else {
            object = this.a;
            if (object != null) {
                ((View)object).setLayoutParams(layoutParams);
            }
        }
    }
}

