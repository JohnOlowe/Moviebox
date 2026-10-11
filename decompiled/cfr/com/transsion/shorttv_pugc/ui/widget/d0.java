/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import androidx.lifecycle.c0;
import com.transsion.shorttv_pugc.ui.widget.ShortTvVideoItemView;

public final class d0
implements c0 {
    public final /* synthetic */ ShortTvVideoItemView a;

    public /* synthetic */ d0(ShortTvVideoItemView shortTvVideoItemView) {
        this.a = shortTvVideoItemView;
    }

    public final void onChanged(Object object) {
        ShortTvVideoItemView shortTvVideoItemView = this.a;
        object = (String)object;
        ShortTvVideoItemView.t(shortTvVideoItemView, (String)object);
    }
}

