/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.view.ViewTreeObserver;
import android.widget.TextView;
import com.transsion.baseui.widget.c;

public final class a
implements ViewTreeObserver.OnPreDrawListener {
    public final /* synthetic */ c a;
    public final /* synthetic */ TextView b;

    public /* synthetic */ a(c c9, TextView textView) {
        this.a = c9;
        this.b = textView;
    }

    public final boolean onPreDraw() {
        c c9 = this.a;
        TextView textView = this.b;
        return c.a(c9, textView);
    }
}

