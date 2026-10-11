package com.transsion.moviedetail.fragment;

import android.view.View;
import com.transsion.moviedetailapi.bean.Subject;

/* compiled from: source */
public final /* synthetic */ class s implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MovieDetailFragment f56129a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Subject f56130b;

    public /* synthetic */ s(MovieDetailFragment movieDetailFragment, Subject subject) {
        this.f56129a = movieDetailFragment;
        this.f56130b = subject;
    }

    public final void onClick(View view) {
        MovieDetailFragment.K1(this.f56129a, this.f56130b, view);
    }
}
