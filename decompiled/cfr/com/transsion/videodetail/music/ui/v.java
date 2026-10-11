/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import android.graphics.drawable.BitmapDrawable;
import com.transsion.videodetail.music.ui.MusicDetailFragment;
import kotlin.jvm.functions.Function1;

public final class v
implements Function1 {
    public final /* synthetic */ MusicDetailFragment a;

    public /* synthetic */ v(MusicDetailFragment musicDetailFragment) {
        this.a = musicDetailFragment;
    }

    public final Object invoke(Object object) {
        MusicDetailFragment musicDetailFragment = this.a;
        object = (BitmapDrawable)object;
        return MusicDetailFragment.n0(musicDetailFragment, (BitmapDrawable)object);
    }
}

