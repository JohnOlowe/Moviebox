/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import com.transsion.shorttv.base.widget.expand.ExpandView;
import com.transsion.shorttv.base.widget.expand.ExpandView$c;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;

public final class ShortTvVideoItemView$h
implements ExpandView$c {
    final /* synthetic */ ShortTvVideoItemView a;

    ShortTvVideoItemView$h(ShortTvVideoItemView shortTvVideoItemView) {
        this.a = shortTvVideoItemView;
    }

    public void a(ExpandView expandView) {
        ShortTvVideoItemView.access$showRightMenu(this.a);
    }

    public void b(ExpandView expandView) {
        ShortTvVideoItemView.access$autoHideRightMenu(this.a);
    }
}

