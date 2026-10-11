/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.videodetail.VideoEpisodeFragment;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import kotlin.jvm.functions.Function1;

public final class q1
implements Function1 {
    public final /* synthetic */ VideoEpisodeFragment a;

    public /* synthetic */ q1(VideoEpisodeFragment videoEpisodeFragment) {
        this.a = videoEpisodeFragment;
    }

    public final Object invoke(Object object) {
        VideoEpisodeFragment videoEpisodeFragment = this.a;
        object = (VideoDetailMediaSource)object;
        return VideoEpisodeFragment.f0(videoEpisodeFragment, (VideoDetailMediaSource)object);
    }
}

