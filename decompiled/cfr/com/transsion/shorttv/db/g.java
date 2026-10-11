/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.db;

import com.transsion.shorttv.db.ShortTvFavoriteStateBean;
import com.transsion.shorttv.db.i;
import kotlin.jvm.functions.Function1;
import z3.b;

public final class g
implements Function1 {
    public final /* synthetic */ i a;
    public final /* synthetic */ ShortTvFavoriteStateBean b;

    public /* synthetic */ g(i i8, ShortTvFavoriteStateBean shortTvFavoriteStateBean) {
        this.a = i8;
        this.b = shortTvFavoriteStateBean;
    }

    public final Object invoke(Object object) {
        i i8 = this.a;
        ShortTvFavoriteStateBean shortTvFavoriteStateBean = this.b;
        object = (b)object;
        return i.f(i8, shortTvFavoriteStateBean, (b)object);
    }
}

