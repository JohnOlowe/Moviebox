/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.view;

import android.content.Context;
import android.graphics.Typeface;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import android.widget.TextView;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ti.j;

public final class JsonViewer
extends ScrollView {
    private final HorizontalScrollView a;
    private final TextView b;

    public JsonViewer(Context context) {
        Intrinsics.h(context, "context");
        this(context, null, 0, 6, null);
    }

    public JsonViewer(Context context, AttributeSet attributeSet) {
        Intrinsics.h(context, "context");
        this(context, attributeSet, 0, 4, null);
    }

    public JsonViewer(Context object, AttributeSet attributeSet, int n8) {
        Intrinsics.h(object, "context");
        super((Context)object, attributeSet, n8);
        boolean bl = true;
        this.setFillViewport(bl);
        HorizontalScrollView horizontalScrollView = new HorizontalScrollView((Context)object);
        horizontalScrollView.setFillViewport(bl);
        horizontalScrollView.setHorizontalScrollBarEnabled(bl);
        this.a = horizontalScrollView;
        TextView textView = new TextView((Context)object);
        int n9 = 16;
        textView.setPadding(n9, n9, n9, n9);
        textView.setTextSize(14.0f);
        textView.setHorizontallyScrolling(bl);
        object = Typeface.MONOSPACE;
        textView.setTypeface((Typeface)object);
        textView.setVerticalScrollBarEnabled(bl);
        this.b = textView;
        horizontalScrollView.addView(textView);
        ((ViewGroup)this).addView(horizontalScrollView);
    }

    public /* synthetic */ JsonViewer(Context context, AttributeSet attributeSet, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            attributeSet = null;
        }
        if ((n9 &= 4) != 0) {
            n8 = 0;
        }
        this(context, attributeSet, n8);
    }

    public static /* synthetic */ void setJson$default(JsonViewer jsonViewer, String string2, int n8, int n9, Object object) {
        if ((n9 &= 2) != 0) {
            n8 = 4;
        }
        jsonViewer.setJson(string2, n8);
    }

    public final String getJson() {
        return ((Object)this.b.getText()).toString();
    }

    public final void setJson(String string2, int n8) {
        Intrinsics.h(string2, "jsonString");
        string2 = j.a.c(string2, n8);
        this.b.setText(string2);
    }
}

