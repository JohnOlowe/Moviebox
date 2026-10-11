/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.fragment;

import androidx.fragment.app.Fragment;
import ao.e;
import com.transsion.home.tv.fragment.TvLiveDetailFragment;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import kotlin.jvm.internal.Intrinsics;
import mo.c;
import mo.d;
import nh.m;
import pl.a;

public final class TvLiveDetailFragment$d
implements f {
    final /* synthetic */ TvLiveDetailFragment a;

    TvLiveDetailFragment$d(TvLiveDetailFragment tvLiveDetailFragment) {
        this.a = tvLiveDetailFragment;
    }

    public void canNonSubscriberPlay(boolean bl, int n8, int n9, d d9) {
        f$a.a(this, bl, n8, n9, d9);
    }

    public void initPlayer() {
        f$a.b(this);
    }

    public void onAliyunDecodeErrorChangeSoftwareDecoder(e e9) {
        f$a.c(this, e9);
    }

    public void onBufferedPosition(long l8, e e9) {
        f$a.d(this, l8, e9);
    }

    public void onCompletion(e object) {
        object = this.a;
        boolean bl = ((Fragment)object).isAdded();
        if (!bl) {
            return;
        }
        TvLiveDetailFragment.I0(this.a, false);
        TvLiveDetailFragment.L0(this.a, false);
        TvLiveDetailFragment.J0(this.a, false);
    }

    public void onFocusChange(boolean bl) {
        f$a.g(this, bl);
    }

    public void onIsPlayingChanged(boolean bl) {
        f$a.h(this, bl);
    }

    public void onLoadingBegin(e object) {
        object = this.a;
        boolean bl = ((Fragment)object).isAdded();
        if (!bl) {
            return;
        }
        TvLiveDetailFragment.I0(this.a, false);
        TvLiveDetailFragment.G0(this.a);
        object = this.a;
        boolean bl2 = true;
        TvLiveDetailFragment.L0((TvLiveDetailFragment)object, bl2);
        TvLiveDetailFragment.J0(this.a, false);
        object = TvLiveDetailFragment.E0(this.a);
        if (object != null) {
            ((a)object).c();
        }
    }

    public void onLoadingEnd(e object) {
        object = this.a;
        boolean bl = ((Fragment)object).isAdded();
        if (!bl) {
            return;
        }
        TvLiveDetailFragment.G0(this.a);
        TvLiveDetailFragment.L0(this.a, false);
        object = TvLiveDetailFragment.E0(this.a);
        if (object != null) {
            ((a)object).d();
        }
    }

    public void onLoadingProgress(int n8, float f9, e e9) {
        f$a.m(this, n8, f9, e9);
    }

    public void onLoopingStart() {
        f$a.o(this);
    }

    public void onMediaItemTransition(String string2) {
        f$a.p(this, string2);
    }

    public void onPlayError(PlayError playError, e object) {
        Intrinsics.h(playError, "errorInfo");
        object = this.a;
        boolean bl = ((Fragment)object).isAdded();
        if (!bl) {
            return;
        }
        TvLiveDetailFragment.I0(this.a, false);
        TvLiveDetailFragment.L0(this.a, false);
        TvLiveDetailFragment.J0(this.a, false);
        object = this.a;
        m m8 = m.a;
        boolean bl2 = m8.e() ^ true;
        TvLiveDetailFragment.K0((TvLiveDetailFragment)object, bl2);
        object = TvLiveDetailFragment.E0(this.a);
        if (object != null) {
            ((a)object).e(playError);
        }
    }

    public void onPlayerRelease(e e9) {
        f$a.t(this, e9);
    }

    public void onPlayerReset() {
        f$a.v(this);
    }

    public void onPrepare(e e9) {
        f$a.w(this, e9);
    }

    public void onProgress(long l8, e e9) {
        f$a.y(this, l8, e9);
    }

    public void onRenderFirstFrame() {
        Object object = this.a;
        boolean bl = ((Fragment)object).isAdded();
        if (!bl) {
            return;
        }
        TvLiveDetailFragment.G0(this.a);
        TvLiveDetailFragment.L0(this.a, false);
        object = TvLiveDetailFragment.E0(this.a);
        if (object != null) {
            ((a)object).g();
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

    public void onVideoPause(e object) {
        object = this.a;
        boolean bl = ((Fragment)object).isAdded();
        if (!bl) {
            return;
        }
        TvLiveDetailFragment.I0(this.a, false);
        TvLiveDetailFragment.J0(this.a, false);
        object = TvLiveDetailFragment.E0(this.a);
        if (object != null) {
            ((a)object).h();
        }
    }

    public void onVideoSizeChanged(int n8, int n9) {
        f$a.H(this, n8, n9);
    }

    public void onVideoStart(e object) {
        object = this.a;
        boolean bl = ((Fragment)object).isAdded();
        if (!bl) {
            return;
        }
        TvLiveDetailFragment.I0(this.a, true);
        TvLiveDetailFragment.G0(this.a);
        TvLiveDetailFragment.L0(this.a, false);
        object = this.a;
        boolean bl2 = TvLiveDetailFragment.H0((TvLiveDetailFragment)object);
        TvLiveDetailFragment.J0((TvLiveDetailFragment)object, bl2);
        object = TvLiveDetailFragment.E0(this.a);
        if (object != null) {
            ((a)object).i();
        }
    }

    public void setOnSeekCompleteListener() {
        f$a.K(this);
    }
}

