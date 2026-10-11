/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.videodetail;

import com.transsion.videodetail.VideoDetailEpisodeSelectDialog;
import java.util.List;
import kotlin.jvm.functions.Function1;

public final class z0
implements Function1 {
    public final /* synthetic */ VideoDetailEpisodeSelectDialog a;

    public /* synthetic */ z0(VideoDetailEpisodeSelectDialog videoDetailEpisodeSelectDialog) {
        this.a = videoDetailEpisodeSelectDialog;
    }

    public final Object invoke(Object object) {
        VideoDetailEpisodeSelectDialog videoDetailEpisodeSelectDialog = this.a;
        object = (List)object;
        return VideoDetailEpisodeSelectDialog.Z(videoDetailEpisodeSelectDialog, (List)object);
    }
}

