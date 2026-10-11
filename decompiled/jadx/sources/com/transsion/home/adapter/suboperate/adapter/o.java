package com.transsion.home.adapter.suboperate.adapter;

import android.view.View;
import com.transsion.home.bean.RankingListItem;
import com.transsion.moviedetailapi.bean.Subject;

/* compiled from: source */
public final /* synthetic */ class o implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Subject f53618a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ q f53619b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ RankingListItem f53620c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f53621d;

    public /* synthetic */ o(Subject subject, q qVar, RankingListItem rankingListItem, int i11) {
        this.f53618a = subject;
        this.f53619b = qVar;
        this.f53620c = rankingListItem;
        this.f53621d = i11;
    }

    public final void onClick(View view) {
        q.F1(this.f53618a, this.f53619b, this.f53620c, this.f53621d, view);
    }
}
