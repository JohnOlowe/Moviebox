/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.videodetail.VideoDetailAllEpisodesFragment;
import kotlin.jvm.functions.Function1;

public final class p0
implements Function1 {
    public final /* synthetic */ VideoDetailAllEpisodesFragment a;

    public /* synthetic */ p0(VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment) {
        this.a = videoDetailAllEpisodesFragment;
    }

    public final Object invoke(Object object) {
        VideoDetailAllEpisodesFragment videoDetailAllEpisodesFragment = this.a;
        object = (ResourcesSeasonList)object;
        return VideoDetailAllEpisodesFragment.t0(videoDetailAllEpisodesFragment, (ResourcesSeasonList)object);
    }
}

