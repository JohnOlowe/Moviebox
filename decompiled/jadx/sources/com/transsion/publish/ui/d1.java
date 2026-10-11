package com.transsion.publish.ui;

import android.media.MediaPlayer;
import com.transsion.publish.api.AudioEntity;
import com.transsion.publish.ui.SelectMusicActivity;

/* compiled from: source */
public final /* synthetic */ class d1 implements MediaPlayer.OnCompletionListener {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ SelectMusicActivity f59455a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ AudioEntity f59456b;

    public /* synthetic */ d1(SelectMusicActivity selectMusicActivity, AudioEntity audioEntity) {
        this.f59455a = selectMusicActivity;
        this.f59456b = audioEntity;
    }

    public final void onCompletion(MediaPlayer mediaPlayer) {
        SelectMusicActivity.b.c(this.f59455a, this.f59456b, mediaPlayer);
    }
}
