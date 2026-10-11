/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import com.transsion.shorttv.bean.DubsInfo;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;
import kotlin.jvm.functions.Function1;

public final class h0
implements Function1 {
    public final /* synthetic */ ShortTvVideoItemView a;

    public /* synthetic */ h0(ShortTvVideoItemView shortTvVideoItemView) {
        this.a = shortTvVideoItemView;
    }

    public final Object invoke(Object object) {
        ShortTvVideoItemView shortTvVideoItemView = this.a;
        object = (DubsInfo)object;
        return ShortTvVideoItemView.k(shortTvVideoItemView, (DubsInfo)object);
    }
}

