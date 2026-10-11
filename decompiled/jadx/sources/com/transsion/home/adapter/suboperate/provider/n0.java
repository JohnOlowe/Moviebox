package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.bean.OperateItem;
import p6.d;

/* compiled from: source */
public final /* synthetic */ class n0 implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OperateItem f53748a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SubRankingProvider f53749b;

    public /* synthetic */ n0(OperateItem operateItem, SubRankingProvider subRankingProvider) {
        this.f53748a = operateItem;
        this.f53749b = subRankingProvider;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        SubRankingProvider.H(this.f53748a, this.f53749b, baseQuickAdapter, view, i11);
    }
}
