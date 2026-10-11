/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.tab;

import com.transsion.home.fragment.tab.SubTabFragment;
import com.transsion.memberapi.MemberRemindData;

public final class l0
implements Runnable {
    public final /* synthetic */ SubTabFragment a;
    public final /* synthetic */ MemberRemindData b;

    public /* synthetic */ l0(SubTabFragment subTabFragment, MemberRemindData memberRemindData) {
        this.a = subTabFragment;
        this.b = memberRemindData;
    }

    public final void run() {
        SubTabFragment subTabFragment = this.a;
        MemberRemindData memberRemindData = this.b;
        SubTabFragment.G0(subTabFragment, memberRemindData);
    }
}

