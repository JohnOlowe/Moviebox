/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv.factory;

import androidx.fragment.app.FragmentActivity;
import com.transsion.postdetail.shorttv.factory.g;
import kotlin.jvm.functions.Function1;

public final class f
implements Function1 {
    public final /* synthetic */ FragmentActivity a;

    public /* synthetic */ f(FragmentActivity fragmentActivity) {
        this.a = fragmentActivity;
    }

    public final Object invoke(Object object) {
        FragmentActivity fragmentActivity = this.a;
        boolean bl = (Boolean)object;
        return g.i(fragmentActivity, bl);
    }
}

