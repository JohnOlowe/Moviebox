/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.adapter.trending.provider.l0;
import com.transsion.home.bean.OperateItem;
import java.util.List;
import p6.d;
import rl.j;

public final class j0
implements d {
    public final /* synthetic */ RecyclerView a;
    public final /* synthetic */ List b;
    public final /* synthetic */ l0 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ OperateItem e;
    public final /* synthetic */ j f;
    public final /* synthetic */ RecyclerView g;
    public final /* synthetic */ String h;

    public /* synthetic */ j0(RecyclerView recyclerView, List list2, l0 l02, String string2, OperateItem operateItem, j j8, RecyclerView recyclerView2, String string3) {
        this.a = recyclerView;
        this.b = list2;
        this.c = l02;
        this.d = string2;
        this.e = operateItem;
        this.f = j8;
        this.g = recyclerView2;
        this.h = string3;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        RecyclerView recyclerView = this.a;
        List list2 = this.b;
        l0 l02 = this.c;
        String string2 = this.d;
        OperateItem operateItem = this.e;
        j j8 = this.f;
        RecyclerView recyclerView2 = this.g;
        String string3 = this.h;
        l0.y(recyclerView, list2, l02, string2, operateItem, j8, recyclerView2, string3, baseQuickAdapter, view, n8);
    }
}

