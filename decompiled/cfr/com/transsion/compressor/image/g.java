/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.compressor.image;

import android.content.Context;
import com.transsion.compressor.image.d;
import com.transsion.compressor.image.h;

public final class g
implements Runnable {
    public final /* synthetic */ h a;
    public final /* synthetic */ d b;
    public final /* synthetic */ Context c;

    public /* synthetic */ g(h h9, d d9, Context context) {
        this.a = h9;
        this.b = d9;
        this.c = context;
    }

    public final void run() {
        h h9 = this.a;
        d d9 = this.b;
        Context context = this.c;
        h.a(h9, d9, context);
    }
}

