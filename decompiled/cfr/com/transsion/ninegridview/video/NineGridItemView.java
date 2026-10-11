/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ninegridview.video;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.google.android.material.imageview.ShapeableImageView;
import com.transsion.ninegridview.R$layout;
import kotlin.jvm.internal.Intrinsics;
import on.d;

public final class NineGridItemView
extends FrameLayout {
    private d a;

    public NineGridItemView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public NineGridItemView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public NineGridItemView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        object = LayoutInflater.from((Context)object);
        int n9 = R$layout.nine_grid_item_view;
        ((LayoutInflater)object).inflate(n9, (ViewGroup)this, true);
        this.a = object = d.a(this);
        n9 = -1;
        object = new FrameLayout.LayoutParams(n9, n9);
        this.setLayoutParams((ViewGroup.LayoutParams)object);
    }

    public final FrameLayout getContainer() {
        Object object = this.a;
        object = object != null ? ((d)object).c : null;
        return object;
    }

    public final ShapeableImageView getImageView() {
        Object object = this.a;
        object = object != null ? ((d)object).d : null;
        return object;
    }
}

