package com.transsion.home.fragment.rank;

import android.widget.TextView;
import com.transsion.home.fragment.rank.RankListFragment;
import com.transsion.moviedetailapi.bean.Subject;

/* compiled from: source */
public final /* synthetic */ class o implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ TextView f54359a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ TextView f54360b;

    /* renamed from: c  reason: collision with root package name */
    public final /* synthetic */ Subject f54361c;

    public /* synthetic */ o(TextView textView, TextView textView2, Subject subject) {
        this.f54359a = textView;
        this.f54360b = textView2;
        this.f54361c = subject;
    }

    public final void run() {
        RankListFragment.b.F1(this.f54359a, this.f54360b, this.f54361c);
    }
}
