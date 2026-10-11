/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me;

import com.transsion.usercenter.me.MeFragment;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import kotlin.jvm.functions.Function1;

public final class n
implements Function1 {
    public final /* synthetic */ MeFragment a;

    public /* synthetic */ n(MeFragment meFragment) {
        this.a = meFragment;
    }

    public final Object invoke(Object object) {
        MeFragment meFragment = this.a;
        object = (MeItemInfo)object;
        return MeFragment.o0(meFragment, (MeItemInfo)object);
    }
}

