/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me;

import android.view.View;
import com.transsion.usercenter.me.MeFragment;
import kotlin.jvm.functions.Function1;

public final class p
implements Function1 {
    public final /* synthetic */ MeFragment a;

    public /* synthetic */ p(MeFragment meFragment) {
        this.a = meFragment;
    }

    public final Object invoke(Object object) {
        MeFragment meFragment = this.a;
        object = (View)object;
        return MeFragment.s0(meFragment, (View)object);
    }
}

