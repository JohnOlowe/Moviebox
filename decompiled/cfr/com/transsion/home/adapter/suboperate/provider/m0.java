/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.provider;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.adapter.suboperate.provider.SubRankListProvider;
import p6.d;

public final class m0
implements d {
    public final /* synthetic */ SubRankListProvider a;
    public final /* synthetic */ RecyclerView b;
    public final /* synthetic */ RecyclerView c;

    public /* synthetic */ m0(SubRankListProvider subRankListProvider, RecyclerView recyclerView, RecyclerView recyclerView2) {
        this.a = subRankListProvider;
        this.b = recyclerView;
        this.c = recyclerView2;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        SubRankListProvider subRankListProvider = this.a;
        RecyclerView recyclerView = this.b;
        RecyclerView recyclerView2 = this.c;
        SubRankListProvider.y(subRankListProvider, recyclerView, recyclerView2, baseQuickAdapter, view, n8);
    }
}

