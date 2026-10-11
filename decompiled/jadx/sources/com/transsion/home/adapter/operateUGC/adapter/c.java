package com.transsion.home.adapter.operateUGC.adapter;

import android.view.View;
import com.transsion.home.bean.RankingListItem;
import com.transsion.ugcvideodetail.api.bean.UGCContent;

/* compiled from: source */
public final /* synthetic */ class c implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ UGCContent f53414a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ d f53415b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RankingListItem f53416c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f53417d;

    public /* synthetic */ c(UGCContent uGCContent, d dVar, RankingListItem rankingListItem, int i11) {
        this.f53414a = uGCContent;
        this.f53415b = dVar;
        this.f53416c = rankingListItem;
        this.f53417d = i11;
    }

    public final void onClick(View view) {
        d.D1(this.f53414a, this.f53415b, this.f53416c, this.f53417d, view);
    }
}
