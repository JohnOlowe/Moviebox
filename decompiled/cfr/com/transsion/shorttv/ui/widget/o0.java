/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;
import com.transsion.shorttv.utils.ShortTvVideoCtrBean;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref$IntRef;

public final class o0
implements Function1 {
    public final /* synthetic */ ShortTvVideoItemView a;
    public final /* synthetic */ Ref$IntRef b;
    public final /* synthetic */ ShortTVItem c;

    public /* synthetic */ o0(ShortTvVideoItemView shortTvVideoItemView, Ref$IntRef ref$IntRef, ShortTVItem shortTVItem) {
        this.a = shortTvVideoItemView;
        this.b = ref$IntRef;
        this.c = shortTVItem;
    }

    public final Object invoke(Object object) {
        ShortTvVideoItemView shortTvVideoItemView = this.a;
        Ref$IntRef ref$IntRef = this.b;
        ShortTVItem shortTVItem = this.c;
        object = (ShortTvVideoCtrBean)object;
        return ShortTvVideoItemView.u(shortTvVideoItemView, ref$IntRef, shortTVItem, (ShortTvVideoCtrBean)object);
    }
}

