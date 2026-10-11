package com.transsion.shorttv.ui.widget;

import android.view.View;

/* compiled from: source */
public final /* synthetic */ class t implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTvOpRankingView f65819a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f65820b;

    public /* synthetic */ t(ShortTvOpRankingView shortTvOpRankingView, boolean z10) {
        this.f65819a = shortTvOpRankingView;
        this.f65820b = z10;
    }

    public final void onClick(View view) {
        ShortTvOpRankingView.o(this.f65819a, this.f65820b, view);
    }
}
