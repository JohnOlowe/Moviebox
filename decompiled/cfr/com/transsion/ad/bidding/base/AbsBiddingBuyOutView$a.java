/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.base;

import ao.e;
import com.transsion.ad.bidding.base.AbsBiddingBuyOutView;
import com.transsion.player.orplayer.PlayError;
import com.transsion.player.orplayer.f;
import com.transsion.player.orplayer.f$a;
import com.transsion.player.orplayer.g;
import kotlin.jvm.internal.Intrinsics;
import mo.c;
import mo.d;

public final class AbsBiddingBuyOutView$a
implements f {
    final /* synthetic */ AbsBiddingBuyOutView a;
    final /* synthetic */ g b;

    AbsBiddingBuyOutView$a(AbsBiddingBuyOutView absBiddingBuyOutView, g g9) {
        this.a = absBiddingBuyOutView;
        this.b = g9;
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

    public void onPlayError(PlayError object, e object2) {
        Intrinsics.h(object, "errorInfo");
        f$a.q(this, (PlayError)object, (e)object2);
        object2 = this.a;
        object = ((PlayError)object).getErrorMessage();
        ((AbsBiddingBuyOutView)object2).f((String)object);
    }

    public void onPlayerRelease(e e9) {
        f$a.t(this, e9);
    }

    public void onPlayerReset() {
        f$a.v(this);
    }

    public void onPrepare(e e9) {
        f$a.w(this, e9);
        this.b.play();
    }

    public void onProgress(long l8, e e9) {
        f$a.y(this, l8, e9);
    }

    public void onRenderFirstFrame() {
        f$a.A(this);
        AbsBiddingBuyOutView.access$isAdMaterialShow$p(this.a).set(true);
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
    }

    public void setOnSeekCompleteListener() {
        f$a.K(this);
    }
}

