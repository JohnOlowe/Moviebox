/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.view.View;
import com.transsion.moviedetail.fragment.MovieDetailFragment;
import com.transsion.moviedetailapi.bean.Subject;

public final class r
implements View.OnClickListener {
    public final /* synthetic */ MovieDetailFragment a;
    public final /* synthetic */ Subject b;

    public /* synthetic */ r(MovieDetailFragment movieDetailFragment, Subject subject) {
        this.a = movieDetailFragment;
        this.b = subject;
    }

    public final void onClick(View view) {
        MovieDetailFragment movieDetailFragment = this.a;
        Subject subject = this.b;
        MovieDetailFragment.k0(movieDetailFragment, subject, view);
    }
}

