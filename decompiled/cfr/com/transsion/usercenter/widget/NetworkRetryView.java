/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class NetworkRetryView
extends FrameLayout {
    private ImageView a;
    private TextView b;
    private TextView c;
    private LinearLayout d;

    public NetworkRetryView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 0, 14, null);
    }

    public NetworkRetryView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 0, 12, null);
    }

    public NetworkRetryView(Context context, AttributeSet attributeSet, int n8) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, n8, 0, 8, null);
    }

    public NetworkRetryView(Context object, AttributeSet object2, int n8, int n9) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8, n9);
        object = LayoutInflater.from((Context)object);
        int n10 = R$layout.view_network_fail_layout;
        object = ((LayoutInflater)object).inflate(n10, (ViewGroup)this);
        n10 = R$id.ivNetwork;
        this.a = object2 = (ImageView)((View)object).findViewById(n10);
        n10 = R$id.tvNetworkTips;
        this.b = object2 = (TextView)((View)object).findViewById(n10);
        n10 = R$id.tvRetry;
        this.c = object2 = (TextView)((View)object).findViewById(n10);
        n10 = R$id.retry_ll;
        this.d = object = (LinearLayout)((View)object).findViewById(n10);
    }

    public /* synthetic */ NetworkRetryView(Context context, AttributeSet attributeSet, int n8, int n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 2;
        if (n11 != 0) {
            attributeSet = null;
        }
        if ((n11 = n10 & 4) != 0) {
            n8 = 0;
        }
        if ((n10 &= 8) != 0) {
            n9 = 0;
        }
        this(context, attributeSet, n8, n9);
    }

    public final void setRetryListener(View.OnClickListener onClickListener) {
        View view = this.c;
        if (view != null) {
            view.setOnClickListener(onClickListener);
        }
        if ((view = this.d) != null) {
            view.setOnClickListener(onClickListener);
        }
    }

    public final void textMode() {
        View view = this.a;
        int n8 = 8;
        if (view != null) {
            ((ImageView)view).setVisibility(n8);
        }
        if ((view = this.c) != null) {
            view.setVisibility(n8);
        }
        if ((view = this.d) != null) {
            n8 = 0;
            view.setVisibility(0);
        }
    }
}

