package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.transsion.home.bean.OperateItem;

/* compiled from: source */
public final /* synthetic */ class h0 implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubMyCourseProvider f53705a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OperateItem f53706b;

    public /* synthetic */ h0(SubMyCourseProvider subMyCourseProvider, OperateItem operateItem) {
        this.f53705a = subMyCourseProvider;
        this.f53706b = operateItem;
    }

    public final void onClick(View view) {
        SubMyCourseProvider.N(this.f53705a, this.f53706b, view);
    }
}
