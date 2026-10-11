/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.fragment;

import ao.e;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import com.transsnet.downloader.fragment.DownloadPanelFragment;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import mo.c;
import mo.d;
import n6.a;

public final class DownloadPanelFragment$b
implements f {
    final /* synthetic */ DownloadPanelFragment a;

    DownloadPanelFragment$b(DownloadPanelFragment downloadPanelFragment) {
        this.a = downloadPanelFragment;
    }

    private final DownloadBean a(String string2) {
        int n8;
        Object object = DownloadPanelFragment.x0(this.a);
        int n9 = 0;
        if (object != null && (object = ((BaseQuickAdapter)object).getData()) != null) {
            n8 = object.size();
        } else {
            n8 = 0;
            object = null;
        }
        while (n9 < n8) {
            String string3;
            Object object2 = DownloadPanelFragment.x0(this.a);
            Intrinsics.e(object2);
            object2 = (a)((BaseQuickAdapter)object2).getData().get(n9);
            boolean bl = object2 instanceof DownloadBean;
            if (bl && (bl = Intrinsics.c(string3 = ((DownloadBean)(object2 = (DownloadBean)object2)).getUrl(), string2))) {
                return object2;
            }
            ++n9;
        }
        return null;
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

    public void onCompletion(e e9) {
        f$a.e(this, e9);
        Object object = e9 != null ? e9.k() : null;
        if (object == null) {
            return;
        }
        object = e9.k();
        if ((object = this.a((String)object)) != null) {
            a$a a$a = lg.a.a;
            String string2 = ((DownloadBean)object).getName();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("---onCompletion, to play, name = ");
            charSequence.append(string2);
            charSequence = charSequence.toString();
            int n8 = 4;
            string2 = "audioPlay";
            a$a.v(a$a, string2, (String)charSequence, false, n8, null);
            int n9 = 6;
            ((DownloadBean)object).setAudioStatus(n9);
            object = ((DownloadBean)object).getAudioListener();
            if (object != null) {
                object.onCompletion(e9);
            }
        }
    }

    public void onFocusChange(boolean bl) {
        f$a.g(this, bl);
    }

    public void onIsPlayingChanged(boolean bl) {
        f$a.h(this, bl);
    }

    public void onLoadingBegin(e e9) {
        f$a.i(this, e9);
    }

    public void onLoadingEnd(e e9) {
        f$a.k(this, e9);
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

    public void onPlayError(PlayError playError, e e9) {
        f$a.q(this, playError, e9);
    }

    public void onPlayerRelease(e e9) {
        f$a.e(this, e9);
        Object object = e9 != null ? e9.k() : null;
        if (object == null) {
            return;
        }
        object = e9.k();
        if ((object = this.a((String)object)) != null) {
            a$a a$a = lg.a.a;
            String string2 = ((DownloadBean)object).getName();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("---onPlayerRelease, top, name = ");
            charSequence.append(string2);
            charSequence = charSequence.toString();
            int n8 = 4;
            string2 = "audioPlay";
            a$a.v(a$a, string2, (String)charSequence, false, n8, null);
            int n9 = 4;
            ((DownloadBean)object).setAudioStatus(n9);
            object = ((DownloadBean)object).getAudioListener();
            if (object != null) {
                object.onVideoPause(e9);
            }
        }
    }

    public void onPlayerReset() {
        f$a.v(this);
    }

    public void onPrepare(e e9) {
        f$a.w(this, e9);
    }

    public void onProgress(long l8, e e9) {
        f$a.y(this, l8, e9);
        Object object = e9 != null ? e9.k() : null;
        if (object == null) {
            return;
        }
        object = e9.k();
        if ((object = this.a((String)object)) != null) {
            int n8 = 3;
            ((DownloadBean)object).setAudioStatus(n8);
            object = ((DownloadBean)object).getAudioListener();
            if (object != null) {
                object.onProgress(l8, e9);
            }
        }
    }

    public void onRenderFirstFrame() {
        f$a.A(this);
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
        Object object = e9 != null ? e9.k() : null;
        if (object == null) {
            return;
        }
        object = e9.k();
        if ((object = this.a((String)object)) != null) {
            a$a a$a = lg.a.a;
            String string2 = ((DownloadBean)object).getName();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("---onVideoPause, to play, name = ");
            charSequence.append(string2);
            charSequence = charSequence.toString();
            int n8 = 4;
            string2 = "audioPlay";
            a$a.f(a$a, string2, (String)charSequence, false, n8, null);
            int n9 = 4;
            ((DownloadBean)object).setAudioStatus(n9);
            object = ((DownloadBean)object).getAudioListener();
            if (object != null) {
                object.onVideoPause(e9);
            }
        }
    }

    public void onVideoSizeChanged(int n8, int n9) {
        f$a.H(this, n8, n9);
    }

    public void onVideoStart(e e9) {
        f$a.I(this, e9);
        Object object = e9 != null ? e9.k() : null;
        if (object == null) {
            return;
        }
        object = e9.k();
        if ((object = this.a((String)object)) != null) {
            a$a a$a = lg.a.a;
            String string2 = ((DownloadBean)object).getName();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("---onVideoStart, to play, name = ");
            charSequence.append(string2);
            charSequence = charSequence.toString();
            int n8 = 4;
            string2 = "audioPlay";
            a$a.f(a$a, string2, (String)charSequence, false, n8, null);
            int n9 = 3;
            ((DownloadBean)object).setAudioStatus(n9);
            object = ((DownloadBean)object).getAudioListener();
            if (object != null) {
                object.onVideoStart(e9);
            }
        }
    }

    public void setOnSeekCompleteListener() {
        f$a.K(this);
    }
}

