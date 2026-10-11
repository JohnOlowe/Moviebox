/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.intercept;

import android.widget.TextView;
import com.transsion.player.longvideo.intercept.PlaybackInterceptionManager;
import com.transsion.player.longvideo.intercept.PlaybackPremiumTipView;
import com.transsion.player.longvideo.intercept.d;
import com.transsion.player.longvideo.intercept.d$a;
import go.a;
import go.b;
import ho.j;
import lg.a$a;

public final class PlaybackInterceptionManager$d
implements d {
    final /* synthetic */ PlaybackInterceptionManager a;
    final /* synthetic */ j b;
    final /* synthetic */ a c;

    PlaybackInterceptionManager$d(PlaybackInterceptionManager playbackInterceptionManager, j j8, a a9) {
        this.a = playbackInterceptionManager;
        this.b = j8;
        this.c = a9;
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
        PlaybackInterceptionManager.t(this.a, true);
    }

    public void e() {
        d$a.g(this);
        Object object = lg.a.a;
        Object object2 = PlaybackInterceptionManager.p(this.a);
        CharSequence charSequence = new StringBuilder();
        charSequence.append((String)object2);
        charSequence.append(" --> onProgress() --> \u5f00\u542f\u5206\u8fa8\u7387\u964d\u7ea7 --> \u9700\u8981\u5224\u65ad\u662f\u5426\u6709\u4f4e\u5206\u8fa8\u7387");
        charSequence = charSequence.toString();
        int n8 = 4;
        a$a.f((a$a)object, "premium_p", (String)charSequence, false, n8, null);
        object = this.b.o;
        object2 = this.c;
        charSequence = PlaybackInterceptionManager.r(this.a);
        PlaybackInterceptionManager playbackInterceptionManager = this.a;
        TextView textView = this.b.j.g;
        ((PlaybackPremiumTipView)object).setPreviewingEnded((a)object2, (String)charSequence, playbackInterceptionManager, textView);
        object = PlaybackInterceptionManager.o(this.a);
        if (object != null) {
            object.e();
        }
    }

    public void f() {
        d$a.f(this);
    }

    public void onComplete() {
        d$a.c(this);
    }
}

