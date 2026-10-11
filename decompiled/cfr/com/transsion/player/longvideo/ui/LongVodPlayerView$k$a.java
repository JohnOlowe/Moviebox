/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import com.transsion.player.longvideo.constants.LongVodPageType;
import com.transsion.player.longvideo.intercept.d;
import com.transsion.player.longvideo.intercept.d$a;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import go.b;

public final class LongVodPlayerView$k$a
implements d {
    final /* synthetic */ LongVodPlayerView a;

    LongVodPlayerView$k$a(LongVodPlayerView longVodPlayerView) {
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
        LongVodPageType longVodPageType;
        d$a.c(this);
        Object object = LongVodPlayerView.access$getPlayerCallback$p(this.a);
        if (object != null) {
            object.onCompletion();
        }
        if ((object = LongVodPlayerView.access$getPageType$p(this.a)) == (longVodPageType = LongVodPageType.TRAILER)) {
            LongVodPlayerView.access$showCoverBg(this.a);
            object = this.a;
            ((LongVodPlayerView)object).showReplay();
        }
    }
}

