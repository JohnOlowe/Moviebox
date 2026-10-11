/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.ui;

import android.media.MediaPlayer;
import com.transsion.publish.api.AudioEntity;
import com.transsion.publish.ui.SelectMusicActivity;
import com.transsion.publish.ui.SelectMusicActivity$b;

public final class d1
implements MediaPlayer.OnCompletionListener {
    public final /* synthetic */ SelectMusicActivity a;
    public final /* synthetic */ AudioEntity b;

    public /* synthetic */ d1(SelectMusicActivity selectMusicActivity, AudioEntity audioEntity) {
        this.a = selectMusicActivity;
        this.b = audioEntity;
    }

    public final void onCompletion(MediaPlayer mediaPlayer) {
        SelectMusicActivity selectMusicActivity = this.a;
        AudioEntity audioEntity = this.b;
        SelectMusicActivity$b.b(selectMusicActivity, audioEntity, mediaPlayer);
    }
}

