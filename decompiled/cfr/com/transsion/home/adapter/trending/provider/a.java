/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.home.adapter.trending.provider.b;
import com.transsion.moviedetailapi.bean.Subject;
import p6.d;

public final class a
implements d {
    public final /* synthetic */ b a;
    public final /* synthetic */ com.transsion.home.adapter.trending.adapter.a b;
    public final /* synthetic */ Subject c;

    public /* synthetic */ a(b b9, com.transsion.home.adapter.trending.adapter.a a9, Subject subject) {
        this.a = b9;
        this.b = a9;
        this.c = subject;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        b b9 = this.a;
        com.transsion.home.adapter.trending.adapter.a a9 = this.b;
        Subject subject = this.c;
        com.transsion.home.adapter.trending.provider.b.y(b9, a9, subject, baseQuickAdapter, view, n8);
    }
}

