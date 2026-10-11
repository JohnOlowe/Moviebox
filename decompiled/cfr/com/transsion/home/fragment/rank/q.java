/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.rank;

import android.view.View;
import com.transsion.home.fragment.rank.RankListFragment$b;
import com.transsion.moviedetailapi.bean.Subject;

public final class q
implements View.OnClickListener {
    public final /* synthetic */ RankListFragment$b a;
    public final /* synthetic */ Subject b;
    public final /* synthetic */ int c;

    public /* synthetic */ q(RankListFragment$b rankListFragment$b, Subject subject, int n8) {
        this.a = rankListFragment$b;
        this.b = subject;
        this.c = n8;
    }

    public final void onClick(View view) {
        RankListFragment$b rankListFragment$b = this.a;
        Subject subject = this.b;
        int n8 = this.c;
        RankListFragment$b.D1(rankListFragment$b, subject, n8, view);
    }
}

