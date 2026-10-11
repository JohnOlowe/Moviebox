package com.transsion.postdetail.ui.fragment;

import android.support.v4.media.session.PlaybackStateCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.v;
import ao.e;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.g;
import com.transsion.postdetail.layer.listener.LayerFlag;
import com.transsion.postdetail.layer.local.c0;
import com.transsion.postdetail.util.t;
import com.transsion.room.api.IAudioApi;
import com.transsion.subtitle.VideoSubtitleControl;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import mo.c;
import mo.d;
import nh.m;

/* compiled from: source */
public final class LocalVideoDetailFragment$playerListener$1 implements f {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ LocalVideoDetailFragment f58428a;

    LocalVideoDetailFragment$playerListener$1(LocalVideoDetailFragment localVideoDetailFragment) {
        this.f58428a = localVideoDetailFragment;
    }

    /* access modifiers changed from: private */
    public static final Unit c(LocalVideoDetailFragment localVideoDetailFragment) {
        g Y0 = localVideoDetailFragment.f58386b;
        if (Y0 != null) {
            Y0.play();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit d(LocalVideoDetailFragment localVideoDetailFragment) {
        localVideoDetailFragment.j2().h(LayerFlag.PLAYER_FOREGROUND, Boolean.FALSE);
        g Y0 = localVideoDetailFragment.f58386b;
        if (Y0 != null) {
            Y0.play();
        }
        return Unit.f74408a;
    }

    public void canNonSubscriberPlay(boolean z10, int i11, int i12, d dVar) {
        f.a.a(this, z10, i11, i12, dVar);
    }

    public void initPlayer() {
        f.a.b(this);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e eVar) {
        c0 W0 = this.f58428a.f58390d;
        if (W0 != null) {
            W0.z(true);
        }
    }

    public void onBufferedPosition(long j11, e eVar) {
        f.a.d(this, j11, eVar);
    }

    public void onCompletion(e eVar) {
        c0 W0 = this.f58428a.f58390d;
        if (W0 != null) {
            W0.i();
        }
        a.C0299a.f(a.f27369a, this.f58428a.f58384a, "onCompletion", false, 4, (Object) null);
        this.f58428a.e3();
        this.f58428a.S.o2();
    }

    public void onFocusChange(boolean z10) {
        f.a.g(this, z10);
    }

    public void onIsPlayingChanged(boolean z10) {
        a.C0299a aVar = a.f27369a;
        String e12 = this.f58428a.f58384a;
        a.C0299a.f(aVar, e12, "onIsPlayingChanged：" + z10, false, 4, (Object) null);
        VideoSubtitleControl c12 = this.f58428a.N;
        if (c12 != null) {
            c12.d0(z10);
        }
    }

    public void onLoadingBegin(e eVar) {
        c0 W0 = this.f58428a.f58390d;
        if (W0 != null) {
            W0.j();
        }
        a.C0299a.f(a.f27369a, this.f58428a.f58384a, "onLoadingBegin", false, 4, (Object) null);
        this.f58428a.j2().g(LayerFlag.LOADING_BEGIN, Boolean.FALSE);
        if (this.f58428a.f58406m) {
            this.f58428a.a2();
        }
    }

    public void onLoadingEnd(e eVar) {
        c0 W0 = this.f58428a.f58390d;
        if (W0 != null) {
            W0.k();
        }
        a.C0299a.f(a.f27369a, this.f58428a.f58384a, "onLoadingEnd", false, 4, (Object) null);
        this.f58428a.getHandler().removeCallbacksAndMessages((Object) null);
        this.f58428a.j2().g(LayerFlag.LOADING_END, Boolean.FALSE);
    }

    public void onLoadingProgress(int i11, float f11, e eVar) {
        f.a.m(this, i11, f11, eVar);
    }

    public void onLoopingStart() {
        a.C0299a.f(a.f27369a, this.f58428a.f58384a, "onLoopingStart", false, 4, (Object) null);
        this.f58428a.j2().g(LayerFlag.LOOPING_START, new Object[0]);
    }

    public void onMediaItemTransition(String str) {
        f.a.p(this, str);
    }

    public void onPlayError(PlayError playError, e eVar) {
        String str;
        boolean z10;
        PlayError playError2 = playError;
        Intrinsics.h(playError2, "errorInfo");
        this.f58428a.u3();
        this.f58428a.T = playError2;
        c0 W0 = this.f58428a.f58390d;
        if (W0 != null) {
            W0.m(playError2);
        }
        a.C0299a aVar = a.f27369a;
        Integer errorCode = playError.getErrorCode();
        String errorMessage = playError.getErrorMessage();
        long Z0 = this.f58428a.f58415v;
        if (eVar != null) {
            str = eVar.k();
        } else {
            str = null;
        }
        aVar.i("long_video_play", "onPlayError()  errorCode:" + errorCode + " errorMessage:" + errorMessage + "  playProgress = " + Z0 + " url:" + str + " --> 长播放失败了", true);
        this.f58428a.j2().g(LayerFlag.PLAY_ERROR, playError2);
        LocalVideoDetailFragment localVideoDetailFragment = this.f58428a;
        Integer errorCode2 = playError.getErrorCode();
        if (errorCode2 != null && errorCode2.intValue() == 537067524) {
            z10 = true;
        } else {
            z10 = false;
        }
        localVideoDetailFragment.H = z10;
        long j11 = 0;
        if (this.f58428a.f58415v > 0) {
            LocalVideoDetailFragment localVideoDetailFragment2 = this.f58428a;
            LocalVideoDetailFragment.w3(localVideoDetailFragment2, localVideoDetailFragment2.f58411r, this.f58428a.f58415v, false, 4, (Object) null);
        }
        if (!m.f34545a.e()) {
            a.C0299a.f(aVar, this.f58428a.f58384a, "onPlayError， not net----", false, 4, (Object) null);
            DownloadBean Q0 = this.f58428a.f58411r;
            if (Q0 != null) {
                j11 = Q0.getProgress();
            }
            if (j11 > PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED) {
                this.f58428a.j2().g(LayerFlag.LOADING_END, new Object[0]);
                this.f58428a.j2().h(LayerFlag.NETWORK_CHANGE, Boolean.FALSE);
            }
        } else if (!this.f58428a.H) {
            aVar.x("long_video_play", "video error，reload~~ from onPlayError", true);
            LocalVideoDetailFragment.s3(this.f58428a, false, 1, (Object) null);
        }
    }

    public void onPlayerRelease(e eVar) {
        f.a.t(this, eVar);
    }

    public void onPlayerReset() {
        a.C0299a.f(a.f27369a, this.f58428a.f58384a, "onPlayerReset", false, 4, (Object) null);
        this.f58428a.j2().g(LayerFlag.PLAYER_RESET, new Object[0]);
        this.f58428a.S.q2();
    }

    public void onPrepare(e eVar) {
        Integer num;
        this.f58428a.u3();
        this.f58428a.H = false;
        this.f58428a.f58408o = true;
        a.C0299a aVar = a.f27369a;
        String e12 = this.f58428a.f58384a;
        DownloadBean Q0 = this.f58428a.f58411r;
        if (Q0 != null) {
            num = Integer.valueOf(Q0.getEpse());
        } else {
            num = null;
        }
        a.C0299a.f(aVar, e12, "onPrepare, epse = " + num, false, 4, (Object) null);
        if (this.f58428a.f58411r == null) {
            t1 unused = k.d(v.a(this.f58428a), y0.b(), (CoroutineStart) null, new LocalVideoDetailFragment$playerListener$1$onPrepare$1(this.f58428a, (Continuation<? super LocalVideoDetailFragment$playerListener$1$onPrepare$1>) null), 2, (Object) null);
        } else {
            t1 unused2 = k.d(v.a(this.f58428a), y0.c(), (CoroutineStart) null, new LocalVideoDetailFragment$playerListener$1$onPrepare$2(this.f58428a, (Continuation<? super LocalVideoDetailFragment$playerListener$1$onPrepare$2>) null), 2, (Object) null);
        }
    }

    public void onProgress(long j11, e eVar) {
        c0 W0 = this.f58428a.f58390d;
        if (W0 != null) {
            W0.n(j11);
        }
        this.f58428a.f58415v = j11;
        this.f58428a.j2().g(LayerFlag.PROGRESS, Long.valueOf(j11));
        this.f58428a.S.N(j11, new s0(this.f58428a));
    }

    public void onRenderFirstFrame() {
        c0 W0 = this.f58428a.f58390d;
        if (W0 != null) {
            W0.o();
        }
        a.C0299a.f(a.f27369a, this.f58428a.f58384a, "onRenderFirstFrame", false, 4, (Object) null);
        this.f58428a.j2().g(LayerFlag.RENDER_FIRST_FRAME, new Object[0]);
        g Y0 = this.f58428a.f58386b;
        if (Y0 != null) {
            Y0.pause();
        }
        this.f58428a.S.S1(new t0(this.f58428a));
    }

    public void onSetDataSource() {
        f.a.B(this);
    }

    public void onTracksAudioBitrateChange(int i11) {
        f.a.C(this, i11);
        c0 W0 = this.f58428a.f58390d;
        if (W0 != null) {
            W0.u(i11);
        }
    }

    public void onTracksChange(c cVar) {
        f.a.D(this, cVar);
    }

    public void onTracksVideoBitrateChange(int i11) {
        f.a.E(this, i11);
        c0 W0 = this.f58428a.f58390d;
        if (W0 != null) {
            W0.v(i11);
        }
    }

    public void onVideoPause(e eVar) {
        this.f58428a.D3(true);
        c0 W0 = this.f58428a.f58390d;
        if (W0 != null) {
            W0.w();
        }
        a.C0299a.f(a.f27369a, this.f58428a.f58384a, "onVideoPause", false, 4, (Object) null);
        FragmentActivity activity = this.f58428a.getActivity();
        if (activity != null) {
            t.f59067a.b(activity, false);
        }
        this.f58428a.j2().g(LayerFlag.VIDEO_PAUSE, new Object[0]);
    }

    public void onVideoSizeChanged(int i11, int i12) {
        this.f58428a.f58418y = i11;
        this.f58428a.f58419z = i12;
        a.C0299a aVar = a.f27369a;
        a.C0299a.f(aVar, this.f58428a.f58384a, "onVideoSizeChanged", false, 4, (Object) null);
        String e12 = this.f58428a.f58384a;
        a.C0299a.f(aVar, e12, "onVideoSizeChanged width:" + i11 + ",height:" + i12, false, 4, (Object) null);
        this.f58428a.j2().g(LayerFlag.VIDEO_SIZE_CHANGED, Integer.valueOf(i11), Integer.valueOf(i12));
    }

    public void onVideoStart(e eVar) {
        this.f58428a.u3();
        this.f58428a.D3(false);
        c0 W0 = this.f58428a.f58390d;
        if (W0 != null) {
            W0.x();
        }
        a.C0299a.f(a.f27369a, this.f58428a.f58384a, "onVideoStart", false, 4, (Object) null);
        this.f58428a.f58413t.removeCallbacks(this.f58428a.f58401i0);
        this.f58428a.j2().g(LayerFlag.VIDEO_START, new Object[0]);
        this.f58428a.j2().g(LayerFlag.LOADING_END, new Object[0]);
        IAudioApi O0 = this.f58428a.e2();
        if (O0 != null) {
            O0.pause();
        }
        this.f58428a.I3();
        this.f58428a.S.s2();
    }

    public void setOnSeekCompleteListener() {
        f.a.K(this);
    }
}
