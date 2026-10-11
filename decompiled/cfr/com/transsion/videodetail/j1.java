/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.moviedetailapi.bean.DubsInfo;
import com.transsion.videodetail.VideoEpisodeFragment;
import kotlin.jvm.functions.Function1;

public final class j1
implements Function1 {
    public final /* synthetic */ VideoEpisodeFragment a;

    public /* synthetic */ j1(VideoEpisodeFragment videoEpisodeFragment) {
        this.a = videoEpisodeFragment;
    }

    public final Object invoke(Object object) {
        VideoEpisodeFragment videoEpisodeFragment = this.a;
        object = (DubsInfo)object;
        return VideoEpisodeFragment.e0(videoEpisodeFragment, (DubsInfo)object);
    }
}

