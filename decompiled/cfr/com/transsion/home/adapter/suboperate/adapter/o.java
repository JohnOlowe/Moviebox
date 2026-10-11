/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.suboperate.adapter;

import android.view.View;
import com.transsion.home.adapter.suboperate.adapter.q;
import com.transsion.home.bean.RankingListItem;
import com.transsion.moviedetailapi.bean.Subject;

public final class o
implements View.OnClickListener {
    public final /* synthetic */ Subject a;
    public final /* synthetic */ q b;
    public final /* synthetic */ RankingListItem c;
    public final /* synthetic */ int d;

    public /* synthetic */ o(Subject subject, q q8, RankingListItem rankingListItem, int n8) {
        this.a = subject;
        this.b = q8;
        this.c = rankingListItem;
        this.d = n8;
    }

    public final void onClick(View view) {
        Subject subject = this.a;
        q q8 = this.b;
        RankingListItem rankingListItem = this.c;
        int n8 = this.d;
        q.B1(subject, q8, rankingListItem, n8, view);
    }
}

