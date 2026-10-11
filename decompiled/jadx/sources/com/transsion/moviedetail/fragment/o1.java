package com.transsion.moviedetail.fragment;

import android.view.View;
import com.transsion.moviedetailapi.bean.Cover;

/* compiled from: source */
public final /* synthetic */ class o1 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Cover f56114a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ StillsFragment f56115b;

    public /* synthetic */ o1(Cover cover, StillsFragment stillsFragment) {
        this.f56114a = cover;
        this.f56115b = stillsFragment;
    }

    public final void onClick(View view) {
        StillsFragment.f0(this.f56114a, this.f56115b, view);
    }
}
