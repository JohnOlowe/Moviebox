package com.transsion.home.fragment.tab;

import com.transsion.memberapi.MemberRemindData;

/* compiled from: source */
public final /* synthetic */ class l0 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SubTabFragment f54566a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ MemberRemindData f54567b;

    public /* synthetic */ l0(SubTabFragment subTabFragment, MemberRemindData memberRemindData) {
        this.f54566a = subTabFragment;
        this.f54567b = memberRemindData;
    }

    public final void run() {
        SubTabFragment.r1(this.f54566a, this.f54567b);
    }
}
