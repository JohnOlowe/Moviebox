/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import android.view.View;
import com.transsion.player.longvideo.ui.LongVodUiType;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import com.transsion.videodetail.music.bean.MusicStateEnum;
import com.transsion.videodetail.music.ui.MusicDetailFragment;
import com.transsion.videodetail.music.widget.MusicDetailListOperateView;
import com.transsion.videofloat.bean.FloatActionType;
import fo.a$b;
import fo.a$b$a;
import go.a;
import jx.f;
import kotlin.jvm.internal.Intrinsics;
import nh.m;
import tn.e;

public final class MusicDetailFragment$g
implements a$b {
    final /* synthetic */ MusicDetailFragment a;

    MusicDetailFragment$g(MusicDetailFragment musicDetailFragment) {
        this.a = musicDetailFragment;
    }

    public void a() {
        MusicDetailFragment.K0(this.a);
    }

    public boolean b() {
        Object object = this.a;
        boolean bl = MusicDetailFragment.U0((MusicDetailFragment)object);
        if (bl && (bl = ((m)(object = m.a)).e())) {
            object = this.a;
            VideoDetailMediaSource videoDetailMediaSource = (VideoDetailMediaSource)MusicDetailFragment.V0((MusicDetailFragment)object).x().f();
            MusicDetailFragment.M0((MusicDetailFragment)object, videoDetailMediaSource);
        }
        return MusicDetailFragment.U0(this.a);
    }

    public boolean c(FloatActionType floatActionType) {
        Intrinsics.h((Object)floatActionType, "actionType");
        return false;
    }

    public void d(LongVodUiType longVodUiType) {
        Enum enum_;
        Intrinsics.h((Object)longVodUiType, "uiType");
        MusicDetailFragment.X0(this.a, longVodUiType);
        Object object = (f)this.a.getMViewBinding();
        if (object != null && (object = ((f)object).o) != null) {
            enum_ = MusicStateEnum.CLOSE;
            ((MusicDetailListOperateView)object).setState((MusicStateEnum)enum_);
        }
        if ((object = MusicDetailFragment.O0(this.a)) != null) {
            boolean bl;
            enum_ = LongVodUiType.MIDDLE;
            if (longVodUiType != enum_) {
                bl = true;
            } else {
                bl = false;
                longVodUiType = null;
            }
            ((e)object).x(bl);
        }
    }

    public View e() {
        return MusicDetailFragment.R0(this.a);
    }

    public void f(a a9) {
        MusicDetailFragment.Y0(this.a, a9);
    }

    public void g(boolean n8) {
        Object object = (f)this.a.getMViewBinding();
        if (object != null && (object = ((f)object).k) != null) {
            n8 = n8 != 0 ? 0 : 8;
            ((View)object).setVisibility(n8);
        }
    }

    public void h(String string2) {
        a$b$a.a(this, string2);
    }

    public void onCompletion() {
        MusicDetailFragment.K0(this.a);
    }
}

