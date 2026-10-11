/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.videodetail.VideoDetailEpisodeSelectDialog;
import com.transsion.videodetail.bean.VideoDetailMediaSource;
import kotlin.jvm.functions.Function1;

public final class a1
implements Function1 {
    public final /* synthetic */ VideoDetailEpisodeSelectDialog a;

    public /* synthetic */ a1(VideoDetailEpisodeSelectDialog videoDetailEpisodeSelectDialog) {
        this.a = videoDetailEpisodeSelectDialog;
    }

    public final Object invoke(Object object) {
        VideoDetailEpisodeSelectDialog videoDetailEpisodeSelectDialog = this.a;
        object = (VideoDetailMediaSource)object;
        return VideoDetailEpisodeSelectDialog.a0(videoDetailEpisodeSelectDialog, (VideoDetailMediaSource)object);
    }
}

