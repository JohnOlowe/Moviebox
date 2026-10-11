/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.view.View;
import com.tn.lib.view.DefaultView;
import com.transsion.postdetail.ui.fragment.ShortTvVideoFragment;

public final class r5
implements View.OnClickListener {
    public final /* synthetic */ ShortTvVideoFragment a;
    public final /* synthetic */ DefaultView b;

    public /* synthetic */ r5(ShortTvVideoFragment shortTvVideoFragment, DefaultView defaultView) {
        this.a = shortTvVideoFragment;
        this.b = defaultView;
    }

    public final void onClick(View view) {
        ShortTvVideoFragment shortTvVideoFragment = this.a;
        DefaultView defaultView = this.b;
        ShortTvVideoFragment.n0(shortTvVideoFragment, defaultView, view);
    }
}

