/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subtitle.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import fu.k;
import kotlin.jvm.internal.Intrinsics;

public final class SubtitleSyncAdjustView
extends ConstraintLayout {
    private k a;

    public SubtitleSyncAdjustView(Context context) {
        Intrinsics.h(context, "context");
        this(context, null);
    }

    public SubtitleSyncAdjustView(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0);
    }

    public SubtitleSyncAdjustView(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        object = k.c(LayoutInflater.from((Context)object), this, true);
        Intrinsics.g(object, "inflate(...)");
        this.a = object;
    }

    public final void setTitle(String object) {
        Object object2 = "title";
        Intrinsics.h(object, (String)object2);
        int n8 = TextUtils.isEmpty((CharSequence)object);
        if (n8 != 0) {
            object = this.a.f;
            n8 = 8;
            ((View)object).setVisibility(n8);
        } else {
            this.a.f.setVisibility(0);
            object2 = this.a.f;
            ((TextView)object2).setText((CharSequence)object);
        }
    }
}

