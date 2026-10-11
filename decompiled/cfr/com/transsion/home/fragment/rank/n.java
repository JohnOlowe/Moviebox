/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.rank;

import android.view.View;
import com.transsion.home.fragment.rank.RankListFragment$a;
import com.transsion.moviedetailapi.bean.Subject;

public final class n
implements View.OnClickListener {
    public final /* synthetic */ RankListFragment$a a;
    public final /* synthetic */ Subject b;
    public final /* synthetic */ int c;

    public /* synthetic */ n(RankListFragment$a rankListFragment$a, Subject subject, int n8) {
        this.a = rankListFragment$a;
        this.b = subject;
        this.c = n8;
    }

    public final void onClick(View view) {
        RankListFragment$a rankListFragment$a = this.a;
        Subject subject = this.b;
        int n8 = this.c;
        RankListFragment$a.B1(rankListFragment$a, subject, n8, view);
    }
}

