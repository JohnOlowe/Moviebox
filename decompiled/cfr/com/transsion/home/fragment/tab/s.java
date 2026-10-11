/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import android.view.View;
import com.transsion.home.fragment.tab.MovieFragment;

public final class s
implements View.OnClickListener {
    public final /* synthetic */ MovieFragment a;
    public final /* synthetic */ View b;

    public /* synthetic */ s(MovieFragment movieFragment, View view) {
        this.a = movieFragment;
        this.b = view;
    }

    public final void onClick(View view) {
        MovieFragment movieFragment = this.a;
        View view2 = this.b;
        MovieFragment.t0(movieFragment, view2, view);
    }
}

