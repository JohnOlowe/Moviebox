/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import android.view.View;
import cn.h;
import com.transsion.moviedetail.fragment.MovieDetailFragment;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.videofloat.bean.FloatActionType;
import fo.a$b;
import fo.a$b$a;
import go.a;
import kotlin.jvm.internal.Intrinsics;
import tn.e;

public final class MovieDetailFragment$g
implements a$b {
    final /* synthetic */ MovieDetailFragment a;

    MovieDetailFragment$g(MovieDetailFragment movieDetailFragment) {
        this.a = movieDetailFragment;
    }

    public void a() {
    }

    public boolean b() {
        return false;
    }

    public boolean c(FloatActionType floatActionType) {
        Intrinsics.h((Object)floatActionType, "actionType");
        return MovieDetailFragment.P0(this.a, floatActionType);
    }

    public void d(LongVodUiType longVodUiType) {
        Intrinsics.h((Object)longVodUiType, "uiType");
        MovieDetailFragment.O0(this.a, longVodUiType);
        MovieDetailFragment.L0(this.a, longVodUiType);
        e e9 = MovieDetailFragment.I0(this.a);
        if (e9 != null) {
            boolean bl;
            LongVodUiType longVodUiType2 = LongVodUiType.MIDDLE;
            if (longVodUiType != longVodUiType2) {
                bl = true;
            } else {
                bl = false;
                longVodUiType = null;
            }
            e9.x(bl);
        }
    }

    public View e() {
        return MovieDetailFragment.J0(this.a);
    }

    public void f(a a9) {
        MovieDetailFragment.M0(this.a, a9);
    }

    public void g(boolean n8) {
        Object object = (h)this.a.getMViewBinding();
        if (object != null && (object = ((h)object).l) != null) {
            n8 = n8 != 0 ? 0 : 8;
            ((View)object).setVisibility(n8);
        }
    }

    public void h(String string2) {
        a$b$a.a(this, string2);
    }

    public void onCompletion() {
    }
}

