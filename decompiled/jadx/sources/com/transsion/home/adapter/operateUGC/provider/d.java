package com.transsion.home.adapter.operateUGC.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.bean.OperateItem;

/* compiled from: source */
public final /* synthetic */ class d implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OperateItem f53467a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ FeedsBigUGCProvider f53468b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f53469c;

    public /* synthetic */ d(OperateItem operateItem, FeedsBigUGCProvider feedsBigUGCProvider, BaseViewHolder baseViewHolder) {
        this.f53467a = operateItem;
        this.f53468b = feedsBigUGCProvider;
        this.f53469c = baseViewHolder;
    }

    public final void onClick(View view) {
        FeedsBigUGCProvider.G(this.f53467a, this.f53468b, this.f53469c, view);
    }
}
