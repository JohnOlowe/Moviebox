/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.adapter.provider;

import android.view.View;
import com.transsion.shorttv_pugc.ui.adapter.provider.j;

public final class i
implements Runnable {
    public final /* synthetic */ j a;
    public final /* synthetic */ View b;

    public /* synthetic */ i(j j8, View view) {
        this.a = j8;
        this.b = view;
    }

    public final void run() {
        j j8 = this.a;
        View view = this.b;
        j.A(j8, view);
    }
}

