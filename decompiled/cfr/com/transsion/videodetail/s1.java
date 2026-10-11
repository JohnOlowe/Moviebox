/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.moviedetailapi.bean.ResourcesSeasonList;
import com.transsion.videodetail.VideoEpisodeFragment;
import kotlin.jvm.functions.Function1;

public final class s1
implements Function1 {
    public final /* synthetic */ VideoEpisodeFragment a;

    public /* synthetic */ s1(VideoEpisodeFragment videoEpisodeFragment) {
        this.a = videoEpisodeFragment;
    }

    public final Object invoke(Object object) {
        VideoEpisodeFragment videoEpisodeFragment = this.a;
        object = (ResourcesSeasonList)object;
        return VideoEpisodeFragment.m0(videoEpisodeFragment, (ResourcesSeasonList)object);
    }
}

