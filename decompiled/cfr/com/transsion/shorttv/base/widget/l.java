/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.base.widget;

import com.transsion.shorttv.base.widget.SafeRecyclerView;

public final class l
implements Runnable {
    public final /* synthetic */ SafeRecyclerView a;

    public /* synthetic */ l(SafeRecyclerView safeRecyclerView) {
        this.a = safeRecyclerView;
    }

    public final void run() {
        SafeRecyclerView.a(this.a);
    }
}

