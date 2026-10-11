/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.view.View;
import com.transsion.player.longvideo.intercept.PlaybackInterceptAdView;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.d;
import com.transsion.player.longvideo.intercept.d$a;
import com.transsion.player.longvideo.intercept.z;
import go.b;
import lg.a;
import lg.a$a;

public final class PlaybackInterceptionManager$b
implements d {
    final /* synthetic */ PlaybackInterceptionManager a;
    final /* synthetic */ PlaybackInterceptAdView b;
    final /* synthetic */ d c;

    PlaybackInterceptionManager$b(PlaybackInterceptionManager playbackInterceptionManager, PlaybackInterceptAdView playbackInterceptAdView, d d9) {
        this.a = playbackInterceptionManager;
        this.b = playbackInterceptAdView;
        this.c = d9;
    }

    public static /* synthetic */ void g(PlaybackInterceptAdView playbackInterceptAdView, d d9) {
        PlaybackInterceptionManager$b.h(playbackInterceptAdView, d9);
    }

    private static final void h(PlaybackInterceptAdView playbackInterceptAdView, d d9) {
        playbackInterceptAdView.destroy();
        if (d9 != null) {
            d9.onComplete();
        }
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
        ((StringBuilder)object3).append(" --> handlePause() --> \u6682\u505c\u5e7f\u544a\u5c55\u793a\u7ed3\u675f");
        object3 = ((StringBuilder)object3).toString();
        a$a.f((a$a)object, "premium_p", (String)object3, false, 4, null);
        object = this.b;
        object2 = this.c;
        object3 = new z((PlaybackInterceptAdView)object, (d)object2);
        ((View)object).postDelayed((Runnable)object3, 200L);
    }
}

