package com.transsion.home.view;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.bean.OperateItem;
import java.util.List;
import p6.d;

/* compiled from: source */
public final /* synthetic */ class e implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ List f54807a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OpRankingView f54808b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ OperateItem f54809c;

    public /* synthetic */ e(List list, OpRankingView opRankingView, OperateItem operateItem) {
        this.f54807a = list;
        this.f54808b = opRankingView;
        this.f54809c = operateItem;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        OpRankingView.f(this.f54807a, this.f54808b, this.f54809c, baseQuickAdapter, view, i11);
    }
}
