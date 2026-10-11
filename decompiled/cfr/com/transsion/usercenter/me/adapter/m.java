/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.transsion.usercenter.me.adapter.n;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import kotlin.jvm.functions.Function1;

public final class m
implements Function1 {
    public final /* synthetic */ n a;
    public final /* synthetic */ MeItemInfo b;

    public /* synthetic */ m(n n8, MeItemInfo meItemInfo) {
        this.a = n8;
        this.b = meItemInfo;
    }

    public final Object invoke(Object object) {
        n n8 = this.a;
        MeItemInfo meItemInfo = this.b;
        object = (View)object;
        return n.z(n8, meItemInfo, (View)object);
    }
}

