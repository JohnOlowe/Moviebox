/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.utils;

import androidx.fragment.app.FragmentActivity;
import com.transsion.shorttv.utils.e;

public final class c
implements Runnable {
    public final /* synthetic */ FragmentActivity a;
    public final /* synthetic */ e b;

    public /* synthetic */ c(FragmentActivity fragmentActivity, e e9) {
        this.a = fragmentActivity;
        this.b = e9;
    }

    public final void run() {
        FragmentActivity fragmentActivity = this.a;
        e e9 = this.b;
        e.b(fragmentActivity, e9);
    }
}

