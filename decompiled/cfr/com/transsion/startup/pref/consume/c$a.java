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

public final class c$a
implements ViewTreeObserver.OnPreDrawListener {
    final /* synthetic */ View a;

    c$a(View view) {
        this.a = view;
    }

    public boolean onPreDraw() {
        Object object = this.a;
        if (object != null && (object = ((View)object).getViewTreeObserver()) != null) {
            ((ViewTreeObserver)object).removeOnPreDrawListener(this);
        }
        object = c.a;
        c.f(SystemClock.elapsedRealtime());
        long l8 = c.a();
        long l9 = c.b();
        l8 -= l9;
        l9 = c.a.h();
        long l10 = l8 - l9;
        a$a a$a = lg.a.a;
        int n8 = 4;
        Object object2 = a$a;
        a$a.l(a$a, "AppStartup", "\ud83d\ude80 [Phase 3] MainActivity TTID:", false, n8, null);
        object2 = new StringBuilder();
        ((StringBuilder)object2).append("   \u251c\u2500 \u603b\u8017\u65f6 (\u542b\u5e7f\u544a\u7b49\u5f85): ");
        ((StringBuilder)object2).append(l8);
        object = "ms";
        ((StringBuilder)object2).append((String)object);
        String string2 = ((StringBuilder)object2).toString();
        object2 = a$a;
        a$a.l(a$a, "AppStartup", string2, false, n8, null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("   \u251c\u2500 \u5e7f\u544a\u7b49\u5f85\u65f6\u957f: ");
        stringBuilder.append(l9);
        stringBuilder.append((String)object);
        string2 = stringBuilder.toString();
        a$a.l(a$a, "AppStartup", string2, false, n8, null);
        stringBuilder = new StringBuilder();
        stringBuilder.append("   \u2514\u2500 \u771f\u5b9e\u542f\u52a8\u65f6\u95f4 (TTID): ");
        stringBuilder.append(l10);
        stringBuilder.append((String)object);
        string2 = stringBuilder.toString();
        a$a.l(a$a, "AppStartup", string2, false, n8, null);
        boolean bl = true;
        c.d(bl);
        return bl;
    }
}

