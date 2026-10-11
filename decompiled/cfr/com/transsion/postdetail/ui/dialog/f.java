/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.dialog;

import android.view.View;
import com.transsion.postdetail.ui.dialog.h;

public final class f
implements Runnable {
    public final /* synthetic */ View a;
    public final /* synthetic */ View b;

    public /* synthetic */ f(View view, View view2) {
        this.a = view;
        this.b = view2;
    }

    public final void run() {
        View view = this.a;
        View view2 = this.b;
        h.h(view, view2);
    }
}

