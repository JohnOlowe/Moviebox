/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.widget;

import com.transsion.shorttv_pugc.base.widget.expand.ExpandView;
import com.transsion.shorttv_pugc.base.widget.expand.ExpandView$c;
import com.transsion.shorttv_pugc.ui.widget.ShortTvVideoItemView;

public final class ShortTvVideoItemView$d
implements ExpandView$c {
    final /* synthetic */ ShortTvVideoItemView a;

    ShortTvVideoItemView$d(ShortTvVideoItemView shortTvVideoItemView) {
        this.a = shortTvVideoItemView;
    }

    public void a(ExpandView expandView) {
        ShortTvVideoItemView.access$showRightMenu(this.a);
    }

    public void b(ExpandView expandView) {
        ShortTvVideoItemView.access$autoHideRightMenu(this.a);
    }
}

