package com.transsion.publish.ui;

import android.media.MediaPlayer;

/* compiled from: source */
public final /* synthetic */ class s1 implements MediaPlayer.OnInfoListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ VideoPreviewActivity f59497a;

    public /* synthetic */ s1(VideoPreviewActivity videoPreviewActivity) {
        this.f59497a = videoPreviewActivity;
    }

    public final boolean onInfo(MediaPlayer mediaPlayer, int i11, int i12) {
        return VideoPreviewActivity.A0(this.f59497a, mediaPlayer, i11, i12);
    }
}
