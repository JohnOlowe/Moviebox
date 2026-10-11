package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.adapter.trending.adapter.OpMovieRankAdapter;
import com.transsion.home.bean.OperateItem;
import p6.d;

/* compiled from: source */
public final /* synthetic */ class o implements d {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ OperateItem f53927a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ OpMovieRankAdapter f53928b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ p f53929c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ boolean f53930d;

    public /* synthetic */ o(OperateItem operateItem, OpMovieRankAdapter opMovieRankAdapter, p pVar, boolean z10) {
        this.f53927a = operateItem;
        this.f53928b = opMovieRankAdapter;
        this.f53929c = pVar;
        this.f53930d = z10;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int i11) {
        p.E(this.f53927a, this.f53928b, this.f53929c, this.f53930d, baseQuickAdapter, view, i11);
    }
}
