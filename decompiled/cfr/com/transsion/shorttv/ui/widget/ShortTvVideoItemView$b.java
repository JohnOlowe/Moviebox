/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.c0;
import com.transsion.player.orplayer.g;
import com.transsion.player.ui.ORPlayerView;
import com.transsion.shorttv.bean.Subject;
import com.transsion.shorttv.ui.widget.ShortTvVideoItemView;
import com.transsion.shorttv.viewmodel.ShortTvViewModel;
import js.e;
import kotlin.Unit;
import qs.i;

public final class ShortTvVideoItemView$b
implements c0 {
    final /* synthetic */ ShortTvVideoItemView a;
    final /* synthetic */ i b;

    ShortTvVideoItemView$b(ShortTvVideoItemView shortTvVideoItemView, i i8) {
        this.a = shortTvVideoItemView;
        this.b = i8;
    }

    public void a(Unit object) {
        int n8;
        object = this.a;
        int n9 = 0;
        Object object2 = null;
        ShortTvVideoItemView.access$setLoading((ShortTvVideoItemView)object, false);
        object = ShortTvVideoItemView.access$getMShortTvViewModel$p(this.a);
        if (object != null && (object = ((ShortTvViewModel)object).l0()) != null) {
            ((LiveData)object).o(this);
        }
        object = ShortTvVideoItemView.access$getMShortTvViewModel$p(this.a);
        n9 = 0;
        object2 = null;
        if (object != null && (object = ((ShortTvViewModel)object).l0()) != null) {
            ((b0)object).q(null);
        }
        if ((object = ShortTvVideoItemView.access$getMShortTvViewModel$p(this.a)) != null && (object = ((ShortTvViewModel)object).H0()) != null) {
            object2 = object = ((LiveData)object).f();
            object2 = (Subject)object;
        }
        if (object2 != null && (n8 = ((Subject)object2).isPaid()) == (n9 = 1)) {
            object = this.a;
            object2 = ShortTvVideoItemView.access$getOrPlayer$p((ShortTvVideoItemView)object);
            ORPlayerView oRPlayerView = ShortTvVideoItemView.access$getOrPlayerView$p(this.a);
            e e9 = ShortTvVideoItemView.access$getData$p(this.a);
            ((ShortTvVideoItemView)object).updateShortTvInfo((g)object2, oRPlayerView, e9);
        } else {
            object = this.a;
            object2 = this.b.getUserId();
            ShortTvVideoItemView.access$callPayMethod((ShortTvVideoItemView)object, (String)object2);
        }
    }
}

