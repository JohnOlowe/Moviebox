/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.me.adapter;

import android.view.View;
import com.transsion.usercenter.me.adapter.x;
import com.transsion.usercenter.profile.bean.MeItemInfo;
import kotlin.jvm.functions.Function1;

public final class w
implements Function1 {
    public final /* synthetic */ x a;
    public final /* synthetic */ MeItemInfo b;

    public /* synthetic */ w(x x8, MeItemInfo meItemInfo) {
        this.a = x8;
        this.b = meItemInfo;
    }

    public final Object invoke(Object object) {
        x x8 = this.a;
        MeItemInfo meItemInfo = this.b;
        object = (View)object;
        return x.z(x8, meItemInfo, (View)object);
    }
}

