/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.b;
import com.blankj.utilcode.util.a0;
import com.transsion.ad.R$color;
import ji.f0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import vi.a;

public final class AdCountdownView
extends FrameLayout {
    private final f0 a;

    public AdCountdownView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public AdCountdownView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public AdCountdownView(Context object, AttributeSet object2, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, (AttributeSet)object2, n8);
        object = f0.c(LayoutInflater.from((Context)object), this, true);
        Intrinsics.g(object, "inflate(...)");
        this.a = object;
        object = ((f0)object).b;
        object2 = new a();
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    public /* synthetic */ AdCountdownView(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ void a(View view) {
        AdCountdownView.b(view);
    }

    private static final void b(View view) {
    }

    public final void onCountdown() {
        AppCompatTextView appCompatTextView = this.a.c;
        int n8 = 8;
        appCompatTextView.setVisibility(n8);
        this.a.e.setVisibility(n8);
        appCompatTextView = this.a.d;
        n8 = a0.a(7.0f);
        ((View)appCompatTextView).setPaddingRelative(n8, 0, n8, 0);
        Context context = appCompatTextView.getContext();
        int n9 = R$color.ad_white;
        n8 = b.getColor(context, n9);
        appCompatTextView.setTextColor(n8);
    }

    public final void onRefresh(int n8) {
        AppCompatTextView appCompatTextView = this.a.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(n8);
        stringBuilder.append("s");
        String string2 = stringBuilder.toString();
        appCompatTextView.setText(string2);
        this.a.e.setVisibility(0);
    }

    public final void setSkipListener(View.OnClickListener onClickListener) {
        Intrinsics.h(onClickListener, "listener");
        this.a.d.setOnClickListener(onClickListener);
    }
}

