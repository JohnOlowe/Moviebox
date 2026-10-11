/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import android.view.View;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv_pugc.ui.adapter.p;
import com.transsion.shorttv_pugc.ui.widget.ShortTvVideoItemView;
import java.util.List;
import p6.d;

public final class y
implements d {
    public final /* synthetic */ p a;
    public final /* synthetic */ List b;
    public final /* synthetic */ ShortTvVideoItemView c;

    public /* synthetic */ y(p p8, List list2, ShortTvVideoItemView shortTvVideoItemView) {
        this.a = p8;
        this.b = list2;
        this.c = shortTvVideoItemView;
    }

    public final void a(BaseQuickAdapter baseQuickAdapter, View view, int n8) {
        p p8 = this.a;
        List list2 = this.b;
        ShortTvVideoItemView shortTvVideoItemView = this.c;
        ShortTvVideoItemView.p(p8, list2, shortTvVideoItemView, baseQuickAdapter, view, n8);
    }
}

