package com.transsion.home.fragment.rank;

import android.view.View;
import com.transsion.home.fragment.rank.RankListFragment;
import com.transsion.moviedetailapi.bean.Subject;

/* compiled from: source */
public final /* synthetic */ class n implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RankListFragment.a f54356a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Subject f54357b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f54358c;

    public /* synthetic */ n(RankListFragment.a aVar, Subject subject, int i11) {
        this.f54356a = aVar;
        this.f54357b = subject;
        this.f54358c = i11;
    }

    public final void onClick(View view) {
        RankListFragment.a.D1(this.f54356a, this.f54357b, this.f54358c, view);
    }
}
