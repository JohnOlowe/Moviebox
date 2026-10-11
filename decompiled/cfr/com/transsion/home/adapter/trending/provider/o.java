/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.adapter.trending.adapter.OpMovieRankAdapter;
import com.transsion.home.adapter.trending.provider.p;
import com.transsion.home.bean.OperateItem;
import p6.d;

public final class o
implements d {
    public final /* synthetic */ OperateItem a;
    public final /* synthetic */ OpMovieRankAdapter b;
    public final /* synthetic */ p c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ o(OperateItem operateItem, OpMovieRankAdapter opMovieRankAdapter, p p8, boolean bl) {
        this.a = operateItem;
        this.b = opMovieRankAdapter;
        this.c = p8;
        this.d = bl;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        OperateItem operateItem = this.a;
        OpMovieRankAdapter opMovieRankAdapter = this.b;
        p p8 = this.c;
        boolean bl = this.d;
        p.z(operateItem, opMovieRankAdapter, p8, bl, baseQuickAdapter, view, n8);
    }
}

