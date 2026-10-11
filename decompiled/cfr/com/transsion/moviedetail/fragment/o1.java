/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.view.View;
import com.transsion.moviedetail.fragment.StillsFragment;
import com.transsion.moviedetailapi.bean.Cover;

public final class o1
implements View.OnClickListener {
    public final /* synthetic */ Cover a;
    public final /* synthetic */ StillsFragment b;

    public /* synthetic */ o1(Cover cover, StillsFragment stillsFragment) {
        this.a = cover;
        this.b = stillsFragment;
    }

    public final void onClick(View view) {
        Cover cover = this.a;
        StillsFragment stillsFragment = this.b;
        StillsFragment.b0(cover, stillsFragment, view);
    }
}

