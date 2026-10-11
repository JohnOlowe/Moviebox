/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.orplayer;

import android.content.Context;
import bo.d;
import com.transsion.player.orplayer.g;
import com.transsion.player.orplayer.w;
import kotlin.jvm.internal.Intrinsics;

public final class g$a {
    private Context a;
    private d b;

    public g$a(Context context) {
        Intrinsics.h(context, "context");
        this.a = context;
    }

    public final g a() {
        Context context = this.a;
        d d9 = this.b;
        w w8 = new w(context, d9);
        return w8;
    }

    public final g$a b(d d9) {
        Intrinsics.h(d9, "config");
        this.b = d9;
        return this;
    }
}

