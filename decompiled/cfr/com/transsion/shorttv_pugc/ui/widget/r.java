/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import android.view.View;
import com.transsion.shorttv_pugc.ui.widget.ShortTvOpRankingView;

public final class r
implements View.OnClickListener {
    public final /* synthetic */ ShortTvOpRankingView a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ r(ShortTvOpRankingView shortTvOpRankingView, boolean bl) {
        this.a = shortTvOpRankingView;
        this.b = bl;
    }

    public final void onClick(View view) {
        ShortTvOpRankingView shortTvOpRankingView = this.a;
        boolean bl = this.b;
        ShortTvOpRankingView.k(shortTvOpRankingView, bl, view);
    }
}

