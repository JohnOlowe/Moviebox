/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.player;

import ao.e;
import com.transsion.audio.player.AudioPlayer;
import com.transsion.audio.player.AudioPlayer$initPlayer$1$onPrepare$1;
import com.transsion.audio.player.a;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import mo.c;
import mo.d;

public final class AudioPlayer$initPlayer$1
implements f {
    final /* synthetic */ AudioPlayer a;

    AudioPlayer$initPlayer$1(AudioPlayer audioPlayer) {
        this.a = audioPlayer;
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, d d9) {
        f$a.a(this, bl, n8, n9, d9);
    }

    public void initPlayer() {
        f$a.b(this);
        a$a.f(lg.a.a, "audio_log", "AudioPlayer --> initPlayer --> initPlayer ...", false, 4, null);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e e9) {
        f$a.c(this, e9);
    }

    public void onBufferedPosition(long l8, e e9) {
        f$a.d(this, l8, e9);
    }

    public void onCompletion(e e9) {
        f$a.e(this, e9);
        AudioPlayer.b(this.a, e9);
    }

    public void onFocusChange(boolean bl) {
        f$a.g(this, bl);
    }

    public void onIsPlayingChanged(boolean bl) {
        AudioPlayer.d(this.a, bl);
    }

    public void onLoadingBegin(e e9) {
        f$a.i(this, e9);
        AudioPlayer.e(this.a, e9);
    }

    public void onLoadingEnd(e e9) {
        f$a.k(this, e9);
        AudioPlayer.f(this.a, e9);
    }

    public void onLoadingProgress(int n8, float f9, e e9) {
        f$a.m(this, n8, f9, e9);
        AudioPlayer.g(this.a, n8, f9, e9);
    }

    public void onLoopingStart() {
        f$a.o(this);
    }

    public void onMediaItemTransition(String string2) {
        f$a.p(this, string2);
    }

    public void onPlayError(PlayError playError, e e9) {
        Intrinsics.h(playError, "errorInfo");
        f$a.q(this, playError, e9);
        AudioPlayer.j(this.a, playError, e9);
    }

    public void onPlayerRelease(e e9) {
        f$a.t(this, e9);
        AudioPlayer.k(this.a, e9);
    }

    public void onPlayerReset() {
        f$a.v(this);
    }

    public void onPrepare(e object) {
        f$a.w(this, (e)object);
        Object object2 = lg.a.a;
        int n8 = 4;
        String string2 = "audio_log";
        String string3 = "AudioPlayer --> initPlayer -->onPrepare ...";
        AudioPlayer$initPlayer$1$onPrepare$1 audioPlayer$initPlayer$1$onPrepare$1 = null;
        a$a.f((a$a)object2, string2, string3, false, n8, null);
        object = this.a;
        object2 = ((AudioPlayer)object).v();
        long l8 = object2 != null ? object2.getDuration() : 1L;
        ((AudioPlayer)object).Q(l8);
        object = this.a.u();
        if (object != null) {
            l8 = this.a.s();
            object2 = l8;
            ((AudioBean)object).setDuration((Long)object2);
        }
        object = this.a;
        object2 = ((AudioPlayer)object).u();
        ((AudioPlayer)object).R((AudioBean)object2);
        object = this.a.t();
        if (object != null) {
            object2 = o0.a(y0.a());
            object = this.a;
            string2 = null;
            audioPlayer$initPlayer$1$onPrepare$1 = new AudioPlayer$initPlayer$1$onPrepare$1((AudioPlayer)object, null);
            n8 = 3;
            string3 = null;
            i.d((n0)object2, null, null, audioPlayer$initPlayer$1$onPrepare$1, n8, null);
            object = this.a.v();
            if (object != null) {
                object.play();
            }
        } else {
            object = this.a.v();
            if (object != null) {
                object.play();
            }
        }
    }

    public void onProgress(long l8, e e9) {
        f$a.y(this, l8, e9);
        AudioPlayer.l(this.a, l8, e9);
    }

    public void onRenderFirstFrame() {
        f$a.A(this);
        a a9 = this.a.r();
        if (a9 != null) {
            a9.g();
        }
    }

    public void onSetDataSource() {
        f$a.B(this);
    }

    public void onTracksAudioBitrateChange(int n8) {
        f$a.C(this, n8);
    }

    public void onTracksChange(c c9) {
        f$a.D(this, c9);
    }

    public void onTracksVideoBitrateChange(int n8) {
        f$a.E(this, n8);
    }

    public void onVideoPause(e e9) {
        f$a.F(this, e9);
        AudioPlayer.h(this.a, e9);
        a$a.f(lg.a.a, "player", "AudioPlayer --> initPlayer --> onStateChanged 4 ...", false, 4, null);
    }

    public void onVideoSizeChanged(int n8, int n9) {
        f$a.H(this, n8, n9);
        a$a.f(lg.a.a, "audio_log", "AudioPlayer --> initPlayer --> onVideoSizeChanged ...", false, 4, null);
    }

    public void onVideoStart(e e9) {
        f$a.I(this, e9);
        AudioPlayer.i(this.a, e9);
        a$a.f(lg.a.a, "player", "onStateChanged 3 ...", false, 4, null);
    }

    public void setOnSeekCompleteListener() {
        f$a.K(this);
    }
}

