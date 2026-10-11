/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.adapter;

import android.view.View;
import com.transsion.home.adapter.operateUGC.adapter.d;
import com.transsion.home.bean.RankingListItem;
import com.transsion.ugcvideodetail.api.bean.UGCContent;

public final class c
implements View.OnClickListener {
    public final /* synthetic */ UGCContent a;
    public final /* synthetic */ d b;
    public final /* synthetic */ RankingListItem c;
    public final /* synthetic */ int d;

    public /* synthetic */ c(UGCContent uGCContent, d d9, RankingListItem rankingListItem, int n8) {
        this.a = uGCContent;
        this.b = d9;
        this.c = rankingListItem;
        this.d = n8;
    }

    public final void onClick(View view) {
        UGCContent uGCContent = this.a;
        d d9 = this.b;
        RankingListItem rankingListItem = this.c;
        int n8 = this.d;
        com.transsion.home.adapter.operateUGC.adapter.d.B1(uGCContent, d9, rankingListItem, n8, view);
    }
}

