/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.test;

import ao.e;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import com.transsion.postdetail.test.TestActivity;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;
import mo.c;
import mo.d;
import qn.a;

public final class TestActivity$a
implements f {
    final /* synthetic */ TestActivity a;

    TestActivity$a(TestActivity testActivity) {
        this.a = testActivity;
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
        f$a.e(this, (e)object);
        object = TestActivity.T(this.a);
        if (object != null) {
            ((a)object).q();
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
        a$a a$a = lg.a.a;
        String string2 = TestActivity.U(this.a);
        Intrinsics.g(string2, "access$getTAG$p(...)");
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("percent=");
        stringBuilder.append(n8);
        String string3 = stringBuilder.toString();
        a$a.f(a$a, string2, string3, false, 4, null);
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

    public void onProgress(long l8, e object) {
        f$a.y(this, l8, (e)object);
        a$a a$a = lg.a.a;
        String string2 = TestActivity.U(this.a);
        Intrinsics.g(string2, "access$getTAG$p(...)");
        object = new StringBuilder();
        ((StringBuilder)object).append("process=");
        ((StringBuilder)object).append(l8);
        String string3 = ((StringBuilder)object).toString();
        a$a.f(a$a, string2, string3, false, 4, null);
    }

    public void onRenderFirstFrame() {
        Object object = lg.a.a;
        String string2 = TestActivity.U(this.a);
        Intrinsics.g(string2, "access$getTAG$p(...)");
        int n8 = 4;
        String string3 = "onRenderFirstFrame";
        a$a.f((a$a)object, string2, string3, false, n8, null);
        object = TestActivity.T(this.a);
        if (object != null) {
            ((a)object).p();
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
    }

    public void onVideoSizeChanged(int n8, int n9) {
        f$a.H(this, n8, n9);
    }

    public void onVideoStart(e e9) {
        f$a.I(this, e9);
        a$a a$a = lg.a.a;
        String string2 = TestActivity.U(this.a);
        Intrinsics.g(string2, "access$getTAG$p(...)");
        a$a.f(a$a, string2, "onVideoStart", false, 4, null);
    }

    public void setOnSeekCompleteListener() {
        f$a.K(this);
    }
}

