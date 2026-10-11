/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import android.view.View;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.ui.widget.ShortTvOpRankingView;

public final class w
implements View.OnClickListener {
    public final /* synthetic */ ShortTvOpRankingView a;
    public final /* synthetic */ OperateItem b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ w(ShortTvOpRankingView shortTvOpRankingView, OperateItem operateItem, boolean bl) {
        this.a = shortTvOpRankingView;
        this.b = operateItem;
        this.c = bl;
    }

    public final void onClick(View view) {
        ShortTvOpRankingView shortTvOpRankingView = this.a;
        OperateItem operateItem = this.b;
        boolean bl = this.c;
        ShortTvOpRankingView.m(shortTvOpRankingView, operateItem, bl, view);
    }
}

