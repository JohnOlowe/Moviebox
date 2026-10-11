/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter.provider;

import android.view.View;
import com.transsion.shorttv.ui.adapter.provider.m;

public final class k
implements Runnable {
    public final /* synthetic */ m a;
    public final /* synthetic */ View b;

    public /* synthetic */ k(m m8, View view) {
        this.a = m8;
        this.b = view;
    }

    public final void run() {
        m m8 = this.a;
        View view = this.b;
        m.A(m8, view);
    }
}

