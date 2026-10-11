/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import com.transsion.shorttv.ad.playeroverlayad.ShortTvPlayerOverlayAdContainer;
import com.transsion.shorttv.ad.playeroverlayad.a;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;
import kotlin.jvm.functions.Function1;

public final class x
implements Function1 {
    public final /* synthetic */ a a;
    public final /* synthetic */ ShortTvVideoItemView b;
    public final /* synthetic */ ShortTvPlayerOverlayAdContainer c;

    public /* synthetic */ x(a a9, ShortTvVideoItemView shortTvVideoItemView, ShortTvPlayerOverlayAdContainer shortTvPlayerOverlayAdContainer) {
        this.a = a9;
        this.b = shortTvVideoItemView;
        this.c = shortTvPlayerOverlayAdContainer;
    }

    public final Object invoke(Object object) {
        a a9 = this.a;
        ShortTvVideoItemView shortTvVideoItemView = this.b;
        ShortTvPlayerOverlayAdContainer shortTvPlayerOverlayAdContainer = this.c;
        boolean bl = (Boolean)object;
        return ShortTvVideoItemView.o(a9, shortTvVideoItemView, shortTvPlayerOverlayAdContainer, bl);
    }
}

