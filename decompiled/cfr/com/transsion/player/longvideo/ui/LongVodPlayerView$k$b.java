/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import com.transsion.player.longvideo.intercept.d;
import com.transsion.player.longvideo.intercept.d$a;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import go.b;
import lg.a;
import lg.a$a;

public final class LongVodPlayerView$k$b
implements d {
    final /* synthetic */ LongVodPlayerView a;

    LongVodPlayerView$k$b(LongVodPlayerView longVodPlayerView) {
        this.a = longVodPlayerView;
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
    }

    public void onComplete() {
        d$a.c(this);
        a$a.f(lg.a.a, "premium_p", "StartInterceptAdManager --> \u542f\u64ad\u903b\u8f91\u5904\u7406\u5b8c\u6bd5\uff0c\u7ee7\u7eed\u64ad\u653e", false, 4, null);
        LongVodPlayerView.access$onPrepare2PlayVideo(this.a);
    }
}

