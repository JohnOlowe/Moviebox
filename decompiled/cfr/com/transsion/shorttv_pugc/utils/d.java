/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.utils;

import androidx.fragment.app.FragmentActivity;
import com.transsion.shorttv_pugc.utils.e;

public final class d
implements Runnable {
    public final /* synthetic */ FragmentActivity a;
    public final /* synthetic */ e b;

    public /* synthetic */ d(FragmentActivity fragmentActivity, e e9) {
        this.a = fragmentActivity;
        this.b = e9;
    }

    public final void run() {
        FragmentActivity fragmentActivity = this.a;
        e e9 = this.b;
        e.a(fragmentActivity, e9);
    }
}

