/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.transsion.postdetail.R$id;
import com.transsion.postdetail.R$layout;
import kotlin.jvm.internal.Intrinsics;

public final class ImageTextComponentView
extends FrameLayout {
    private AppCompatTextView a;
    private AppCompatImageView b;

    public ImageTextComponentView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public ImageTextComponentView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public ImageTextComponentView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        int n9 = R$layout.view_image_text_component_layout;
        View.inflate((Context)object, n9, this);
        int n10 = R$id.ivIcon;
        this.b = object = (AppCompatImageView)this.findViewById(n10);
        n10 = R$id.tvTitle;
        this.a = object = (AppCompatTextView)this.findViewById(n10);
    }

    public final void showData(int n8, String string2) {
        AppCompatTextView appCompatTextView;
        AppCompatImageView appCompatImageView = this.b;
        if (appCompatImageView != null) {
            appCompatImageView.setImageResource(n8);
        }
        if ((appCompatTextView = this.a) != null) {
            appCompatTextView.setText(string2);
        }
    }
}

