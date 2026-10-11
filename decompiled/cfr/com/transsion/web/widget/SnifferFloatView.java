/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.transsion.web.R$id;
import com.transsion.web.R$layout;
import com.transsion.web.R$string;
import kotlin.jvm.internal.Intrinsics;

public final class SnifferFloatView
extends FrameLayout {
    private TextView a;

    public SnifferFloatView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        Intrinsics.h(attributeSet, "attrs");
        super(context, attributeSet);
        this.a();
    }

    private final void a() {
        Object object = LayoutInflater.from(this.getContext());
        int n8 = R$layout.view_sniffer_layout;
        ((LayoutInflater)object).inflate(n8, (ViewGroup)this);
        int n9 = R$id.tv_download;
        this.a = object = (TextView)this.findViewById(n9);
        this.setVisibility(8);
    }

    protected void onFinishInflate() {
        super.onFinishInflate();
    }

    public final void show(int n8) {
        TextView textView;
        if (n8 > 0) {
            this.setVisibility(0);
        }
        if ((textView = this.a) != null) {
            Context context = this.getContext();
            int n9 = R$string.str_num_videos;
            Object object = n8;
            int n10 = 1;
            Object[] objectArray = new Object[n10];
            objectArray[0] = object;
            object = context.getString(n9, objectArray);
            textView.setText((CharSequence)object);
        }
    }
}

