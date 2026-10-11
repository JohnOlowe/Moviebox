package com.transsion.shorttv.ui.widget;

import android.view.View;
import com.transsion.shorttv.bean.OperateItem;

/* compiled from: source */
public final /* synthetic */ class w implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTvOpRankingView f65835a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OperateItem f65836b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f65837c;

    public /* synthetic */ w(ShortTvOpRankingView shortTvOpRankingView, OperateItem operateItem, boolean z10) {
        this.f65835a = shortTvOpRankingView;
        this.f65836b = operateItem;
        this.f65837c = z10;
    }

    public final void onClick(View view) {
        ShortTvOpRankingView.u(this.f65835a, this.f65836b, this.f65837c, view);
    }
}
