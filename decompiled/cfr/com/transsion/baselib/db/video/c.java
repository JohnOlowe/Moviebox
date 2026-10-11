/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.video;

import com.transsion.baselib.db.video.ShortTvFavoriteState;
import com.transsion.baselib.db.video.d;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class c
implements Function1 {
    public final /* synthetic */ d a;
    public final /* synthetic */ ShortTvFavoriteState b;

    public /* synthetic */ c(d d9, ShortTvFavoriteState shortTvFavoriteState) {
        this.a = d9;
        this.b = shortTvFavoriteState;
    }

    public final Object invoke(Object object) {
        d d9 = this.a;
        ShortTvFavoriteState shortTvFavoriteState = this.b;
        object = (b)object;
        return d.e(d9, shortTvFavoriteState, (b)object);
    }
}

