package com.transsion.shorttv_pugc.ui.widget;

import android.view.View;
import com.transsion.shorttv_pugc.bean.OperateItem;

/* compiled from: source */
public final /* synthetic */ class p implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTvOpRankingView f66613a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OperateItem f66614b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f66615c;

    public /* synthetic */ p(ShortTvOpRankingView shortTvOpRankingView, OperateItem operateItem, boolean z10) {
        this.f66613a = shortTvOpRankingView;
        this.f66614b = operateItem;
        this.f66615c = z10;
    }

    public final void onClick(View view) {
        ShortTvOpRankingView.u(this.f66613a, this.f66614b, this.f66615c, view);
    }
}
