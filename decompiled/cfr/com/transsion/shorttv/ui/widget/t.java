/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import android.view.View;
import com.transsion.shorttv.ui.widget.ShortTvOpRankingView;

public final class t
implements View.OnClickListener {
    public final /* synthetic */ ShortTvOpRankingView a;
    public final /* synthetic */ boolean b;

    public /* synthetic */ t(ShortTvOpRankingView shortTvOpRankingView, boolean bl) {
        this.a = shortTvOpRankingView;
        this.b = bl;
    }

    public final void onClick(View view) {
        ShortTvOpRankingView shortTvOpRankingView = this.a;
        boolean bl = this.b;
        ShortTvOpRankingView.h(shortTvOpRankingView, bl, view);
    }
}

