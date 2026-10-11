/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.util;

import android.view.View;
import com.transsion.baseui.util.f;

public final class e
implements Runnable {
    public final /* synthetic */ f a;
    public final /* synthetic */ View b;

    public /* synthetic */ e(f f9, View view) {
        this.a = f9;
        this.b = view;
    }

    public final void run() {
        f f9 = this.a;
        View view = this.b;
        f.a(f9, view);
    }
}

