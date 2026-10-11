/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import androidx.lifecycle.c0;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;

public final class q0
implements c0 {
    public final /* synthetic */ ShortTvVideoItemView a;

    public /* synthetic */ q0(ShortTvVideoItemView shortTvVideoItemView) {
        this.a = shortTvVideoItemView;
    }

    public final void onChanged(Object object) {
        ShortTvVideoItemView shortTvVideoItemView = this.a;
        boolean bl = (Boolean)object;
        ShortTvVideoItemView.i(shortTvVideoItemView, bl);
    }
}

