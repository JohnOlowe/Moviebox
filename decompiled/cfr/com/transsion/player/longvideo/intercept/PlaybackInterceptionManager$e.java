/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.view.View;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.PlaybackPremiumTipView;
import com.transsion.player.longvideo.intercept.VideoContentInterceptView;
import com.transsion.player.longvideo.intercept.b0;
import com.transsion.player.longvideo.intercept.d;
import com.transsion.player.longvideo.intercept.d$a;
import go.a;
import go.b;
import ho.j;
import lg.a$a;

public final class PlaybackInterceptionManager$e
implements d {
    final /* synthetic */ PlaybackInterceptionManager a;
    final /* synthetic */ a b;
    final /* synthetic */ PlaybackInterceptAdView c;
    final /* synthetic */ VideoContentInterceptView d;
    final /* synthetic */ d e;

    PlaybackInterceptionManager$e(PlaybackInterceptionManager playbackInterceptionManager, a a9, PlaybackInterceptAdView playbackInterceptAdView, VideoContentInterceptView videoContentInterceptView, d d9) {
        this.a = playbackInterceptionManager;
        this.b = a9;
        this.c = playbackInterceptAdView;
        this.d = videoContentInterceptView;
        this.e = d9;
    }

    public static /* synthetic */ void g(VideoContentInterceptView videoContentInterceptView, PlaybackInterceptAdView playbackInterceptAdView, d d9, PlaybackInterceptionManager playbackInterceptionManager) {
        PlaybackInterceptionManager$e.h(videoContentInterceptView, playbackInterceptAdView, d9, playbackInterceptionManager);
    }

    private static final void h(VideoContentInterceptView videoContentInterceptView, PlaybackInterceptAdView playbackInterceptAdView, d d9, PlaybackInterceptionManager playbackInterceptionManager) {
        int n8 = 8;
        if (videoContentInterceptView != null) {
            videoContentInterceptView.setVisibility(n8);
        }
        playbackInterceptAdView.setVisibility(n8);
        if (d9 != null) {
            d9.onComplete();
        }
        PlaybackInterceptionManager.v(playbackInterceptionManager, false);
    }

    public void a() {
        d$a.d(this);
    }

    public void b() {
        d$a.b(this);
    }

    public b c() {
        return d$a.a(this);
    }

    public void d() {
        d$a.e(this);
    }

    public void e() {
        d$a.g(this);
    }

    public void f() {
        d$a.f(this);
        d d9 = PlaybackInterceptionManager.o(this.a);
        if (d9 != null) {
            d9.f();
        }
    }

    public void onComplete() {
        Object object = lg.a.a;
        Object object2 = PlaybackInterceptionManager.p(this.a);
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(" --> onRenderFirstFrame() --> \u542f\u64ad\u5e7f\u544a\u5c55\u793a\u7ed3\u675f");
        object3 = ((StringBuilder)object3).toString();
        int n8 = 4;
        object2 = "premium_p";
        PlaybackInterceptionManager playbackInterceptionManager = null;
        a$a.f((a$a)object, (String)object2, (String)object3, false, n8, null);
        object = PlaybackInterceptionManager.s(this.a);
        if (object != null && (object = ((j)object).o) != null) {
            object2 = this.b;
            object3 = this.a;
            ((PlaybackPremiumTipView)object).setPreviewing((a)object2, (PlaybackInterceptionManager)object3);
        }
        this.c.destroy();
        object = this.c;
        object2 = this.d;
        object3 = this.e;
        playbackInterceptionManager = this.a;
        b0 b02 = new b0((VideoContentInterceptView)object2, (PlaybackInterceptAdView)object, (d)object3, playbackInterceptionManager);
        ((View)object).postDelayed(b02, 200L);
    }
}

