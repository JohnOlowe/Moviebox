/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me;

import com.transsion.usercenter.me.MeFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class l
implements Function1 {
    public final /* synthetic */ MeFragment a;

    public /* synthetic */ l(MeFragment meFragment) {
        this.a = meFragment;
    }

    public final Object invoke(Object object) {
        MeFragment meFragment = this.a;
        object = (List)object;
        return MeFragment.c0(meFragment, (List)object);
    }
}

