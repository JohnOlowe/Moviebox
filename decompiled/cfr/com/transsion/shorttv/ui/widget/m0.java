/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;

public final class m0
implements Runnable {
    public final /* synthetic */ ShortTvVideoItemView a;
    public final /* synthetic */ Integer b;
    public final /* synthetic */ Integer c;

    public /* synthetic */ m0(ShortTvVideoItemView shortTvVideoItemView, Integer n8, Integer n9) {
        this.a = shortTvVideoItemView;
        this.b = n8;
        this.c = n9;
    }

    public final void run() {
        ShortTvVideoItemView shortTvVideoItemView = this.a;
        Integer n8 = this.b;
        Integer n9 = this.c;
        ShortTvVideoItemView.G(shortTvVideoItemView, n8, n9);
    }
}

