/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.media.MediaPlayer;
import com.transsion.publish.ui.VideoPreviewActivity;

public final class q1
implements MediaPlayer.OnPreparedListener {
    public final /* synthetic */ VideoPreviewActivity a;

    public /* synthetic */ q1(VideoPreviewActivity videoPreviewActivity) {
        this.a = videoPreviewActivity;
    }

    public final void onPrepared(MediaPlayer mediaPlayer) {
        VideoPreviewActivity.g0(this.a, mediaPlayer);
    }
}

