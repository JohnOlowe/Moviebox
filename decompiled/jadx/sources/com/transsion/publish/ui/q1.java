package com.transsion.publish.ui;

import android.media.MediaPlayer;

/* compiled from: source */
public final /* synthetic */ class q1 implements MediaPlayer.OnPreparedListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoPreviewActivity f59493a;

    public /* synthetic */ q1(VideoPreviewActivity videoPreviewActivity) {
        this.f59493a = videoPreviewActivity;
    }

    public final void onPrepared(MediaPlayer mediaPlayer) {
        VideoPreviewActivity.z0(this.f59493a, mediaPlayer);
    }
}
