/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.media.MediaPlayer;
import com.transsion.publish.ui.VideoPreviewActivity;

public final class s1
implements MediaPlayer.OnInfoListener {
    public final /* synthetic */ VideoPreviewActivity a;

    public /* synthetic */ s1(VideoPreviewActivity videoPreviewActivity) {
        this.a = videoPreviewActivity;
    }

    public final boolean onInfo(MediaPlayer mediaPlayer, int n8, int n9) {
        return VideoPreviewActivity.e0(this.a, mediaPlayer, n8, n9);
    }
}

