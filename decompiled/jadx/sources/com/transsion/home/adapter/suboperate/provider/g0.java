package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.home.bean.OperateItem;

/* compiled from: source */
public final /* synthetic */ class g0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubMyCourseProvider f53700a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ BaseViewHolder f53701b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ OperateItem f53702c;

    public /* synthetic */ g0(SubMyCourseProvider subMyCourseProvider, BaseViewHolder baseViewHolder, OperateItem operateItem) {
        this.f53700a = subMyCourseProvider;
        this.f53701b = baseViewHolder;
        this.f53702c = operateItem;
    }

    public final void onClick(View view) {
        SubMyCourseProvider.M(this.f53700a, this.f53701b, this.f53702c, view);
    }
}
