package com.transsion.member;

import android.view.View;
import wm.o;

/* compiled from: source */
public final /* synthetic */ class j0 implements View.OnScrollChangeListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ o f55501a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MemberPremiumFragment f55502b;

    public /* synthetic */ j0(o oVar, MemberPremiumFragment memberPremiumFragment) {
        this.f55501a = oVar;
        this.f55502b = memberPremiumFragment;
    }

    public final void onScrollChange(View view, int i11, int i12, int i13, int i14) {
        MemberPremiumFragment.B0(this.f55501a, this.f55502b, view, i11, i12, i13, i14);
    }
}
