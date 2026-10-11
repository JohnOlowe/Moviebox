/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me;

import com.transsion.usercenter.me.MeFragment;
import fw.k0;

public final class e
implements Runnable {
    public final /* synthetic */ MeFragment a;
    public final /* synthetic */ k0 b;
    public final /* synthetic */ int c;

    public /* synthetic */ e(MeFragment meFragment, k0 k02, int n8) {
        this.a = meFragment;
        this.b = k02;
        this.c = n8;
    }

    public final void run() {
        MeFragment meFragment = this.a;
        k0 k02 = this.b;
        int n8 = this.c;
        MeFragment.h0(meFragment, k02, n8);
    }
}

