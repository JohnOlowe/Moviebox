/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.base.fragment;

import com.transsion.shorttv.base.fragment.PageStatusFragment;

public final class d
implements Runnable {
    public final /* synthetic */ PageStatusFragment a;

    public /* synthetic */ d(PageStatusFragment pageStatusFragment) {
        this.a = pageStatusFragment;
    }

    public final void run() {
        PageStatusFragment.W(this.a);
    }
}

