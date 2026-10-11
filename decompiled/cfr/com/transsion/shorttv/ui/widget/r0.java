/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import androidx.lifecycle.c0;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;

public final class r0
implements c0 {
    public final /* synthetic */ ShortTvVideoItemView a;

    public /* synthetic */ r0(ShortTvVideoItemView shortTvVideoItemView) {
        this.a = shortTvVideoItemView;
    }

    public final void onChanged(Object object) {
        ShortTvVideoItemView shortTvVideoItemView = this.a;
        object = (Boolean)object;
        ShortTvVideoItemView.h(shortTvVideoItemView, (Boolean)object);
    }
}

