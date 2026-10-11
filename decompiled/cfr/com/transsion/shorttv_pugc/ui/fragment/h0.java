/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.fragment;

import androidx.recyclerview.widget.LinearLayoutManager;
import com.transsion.shorttv_pugc.ui.fragment.ShotTvDialogListFragment;

public final class h0
implements Runnable {
    public final /* synthetic */ LinearLayoutManager a;
    public final /* synthetic */ int b;

    public /* synthetic */ h0(LinearLayoutManager linearLayoutManager, int n8) {
        this.a = linearLayoutManager;
        this.b = n8;
    }

    public final void run() {
        LinearLayoutManager linearLayoutManager = this.a;
        int n8 = this.b;
        ShotTvDialogListFragment.g0(linearLayoutManager, n8);
    }
}

