/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import androidx.lifecycle.c0;
import com.transsion.shorttv_pugc.ui.widget.ShortTvVideoItemView;

public final class v
implements c0 {
    public final /* synthetic */ ShortTvVideoItemView a;

    public /* synthetic */ v(ShortTvVideoItemView shortTvVideoItemView) {
        this.a = shortTvVideoItemView;
    }

    public final void onChanged(Object object) {
        ShortTvVideoItemView shortTvVideoItemView = this.a;
        boolean bl = (Boolean)object;
        ShortTvVideoItemView.o(shortTvVideoItemView, bl);
    }
}

