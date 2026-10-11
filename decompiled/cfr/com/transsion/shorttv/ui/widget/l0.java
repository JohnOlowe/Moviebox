/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;
import com.transsion.shorttv.utils.ShortTvVideoCtrBean;
import kotlin.jvm.functions.Function1;

public final class l0
implements Function1 {
    public final /* synthetic */ ShortTvVideoItemView a;
    public final /* synthetic */ float b;

    public /* synthetic */ l0(ShortTvVideoItemView shortTvVideoItemView, float f9) {
        this.a = shortTvVideoItemView;
        this.b = f9;
    }

    public final Object invoke(Object object) {
        ShortTvVideoItemView shortTvVideoItemView = this.a;
        float f9 = this.b;
        object = (ShortTvVideoCtrBean)object;
        return ShortTvVideoItemView.l(shortTvVideoItemView, f9, (ShortTvVideoCtrBean)object);
    }
}

