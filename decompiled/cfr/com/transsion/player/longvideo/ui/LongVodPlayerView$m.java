/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.longvideo.ui;

import com.transsion.player.longvideo.intercept.d;
import com.transsion.player.longvideo.intercept.d$a;
import com.transsion.player.longvideo.member.q;
import com.transsion.player.longvideo.ui.LongVodPlayerView;
import com.transsion.player.longvideo.ui.dialog.a;
import go.b;
import java.util.List;
import lg.a$a;

public final class LongVodPlayerView$m
implements d {
    final /* synthetic */ LongVodPlayerView a;

    LongVodPlayerView$m(LongVodPlayerView longVodPlayerView) {
        this.a = longVodPlayerView;
    }

    public void a() {
        d$a.d(this);
    }

    public void b() {
        d$a.b(this);
        LongVodPlayerView.backClick$default(this.a, false, false, 3, null);
    }

    public b c() {
        q q8 = q.a;
        List list2 = LongVodPlayerView.access$getResolutionList$p(this.a);
        return q8.b(list2);
    }

    public void d() {
        d$a.e(this);
    }

    public void e() {
        d$a.g(this);
        Object object = q.a;
        Object object2 = LongVodPlayerView.access$getResolutionList$p(this.a);
        b b9 = ((q)object).b((List)object2);
        if (b9 != null) {
            object = this.a;
            a$a a$a = lg.a.a;
            object2 = LongVodPlayerView.access$getClassTag((LongVodPlayerView)object);
            String string2 = b9.d();
            CharSequence charSequence = new StringBuilder();
            charSequence.append((String)object2);
            charSequence.append(" --> onResolutionReduction() --> \u8d44\u6e90\u5185\u5bb9\u62e6\u622a,\u964d\u7ea7\u5206\u8fa8\u7387 --> content = ");
            charSequence.append(string2);
            charSequence = charSequence.toString();
            a$a.f(a$a, "premium_p", (String)charSequence, false, 4, null);
            object = LongVodPlayerView.access$getConfigViewModel((LongVodPlayerView)object);
            string2 = b9.d();
            int n8 = 5;
            a$a = null;
            charSequence = null;
            object2 = b.b(b9, false, string2, null, n8, null);
            ((a)object).c((b)object2);
        }
    }

    public void f() {
        d$a.f(this);
        LongVodPlayerView.access$fullScreenClick(this.a);
    }

    public void onComplete() {
        d$a.c(this);
    }
}

