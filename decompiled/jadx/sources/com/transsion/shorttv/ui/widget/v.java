package com.transsion.shorttv.ui.widget;

import android.view.View;
import com.transsion.shorttv.bean.OperateItem;

/* compiled from: source */
public final /* synthetic */ class v implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ShortTvOpRankingView f65831a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OperateItem f65832b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ boolean f65833c;

    public /* synthetic */ v(ShortTvOpRankingView shortTvOpRankingView, OperateItem operateItem, boolean z10) {
        this.f65831a = shortTvOpRankingView;
        this.f65832b = operateItem;
        this.f65833c = z10;
    }

    public final void onClick(View view) {
        ShortTvOpRankingView.t(this.f65831a, this.f65832b, this.f65833c, view);
    }
}
