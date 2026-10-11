/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me;

import com.transsion.usercenter.me.MeFragment;

public final class d
implements Runnable {
    public final /* synthetic */ MeFragment a;
    public final /* synthetic */ int b;

    public /* synthetic */ d(MeFragment meFragment, int n8) {
        this.a = meFragment;
        this.b = n8;
    }

    public final void run() {
        MeFragment meFragment = this.a;
        int n8 = this.b;
        MeFragment.m0(meFragment, n8);
    }
}

