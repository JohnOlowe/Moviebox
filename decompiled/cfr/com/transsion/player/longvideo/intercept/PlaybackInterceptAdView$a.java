/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.os.CountDownTimer;
import android.view.ViewGroup;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView;
import com.transsion.postdetail.ui.view.AdCountDownView;
import kotlin.jvm.internal.Ref$IntRef;
import lg.a;
import lg.a$a;

public final class PlaybackInterceptAdView$a
extends CountDownTimer {
    final /* synthetic */ PlaybackInterceptAdView a;
    final /* synthetic */ Ref$IntRef b;

    PlaybackInterceptAdView$a(PlaybackInterceptAdView playbackInterceptAdView, Ref$IntRef ref$IntRef, long l8) {
        this.a = playbackInterceptAdView;
        this.b = ref$IntRef;
        super(l8, 1000L);
    }

    public void onFinish() {
        PlaybackInterceptAdView.access$setRemainCountdownTime$p(this.a, 0);
        PlaybackInterceptAdView.access$destroyAdShowCountdownTimer(this.a);
        a$a.f(lg.a.a, "premium_p", "StartInterceptView --> adShowCountDown() --> \u5e7f\u544a\u5c55\u793a\u7ed3\u675f\uff0c\u5173\u95ed\u542f\u64ad\u5e7f\u544a", false, 4, null);
        PlaybackInterceptAdView.access$onComplete(this.a);
    }

    public void onTick(long l8) {
        int n8;
        ViewGroup viewGroup = this.a;
        Ref$IntRef ref$IntRef = this.b;
        int n9 = ref$IntRef.element;
        ref$IntRef.element = n8 = n9 + -1;
        PlaybackInterceptAdView.access$setRemainCountdownTime$p((PlaybackInterceptAdView)viewGroup, n9);
        viewGroup = this.a.getBinding().c;
        int n10 = PlaybackInterceptAdView.access$getRemainCountdownTime$p(this.a);
        ((AdCountDownView)viewGroup).refreshCountDown(n10);
    }
}

