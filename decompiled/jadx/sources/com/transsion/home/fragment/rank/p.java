package com.transsion.home.fragment.rank;

import android.view.View;
import com.transsion.home.fragment.rank.RankListFragment;
import com.transsion.moviedetailapi.bean.Subject;

/* compiled from: source */
public final /* synthetic */ class p implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RankListFragment.b f54362a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Subject f54363b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f54364c;

    public /* synthetic */ p(RankListFragment.b bVar, Subject subject, int i11) {
        this.f54362a = bVar;
        this.f54363b = subject;
        this.f54364c = i11;
    }

    public final void onClick(View view) {
        RankListFragment.b.G1(this.f54362a, this.f54363b, this.f54364c, view);
    }
}
