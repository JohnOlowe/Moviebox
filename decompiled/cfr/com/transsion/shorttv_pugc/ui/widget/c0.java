/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import com.transsion.shorttv_pugc.ui.widget.ShortTvVideoItemView;

public final class c0
implements androidx.lifecycle.c0 {
    public final /* synthetic */ ShortTvVideoItemView a;

    public /* synthetic */ c0(ShortTvVideoItemView shortTvVideoItemView) {
        this.a = shortTvVideoItemView;
    }

    public final void onChanged(Object object) {
        ShortTvVideoItemView shortTvVideoItemView = this.a;
        object = (Boolean)object;
        ShortTvVideoItemView.s(shortTvVideoItemView, (Boolean)object);
    }
}

