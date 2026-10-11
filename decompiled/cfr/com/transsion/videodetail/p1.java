/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.videodetail.VideoEpisodeFragment;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class p1
implements Function1 {
    public final /* synthetic */ VideoEpisodeFragment a;

    public /* synthetic */ p1(VideoEpisodeFragment videoEpisodeFragment) {
        this.a = videoEpisodeFragment;
    }

    public final Object invoke(Object object) {
        VideoEpisodeFragment videoEpisodeFragment = this.a;
        object = (List)object;
        return VideoEpisodeFragment.h0(videoEpisodeFragment, (List)object);
    }
}

