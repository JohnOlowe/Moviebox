package com.transsion.home.fragment.rank;

import android.view.View;
import com.transsion.home.fragment.rank.RankListFragment;
import com.transsion.moviedetailapi.bean.Subject;

/* compiled from: source */
public final /* synthetic */ class q implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ RankListFragment.b f54365a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Subject f54366b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ int f54367c;

    public /* synthetic */ q(RankListFragment.b bVar, Subject subject, int i11) {
        this.f54365a = bVar;
        this.f54366b = subject;
        this.f54367c = i11;
    }

    public final void onClick(View view) {
        RankListFragment.b.H1(this.f54365a, this.f54366b, this.f54367c, view);
    }
}
