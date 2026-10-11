package com.transsion.home.adapter.operateUGC.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.bean.OperateItem;

/* compiled from: source */
public final /* synthetic */ class g implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OperateItem f53477a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FeedsGridUGCProvider f53478b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f53479c;

    public /* synthetic */ g(OperateItem operateItem, FeedsGridUGCProvider feedsGridUGCProvider, BaseViewHolder baseViewHolder) {
        this.f53477a = operateItem;
        this.f53478b = feedsGridUGCProvider;
        this.f53479c = baseViewHolder;
    }

    public final void onClick(View view) {
        FeedsGridUGCProvider.G(this.f53477a, this.f53478b, this.f53479c, view);
    }
}
