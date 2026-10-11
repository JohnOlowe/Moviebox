/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.filter;

import android.view.View;
import com.transsion.home.fragment.filter.UGCFilterFragment;

public final class s
implements View.OnClickListener {
    public final /* synthetic */ UGCFilterFragment a;
    public final /* synthetic */ View b;

    public /* synthetic */ s(UGCFilterFragment uGCFilterFragment, View view) {
        this.a = uGCFilterFragment;
        this.b = view;
    }

    public final void onClick(View view) {
        UGCFilterFragment uGCFilterFragment = this.a;
        View view2 = this.b;
        UGCFilterFragment.B0(uGCFilterFragment, view2, view);
    }
}

