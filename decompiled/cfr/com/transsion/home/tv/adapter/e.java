/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.adapter;

import com.transsion.home.tv.adapter.f;
import com.transsion.home.tv.bean.TvChannelItem;
import kotlin.jvm.functions.Function2;

public final class e
implements Function2 {
    public final /* synthetic */ f a;

    public /* synthetic */ e(f f9) {
        this.a = f9;
    }

    public final Object invoke(Object object, Object object2) {
        f f9 = this.a;
        object = (TvChannelItem)object;
        int n8 = (Integer)object2;
        return f.S1(f9, (TvChannelItem)object, n8);
    }
}

