package com.transsion.moviedetail.fragment;

import android.view.View;
import com.transsion.moviedetailapi.bean.Subject;

/* compiled from: source */
public final /* synthetic */ class r implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ MovieDetailFragment f56124a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Subject f56125b;

    public /* synthetic */ r(MovieDetailFragment movieDetailFragment, Subject subject) {
        this.f56124a = movieDetailFragment;
        this.f56125b = subject;
    }

    public final void onClick(View view) {
        MovieDetailFragment.J1(this.f56124a, this.f56125b, view);
    }
}
