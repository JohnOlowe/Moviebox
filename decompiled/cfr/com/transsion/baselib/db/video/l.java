/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.ShortTVPlayBean;
import com.transsion.baselib.db.video.q;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class l
implements Function1 {
    public final /* synthetic */ q a;
    public final /* synthetic */ ShortTVPlayBean b;

    public /* synthetic */ l(q q8, ShortTVPlayBean shortTVPlayBean) {
        this.a = q8;
        this.b = shortTVPlayBean;
    }

    public final Object invoke(Object object) {
        q q8 = this.a;
        ShortTVPlayBean shortTVPlayBean = this.b;
        object = (b)object;
        return q.m(q8, shortTVPlayBean, (b)object);
    }
}

