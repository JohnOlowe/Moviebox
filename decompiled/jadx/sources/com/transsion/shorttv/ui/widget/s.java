package com.transsion.shorttv.ui.widget;

import android.view.View;

/* compiled from: source */
public final /* synthetic */ class s implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTvOpRankingView f65816a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ boolean f65817b;

    public /* synthetic */ s(ShortTvOpRankingView shortTvOpRankingView, boolean z10) {
        this.f65816a = shortTvOpRankingView;
        this.f65817b = z10;
    }

    public final void onClick(View view) {
        ShortTvOpRankingView.n(this.f65816a, this.f65817b, view);
    }
}
