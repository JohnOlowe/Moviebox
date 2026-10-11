package com.transsion.shorttv.ui.widget;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv.ui.adapter.ShortTvOpRankingAdapter;
import p6.d;

/* compiled from: source */
public final /* synthetic */ class u implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTvOpRankingView f65822a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ShortTvOpRankingAdapter f65823b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f65824c;

    public /* synthetic */ u(ShortTvOpRankingView shortTvOpRankingView, ShortTvOpRankingAdapter shortTvOpRankingAdapter, boolean z10) {
        this.f65822a = shortTvOpRankingView;
        this.f65823b = shortTvOpRankingAdapter;
        this.f65824c = z10;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        ShortTvOpRankingView.p(this.f65822a, this.f65823b, this.f65824c, baseQuickAdapter, view, i11);
    }
}
