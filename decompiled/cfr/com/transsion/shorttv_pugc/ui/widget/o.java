/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import android.view.View;
import com.transsion.shorttv_pugc.bean.OperateItem;
import com.transsion.shorttv_pugc.ui.widget.ShortTvOpRankingView;

public final class o
implements View.OnClickListener {
    public final /* synthetic */ ShortTvOpRankingView a;
    public final /* synthetic */ OperateItem b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ o(ShortTvOpRankingView shortTvOpRankingView, OperateItem operateItem, boolean bl) {
        this.a = shortTvOpRankingView;
        this.b = operateItem;
        this.c = bl;
    }

    public final void onClick(View view) {
        ShortTvOpRankingView shortTvOpRankingView = this.a;
        OperateItem operateItem = this.b;
        boolean bl = this.c;
        ShortTvOpRankingView.i(shortTvOpRankingView, operateItem, bl, view);
    }
}

