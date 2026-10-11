/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberRemindData;
import kotlin.jvm.functions.Function1;

public final class c0
implements Function1 {
    public final /* synthetic */ IMemberApi a;
    public final /* synthetic */ SubTabFragment b;

    public /* synthetic */ c0(IMemberApi iMemberApi, SubTabFragment subTabFragment) {
        this.a = iMemberApi;
        this.b = subTabFragment;
    }

    public final Object invoke(Object object) {
        IMemberApi iMemberApi = this.a;
        SubTabFragment subTabFragment = this.b;
        object = (MemberRemindData)object;
        return SubTabFragment.F0(iMemberApi, subTabFragment, (MemberRemindData)object);
    }
}

