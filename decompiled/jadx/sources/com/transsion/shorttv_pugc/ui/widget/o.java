package com.transsion.shorttv_pugc.ui.widget;

import android.view.View;
import com.transsion.shorttv_pugc.bean.OperateItem;

/* compiled from: source */
public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTvOpRankingView f66610a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OperateItem f66611b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f66612c;

    public /* synthetic */ o(ShortTvOpRankingView shortTvOpRankingView, OperateItem operateItem, boolean z10) {
        this.f66610a = shortTvOpRankingView;
        this.f66611b = operateItem;
        this.f66612c = z10;
    }

    public final void onClick(View view) {
        ShortTvOpRankingView.t(this.f66610a, this.f66611b, this.f66612c, view);
    }
}
