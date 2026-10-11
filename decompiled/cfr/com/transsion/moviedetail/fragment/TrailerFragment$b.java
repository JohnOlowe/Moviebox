/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetail.fragment;

import com.tn.lib.view.SecondariesSeekBar;
import com.tn.lib.view.v;
import com.transsion.moviedetail.fragment.TrailerFragment;
import kotlin.jvm.internal.Intrinsics;

public final class TrailerFragment$b
implements v {
    private long a;
    final /* synthetic */ TrailerFragment b;

    TrailerFragment$b(TrailerFragment trailerFragment) {
        this.b = trailerFragment;
    }

    public void a(SecondariesSeekBar object) {
        Intrinsics.h(object, "seekBar");
        TrailerFragment.m0(this.b, false);
        object = TrailerFragment.i0(this.b);
        long l8 = this.a;
        TrailerFragment trailerFragment = this.b;
        long l9 = TrailerFragment.h0(trailerFragment);
        l8 *= l9;
        int n8 = 100;
        l9 = n8;
        object.seekTo(l8 /= l9);
        object = TrailerFragment.i0(this.b);
        boolean bl = object.isPlaying();
        if (!bl) {
            object = TrailerFragment.i0(this.b);
            object.play();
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
        TrailerFragment.m0(this.b, true);
    }
}

