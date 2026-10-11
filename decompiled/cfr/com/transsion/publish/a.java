/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish;

import com.transsion.publish.c;

public final class a
implements Runnable {
    public final /* synthetic */ c a;
    public final /* synthetic */ String b;

    public /* synthetic */ a(c c9, String string2) {
        this.a = c9;
        this.b = string2;
    }

    public final void run() {
        c c9 = this.a;
        String string2 = this.b;
        c.b(c9, string2);
    }
}

