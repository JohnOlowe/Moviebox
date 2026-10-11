/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import android.view.View;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.videodetail.StreamDetailFragment;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import com.transsion.videofloat.bean.FloatActionType;
import fo.a$b;
import go.a;
import jx.i;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import tn.e;

public final class StreamDetailFragment$h
implements a$b {
    final /* synthetic */ StreamDetailFragment a;

    StreamDetailFragment$h(StreamDetailFragment streamDetailFragment) {
        this.a = streamDetailFragment;
    }

    public void a() {
        StreamDetailFragment.K0(this.a);
    }

    public boolean b() {
        Object object = this.a;
        boolean bl = StreamDetailFragment.R0((StreamDetailFragment)object);
        if (bl && (bl = ((m)(object = m.a)).e())) {
            object = this.a;
            VideoDetailMediaSource videoDetailMediaSource = (VideoDetailMediaSource)StreamDetailFragment.S0((StreamDetailFragment)object).x().f();
            StreamDetailFragment.M0((StreamDetailFragment)object, videoDetailMediaSource);
        }
        return StreamDetailFragment.R0(this.a);
    }

    public boolean c(FloatActionType floatActionType) {
        Intrinsics.h((Object)floatActionType, "actionType");
        return StreamDetailFragment.X0(this.a, floatActionType);
    }

    public void d(LongVodUiType longVodUiType) {
        Intrinsics.h((Object)longVodUiType, "uiType");
        StreamDetailFragment.W0(this.a, longVodUiType);
        StreamDetailFragment.T0(this.a, longVodUiType);
        e e9 = StreamDetailFragment.O0(this.a);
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
        return StreamDetailFragment.P0(this.a);
    }

    public void f(a a9) {
        StreamDetailFragment.U0(this.a, a9);
    }

    public void g(boolean n8) {
        Object object = (i)this.a.getMViewBinding();
        if (object != null && (object = ((i)object).l) != null) {
            n8 = n8 != 0 ? 0 : 8;
            ((View)object).setVisibility(n8);
        }
    }

    public void h(String string2) {
        StreamDetailFragment.S0(this.a).y().n(string2);
    }

    public void onCompletion() {
        StreamDetailFragment.K0(this.a);
    }
}

