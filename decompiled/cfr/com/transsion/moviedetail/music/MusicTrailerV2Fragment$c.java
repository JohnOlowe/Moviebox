/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.music;

import androidx.constraintlayout.widget.Group;
import cn.j;
import com.tn.lib.view.SecondariesSeekBar;
import com.tn.lib.view.v;
import com.transsion.moviedetail.music.MusicTrailerV2Fragment;
import kotlin.jvm.internal.Intrinsics;

public final class MusicTrailerV2Fragment$c
implements v {
    private long a;
    final /* synthetic */ MusicTrailerV2Fragment b;

    MusicTrailerV2Fragment$c(MusicTrailerV2Fragment musicTrailerV2Fragment) {
        this.b = musicTrailerV2Fragment;
    }

    public void a(SecondariesSeekBar object) {
        Intrinsics.h(object, "seekBar");
        MusicTrailerV2Fragment.u0(this.b, false);
        object = (j)this.b.getMViewBinding();
        if (object != null && (object = ((j)object).b) != null) {
            ((Group)object).setVisibility(0);
        }
        if ((object = MusicTrailerV2Fragment.q0(this.b)) != null) {
            long l8 = this.a;
            MusicTrailerV2Fragment musicTrailerV2Fragment = this.b;
            long l9 = MusicTrailerV2Fragment.p0(musicTrailerV2Fragment);
            l8 *= l9;
            int n8 = 100;
            l9 = n8;
            object.seekTo(l8 /= l9);
        }
    }

    public void b(SecondariesSeekBar secondariesSeekBar, long l8, boolean bl) {
        String string2 = "seekBar";
        Intrinsics.h(secondariesSeekBar, string2);
        if (bl) {
            this.a = l8;
        }
    }

    public void c(SecondariesSeekBar secondariesSeekBar) {
        Intrinsics.h(secondariesSeekBar, "seekBar");
        MusicTrailerV2Fragment.u0(this.b, true);
    }
}

