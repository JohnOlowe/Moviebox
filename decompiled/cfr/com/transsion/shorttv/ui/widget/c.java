/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.widget;

import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.os.StatFs;
import android.view.View;
import com.transsion.shorttv.ui.widget.a;
import com.transsion.shorttv.ui.widget.b;
import com.transsion.shorttv.ui.widget.c$a;
import com.transsion.shorttv.ui.widget.c$b;
import com.transsion.shorttv.utils.h;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import lg.a$a;

public final class c {
    public static final c$a f;
    private final View a;
    private final c$b b;
    private final Handler c;
    private final Runnable d;
    private final Runnable e;

    static {
        c$a c$a;
        f = c$a = new c$a(null);
    }

    public c(View object, c$b object2) {
        Intrinsics.h(object, "bubbleView");
        Intrinsics.h(object2, "conditionProvider");
        this.a = object;
        this.b = object2;
        object2 = Looper.getMainLooper();
        this.c = object = new Handler((Looper)object2);
        this.d = object = new a(this);
        this.e = object = new b(this);
    }

    public static /* synthetic */ void a(c c9) {
        com.transsion.shorttv.ui.widget.c.g(c9);
    }

    public static /* synthetic */ void b(c c9) {
        com.transsion.shorttv.ui.widget.c.k(c9);
    }

    private final long e() {
        Object object = Environment.getDataDirectory();
        object = ((File)object).getPath();
        StatFs statFs = new StatFs((String)object);
        long l8 = statFs.getAvailableBlocksLong();
        try {
            long l9 = statFs.getBlockSizeLong();
            l8 *= l9;
        }
        catch (Exception exception) {
            object = lg.a.a;
            String string2 = exception.getMessage();
            CharSequence charSequence = new StringBuilder();
            charSequence.append("getAvailableStorageBytes error: ");
            charSequence.append(string2);
            String string3 = charSequence.toString();
            int n8 = 4;
            charSequence = "DownloadGuideBubble";
            a$a.l((a$a)object, (String)charSequence, string3, false, n8, null);
            l8 = 0L;
        }
        return l8;
    }

    private static final void g(c c9) {
        c9.f();
    }

    private final void j() {
        this.b.d();
        a$a.f(lg.a.a, "DownloadGuideBubble", "showBubble: UI restored, showing bubble", false, 4, null);
        yr.b.e(this.a);
        Handler handler = this.c;
        Runnable runnable2 = this.e;
        handler.removeCallbacks(runnable2);
        handler = this.c;
        runnable2 = this.e;
        handler.postDelayed(runnable2, 6000L);
    }

    private static final void k(c c9) {
        c9.l();
    }

    private final void l() {
        long l8;
        a$a a$a = lg.a.a;
        int n8 = 4;
        Object object = "DownloadGuideBubble";
        CharSequence charSequence = "tryShowBubble: checking conditions...";
        Object object2 = a$a;
        a$a.f(a$a, (String)object, (String)charSequence, false, n8, null);
        object2 = this.b;
        boolean bl = object2.c();
        if (!bl) {
            object2 = a$a;
            a$a.f(a$a, "DownloadGuideBubble", "tryShowBubble: SKIP - not buffering", false, 4, null);
            return;
        }
        h h9 = h.a;
        bl = h9.c();
        if (!bl) {
            object2 = a$a;
            a$a.f(a$a, "DownloadGuideBubble", "tryShowBubble: SKIP - fatigue control (shown within 3 days)", false, 4, null);
            return;
        }
        long l9 = this.e();
        long l10 = l9 - (l8 = 524288000L);
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 < 0) {
            l8 = 1024;
            l9 = l9 / l8 / l8;
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append("tryShowBubble: SKIP - storage insufficient (");
            ((StringBuilder)charSequence).append(l9);
            ((StringBuilder)charSequence).append("MB < 500MB)");
            charSequence = ((StringBuilder)charSequence).toString();
            object2 = a$a;
            a$a.f(a$a, "DownloadGuideBubble", (String)charSequence, false, 4, null);
            return;
        }
        object2 = this.b.b();
        object = this.b.a();
        object = object != null ? object.g((String)object2) : null;
        if (object != null) {
            object = new StringBuilder();
            ((StringBuilder)object).append("tryShowBubble: SKIP - video already in download list (resourceId=");
            ((StringBuilder)object).append((String)object2);
            ((StringBuilder)object).append(")");
            charSequence = ((StringBuilder)object).toString();
            object2 = a$a;
            a$a.f(a$a, "DownloadGuideBubble", (String)charSequence, false, 4, null);
            return;
        }
        object2 = a$a;
        a$a.f(a$a, "DownloadGuideBubble", "tryShowBubble: ALL conditions met, showing bubble!", false, 4, null);
        h9.f();
        this.j();
    }

    public final void c() {
        this.c.removeCallbacksAndMessages(null);
        a$a.f(lg.a.a, "DownloadGuideBubble", "destroy: all callbacks cleared", false, 4, null);
    }

    public final void d() {
        Handler handler = this.c;
        Runnable runnable2 = this.d;
        handler.removeCallbacks(runnable2);
        this.f();
        a$a.f(lg.a.a, "DownloadGuideBubble", "dismiss: timer cancelled + bubble hidden", false, 4, null);
    }

    public final void f() {
        Object object = this.c;
        Object object2 = this.e;
        ((Handler)object).removeCallbacks((Runnable)object2);
        object = this.a;
        int n8 = ((View)object).getVisibility();
        if (n8 == 0) {
            object2 = lg.a.a;
            int n9 = 4;
            String string2 = "DownloadGuideBubble";
            String string3 = "hide: bubble hidden";
            a$a.f((a$a)object2, string2, string3, false, n9, null);
        }
        yr.b.b(this.a);
    }

    public final void h() {
        Handler handler = this.c;
        Runnable runnable2 = this.d;
        handler.removeCallbacks(runnable2);
        a$a.f(lg.a.a, "DownloadGuideBubble", "onBufferingEnd: timer cancelled", false, 4, null);
    }

    public final void i() {
        Handler handler = this.c;
        Runnable runnable2 = this.d;
        handler.removeCallbacks(runnable2);
        handler = this.c;
        runnable2 = this.d;
        handler.postDelayed(runnable2, 5000L);
        a$a.f(lg.a.a, "DownloadGuideBubble", "onBufferingStart: timer started (5000ms)", false, 4, null);
    }
}

