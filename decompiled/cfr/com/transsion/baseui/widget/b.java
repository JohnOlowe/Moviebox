/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.widget.TextView;
import com.transsion.baseui.widget.c;
import com.transsion.baseui.widget.c$a;

public final class b
implements Runnable {
    public final /* synthetic */ c a;
    public final /* synthetic */ TextView b;

    public /* synthetic */ b(c c9, TextView textView) {
        this.a = c9;
        this.b = textView;
    }

    public final void run() {
        c c9 = this.a;
        TextView textView = this.b;
        c$a.a(c9, textView);
    }
}

