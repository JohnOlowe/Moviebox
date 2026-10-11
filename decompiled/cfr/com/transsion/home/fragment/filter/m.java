/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import android.view.View;
import com.transsion.home.fragment.filter.FilterFragment;

public final class m
implements View.OnClickListener {
    public final /* synthetic */ FilterFragment a;
    public final /* synthetic */ View b;

    public /* synthetic */ m(FilterFragment filterFragment, View view) {
        this.a = filterFragment;
        this.b = view;
    }

    public final void onClick(View view) {
        FilterFragment filterFragment = this.a;
        View view2 = this.b;
        FilterFragment.s0(filterFragment, view2, view);
    }
}

