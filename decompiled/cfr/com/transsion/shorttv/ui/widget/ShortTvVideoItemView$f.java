/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import com.transsion.shorttv.bean.Media;
import com.transsion.shorttv.bean.ShortTVItem;
import com.transsion.shorttv.bean.Video;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;
import com.transsion.shorttv.ui.widget.c$b;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import js.e;
import qs.d;

public final class ShortTvVideoItemView$f
implements c$b {
    final /* synthetic */ ShortTvVideoItemView a;

    ShortTvVideoItemView$f(ShortTvVideoItemView shortTvVideoItemView) {
        this.a = shortTvVideoItemView;
    }

    public d a() {
        Object object = ShortTvVideoItemView.access$getMShortTvViewModel$p(this.a);
        object = object != null ? ((ShortTvViewModel)object).s0() : null;
        return object;
    }

    public String b() {
        Object object = ShortTvVideoItemView.access$getData$p(this.a);
        object = object != null && (object = ((e)object).d()) != null && (object = ((ShortTVItem)object).getVideo()) != null && (object = ((Media)object).getVideo()) != null ? ((Video)object).getUrl() : null;
        return object;
    }

    public boolean c() {
        return ShortTvVideoItemView.access$isLoading$p(this.a);
    }

    public void d() {
        ShortTvVideoItemView.access$showRightMenu(this.a);
    }
}

