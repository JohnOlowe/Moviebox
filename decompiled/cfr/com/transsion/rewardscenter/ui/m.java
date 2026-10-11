/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.rewardscenter.ui;

import android.view.View;
import com.transsion.rewardscenter.ui.FitStatusBarFragment;

public final class m
implements View.OnScrollChangeListener {
    public final /* synthetic */ FitStatusBarFragment a;

    public /* synthetic */ m(FitStatusBarFragment fitStatusBarFragment) {
        this.a = fitStatusBarFragment;
    }

    public final void onScrollChange(View view, int n8, int n9, int n10, int n11) {
        FitStatusBarFragment.j0(this.a, view, n8, n9, n10, n11);
    }
}

