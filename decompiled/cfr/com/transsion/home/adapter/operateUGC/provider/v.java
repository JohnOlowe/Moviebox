/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.adapter.operateUGC.provider.w;
import p6.d;

public final class v
implements d {
    public final /* synthetic */ w a;
    public final /* synthetic */ RecyclerView b;
    public final /* synthetic */ RecyclerView c;

    public /* synthetic */ v(w w8, RecyclerView recyclerView, RecyclerView recyclerView2) {
        this.a = w8;
        this.b = recyclerView;
        this.c = recyclerView2;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        w w8 = this.a;
        RecyclerView recyclerView = this.b;
        RecyclerView recyclerView2 = this.c;
        w.y(w8, recyclerView, recyclerView2, baseQuickAdapter, view, n8);
    }
}

