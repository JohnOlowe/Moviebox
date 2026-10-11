/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv_pugc.ui.adapter.ShortTvOpRankingAdapter;
import com.transsion.shorttv_pugc.ui.widget.ShortTvOpRankingView;
import p6.d;

public final class t
implements d {
    public final /* synthetic */ ShortTvOpRankingView a;
    public final /* synthetic */ ShortTvOpRankingAdapter b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ t(ShortTvOpRankingView shortTvOpRankingView, ShortTvOpRankingAdapter shortTvOpRankingAdapter, boolean bl) {
        this.a = shortTvOpRankingView;
        this.b = shortTvOpRankingAdapter;
        this.c = bl;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        ShortTvOpRankingView shortTvOpRankingView = this.a;
        ShortTvOpRankingAdapter shortTvOpRankingAdapter = this.b;
        boolean bl = this.c;
        ShortTvOpRankingView.l(shortTvOpRankingView, shortTvOpRankingAdapter, bl, baseQuickAdapter, view, n8);
    }
}

