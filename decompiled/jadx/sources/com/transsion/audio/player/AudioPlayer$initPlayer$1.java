package com.transsion.audio.player;

import ao.e;
import com.transsion.baselib.db.audio.AudioBean;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import mo.c;
import mo.d;

/* compiled from: source */
public final class AudioPlayer$initPlayer$1 implements f {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ AudioPlayer f52200a;

    AudioPlayer$initPlayer$1(AudioPlayer audioPlayer) {
        this.f52200a = audioPlayer;
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public void initPlayer() {
        f.a.b(this);
        a.C0299a.f(a.f27369a, "audio_log", "AudioPlayer --> initPlayer --> initPlayer ...", false, 4, (Object) null);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e eVar) {
        f.a.c(this, eVar);
    }

    public void onBufferedPosition(long j11, e eVar) {
        f.a.d(this, j11, eVar);
    }

    public void onCompletion(e eVar) {
        f.a.e(this, eVar);
        this.f52200a.o(eVar);
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
    }

    public void onIsPlayingChanged(boolean z10) {
        this.f52200a.A(z10);
    }

    public void onLoadingBegin(e eVar) {
        f.a.i(this, eVar);
        this.f52200a.B(eVar);
    }

    public void onLoadingEnd(e eVar) {
        f.a.k(this, eVar);
        this.f52200a.C(eVar);
    }

    public void onLoadingProgress(int i11, float f11, e eVar) {
        f.a.m(this, i11, f11, eVar);
        this.f52200a.D(i11, f11, eVar);
    }

    public void onLoopingStart() {
        f.a.o(this);
    }

    public void onMediaItemTransition(String str) {
        f.a.p(this, str);
    }

    public void onPlayError(PlayError playError, e eVar) {
        Intrinsics.h(playError, "errorInfo");
        f.a.q(this, playError, eVar);
        this.f52200a.H(playError, eVar);
    }

    public void onPlayerRelease(e eVar) {
        f.a.t(this, eVar);
        this.f52200a.I(eVar);
    }

    public void onPlayerReset() {
        f.a.v(this);
    }

    public void onPrepare(e eVar) {
        long j11;
        f.a.w(this, eVar);
        a.C0299a.f(a.f27369a, "audio_log", "AudioPlayer --> initPlayer -->onPrepare ...", false, 4, (Object) null);
        AudioPlayer audioPlayer = this.f52200a;
        g v11 = audioPlayer.v();
        if (v11 != null) {
            j11 = v11.getDuration();
        } else {
            j11 = 1;
        }
        audioPlayer.Q(j11);
        AudioBean u11 = this.f52200a.u();
        if (u11 != null) {
            u11.setDuration(Long.valueOf(this.f52200a.s()));
        }
        AudioPlayer audioPlayer2 = this.f52200a;
        audioPlayer2.R(audioPlayer2.u());
        if (this.f52200a.t() != null) {
            t1 unused = k.d(o0.a(y0.a()), (CoroutineContext) null, (CoroutineStart) null, new AudioPlayer$initPlayer$1$onPrepare$1(this.f52200a, (Continuation<? super AudioPlayer$initPlayer$1$onPrepare$1>) null), 3, (Object) null);
            g v12 = this.f52200a.v();
            if (v12 != null) {
                v12.play();
                return;
            }
            return;
        }
        g v13 = this.f52200a.v();
        if (v13 != null) {
            v13.play();
        }
    }

    public void onProgress(long j11, e eVar) {
        f.a.y(this, j11, eVar);
        this.f52200a.M(j11, eVar);
    }

    public void onRenderFirstFrame() {
        f.a.A(this);
        a r11 = this.f52200a.r();
        if (r11 != null) {
            r11.g();
        }
    }

    public void onSetDataSource() {
        f.a.B(this);
    }

    public void onTracksAudioBitrateChange(int i11) {
        f.a.C(this, i11);
    }

    public void onTracksChange(c cVar) {
        f.a.D(this, cVar);
    }

    public void onTracksVideoBitrateChange(int i11) {
        f.a.E(this, i11);
    }

    public void onVideoPause(e eVar) {
        f.a.F(this, eVar);
        this.f52200a.E(eVar);
        a.C0299a.f(a.f27369a, "player", "AudioPlayer --> initPlayer --> onStateChanged 4 ...", false, 4, (Object) null);
    }

    public void onVideoSizeChanged(int i11, int i12) {
        f.a.H(this, i11, i12);
        a.C0299a.f(a.f27369a, "audio_log", "AudioPlayer --> initPlayer --> onVideoSizeChanged ...", false, 4, (Object) null);
    }

    public void onVideoStart(e eVar) {
        f.a.I(this, eVar);
        this.f52200a.F(eVar);
        a.C0299a.f(a.f27369a, "player", "onStateChanged 3 ...", false, 4, (Object) null);
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
    }
}
