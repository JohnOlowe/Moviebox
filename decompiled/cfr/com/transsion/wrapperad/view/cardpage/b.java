/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.wrapperad.view.cardpage;

import androidx.appcompat.widget.AppCompatTextView;
import com.transsion.wrapperad.view.cardpage.NativeCardPageAdHelper;
import com.transsion.wrapperad.view.cardpage.f;

public final class b
implements Runnable {
    public final /* synthetic */ AppCompatTextView a;
    public final /* synthetic */ NativeCardPageAdHelper b;
    public final /* synthetic */ f c;

    public /* synthetic */ b(AppCompatTextView appCompatTextView, NativeCardPageAdHelper nativeCardPageAdHelper, f f9) {
        this.a = appCompatTextView;
        this.b = nativeCardPageAdHelper;
        this.c = f9;
    }

    public final void run() {
        AppCompatTextView appCompatTextView = this.a;
        NativeCardPageAdHelper nativeCardPageAdHelper = this.b;
        f f9 = this.c;
        NativeCardPageAdHelper.c(appCompatTextView, nativeCardPageAdHelper, f9);
    }
}

