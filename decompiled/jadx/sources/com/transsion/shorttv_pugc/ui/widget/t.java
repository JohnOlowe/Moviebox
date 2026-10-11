package com.transsion.shorttv_pugc.ui.widget;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv_pugc.ui.adapter.ShortTvOpRankingAdapter;
import p6.d;

/* compiled from: source */
public final /* synthetic */ class t implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTvOpRankingView f66620a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ ShortTvOpRankingAdapter f66621b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f66622c;

    public /* synthetic */ t(ShortTvOpRankingView shortTvOpRankingView, ShortTvOpRankingAdapter shortTvOpRankingAdapter, boolean z10) {
        this.f66620a = shortTvOpRankingView;
        this.f66621b = shortTvOpRankingAdapter;
        this.f66622c = z10;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        ShortTvOpRankingView.p(this.f66620a, this.f66621b, this.f66622c, baseQuickAdapter, view, i11);
    }
}
