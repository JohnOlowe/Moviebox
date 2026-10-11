package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.bean.OperateItem;

/* compiled from: source */
public final /* synthetic */ class a0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f53838a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OperateItem f53839b;

    public /* synthetic */ a0(BaseViewHolder baseViewHolder, OperateItem operateItem) {
        this.f53838a = baseViewHolder;
        this.f53839b = operateItem;
    }

    public final void onClick(View view) {
        b0.C(this.f53838a, this.f53839b, view);
    }
}
