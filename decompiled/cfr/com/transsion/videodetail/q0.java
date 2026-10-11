/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.videodetail.VideoDetailAllEpisodesFragment;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import kotlin.jvm.functions.Function1;

public final class q0
implements Function1 {
    public final /* synthetic */ VideoDetailAllEpisodesFragment a;

    public /* synthetic */ q0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment) {
        this.a = videoDetailAllEpisodesFragment;
    }

    public final Object invoke(Object object) {
        VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment = this.a;
        object = (VideoDetailMediaSource)object;
        return VideoDetailAllEpisodesFragment.s0(videoDetailAllEpisodesFragment, (VideoDetailMediaSource)object);
    }
}

