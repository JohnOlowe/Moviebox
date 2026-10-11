/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.view.View;
import com.tn.lib.view.MemberGuideBannerView;
import com.transsion.moviedetail.fragment.MovieDetailFragment;

public final class v
implements View.OnClickListener {
    public final /* synthetic */ MovieDetailFragment a;
    public final /* synthetic */ MemberGuideBannerView b;

    public /* synthetic */ v(MovieDetailFragment movieDetailFragment, MemberGuideBannerView memberGuideBannerView) {
        this.a = movieDetailFragment;
        this.b = memberGuideBannerView;
    }

    public final void onClick(View view) {
        MovieDetailFragment movieDetailFragment = this.a;
        MemberGuideBannerView memberGuideBannerView = this.b;
        MovieDetailFragment.C0(movieDetailFragment, memberGuideBannerView, view);
    }
}

