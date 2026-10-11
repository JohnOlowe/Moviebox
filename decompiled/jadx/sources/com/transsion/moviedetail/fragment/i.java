package com.transsion.moviedetail.fragment;

import androidx.fragment.app.FragmentActivity;
import com.transsion.videofloat.bean.FloatActionType;
import px.a;

/* compiled from: source */
public final /* synthetic */ class i implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ FragmentActivity f56088a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ a f56089b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ FloatActionType f56090c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ MovieDetailFragment f56091d;

    public /* synthetic */ i(FragmentActivity fragmentActivity, a aVar, FloatActionType floatActionType, MovieDetailFragment movieDetailFragment) {
        this.f56088a = fragmentActivity;
        this.f56089b = aVar;
        this.f56090c = floatActionType;
        this.f56091d = movieDetailFragment;
    }

    public final void run() {
        MovieDetailFragment.N1(this.f56088a, this.f56089b, this.f56090c, this.f56091d);
    }
}
