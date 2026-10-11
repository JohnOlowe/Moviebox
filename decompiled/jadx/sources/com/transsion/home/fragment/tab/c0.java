package com.transsion.home.fragment.tab;

import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberRemindData;
import kotlin.jvm.functions.Function1;

/* compiled from: source */
public final /* synthetic */ class c0 implements Function1 {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ IMemberApi f54508a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ SubTabFragment f54509b;

    public /* synthetic */ c0(IMemberApi iMemberApi, SubTabFragment subTabFragment) {
        this.f54508a = iMemberApi;
        this.f54509b = subTabFragment;
    }

    public final Object invoke(Object obj) {
        return SubTabFragment.q1(this.f54508a, this.f54509b, (MemberRemindData) obj);
    }
}
