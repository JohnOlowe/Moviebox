/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.shorttv_pugc.factory;

import androidx.fragment.app.FragmentActivity;
import com.transsion.postdetail.shorttv_pugc.factory.f;
import kotlin.jvm.functions.Function1;

public final class e
implements Function1 {
    public final /* synthetic */ FragmentActivity a;

    public /* synthetic */ e(FragmentActivity fragmentActivity) {
        this.a = fragmentActivity;
    }

    public final Object invoke(Object object) {
        FragmentActivity fragmentActivity = this.a;
        boolean bl = (Boolean)object;
        return f.i(fragmentActivity, bl);
    }
}

