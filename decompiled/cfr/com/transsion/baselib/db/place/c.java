/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.place;

import com.transsion.baselib.db.place.d;
import java.util.List;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class c
implements Function1 {
    public final /* synthetic */ d a;
    public final /* synthetic */ List b;

    public /* synthetic */ c(d d9, List list2) {
        this.a = d9;
        this.b = list2;
    }

    public final Object invoke(Object object) {
        d d9 = this.a;
        List list2 = this.b;
        object = (b)object;
        return d.e(d9, list2, (b)object);
    }
}

