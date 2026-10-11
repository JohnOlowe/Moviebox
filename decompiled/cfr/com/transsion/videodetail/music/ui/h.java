/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail.music.ui;

import com.transsion.baselib.db.video.VideoDetailPlayBean;
import com.transsion.videodetail.music.ui.MusicDetailFragment;
import kotlin.jvm.functions.Function1;

public final class h
implements Function1 {
    public final /* synthetic */ MusicDetailFragment a;

    public /* synthetic */ h(MusicDetailFragment musicDetailFragment) {
        this.a = musicDetailFragment;
    }

    public final Object invoke(Object object) {
        MusicDetailFragment musicDetailFragment = this.a;
        object = (VideoDetailPlayBean)object;
        return MusicDetailFragment.E0(musicDetailFragment, (VideoDetailPlayBean)object);
    }
}

