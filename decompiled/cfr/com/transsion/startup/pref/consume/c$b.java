/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.startup.pref.consume;

import android.os.SystemClock;
import android.view.View;
import android.view.ViewTreeObserver;
import com.transsion.startup.pref.consume.c;
import lg.a;
import lg.a$a;

public final class c$b
implements ViewTreeObserver.OnPreDrawListener {
    final /* synthetic */ View a;

    c$b(View view) {
        this.a = view;
    }

    public boolean onPreDraw() {
        Object object = this.a;
        if (object != null && (object = ((View)object).getViewTreeObserver()) != null) {
            ((ViewTreeObserver)object).removeOnPreDrawListener(this);
        }
        object = c.a;
        c.g(SystemClock.elapsedRealtime());
        long l8 = c.c();
        long l9 = c.b();
        a$a a$a = lg.a.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\ud83d\ude80 [Phase 1] Splash TTID: ");
        stringBuilder.append(l8 -= l9);
        stringBuilder.append("ms (\u8fdb\u7a0b\u542f\u52a8 \u2192 Splash\u9996\u5e27)");
        String string2 = stringBuilder.toString();
        a$a.l(a$a, "AppStartup", string2, false, 4, null);
        boolean bl = true;
        c.e(bl);
        return bl;
    }
}

