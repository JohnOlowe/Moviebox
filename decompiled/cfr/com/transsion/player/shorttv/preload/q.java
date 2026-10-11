/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.player.shorttv.preload;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.util.Log;
import androidx.media3.exoplayer.offline.DownloadManager$d;
import androidx.media3.exoplayer.offline.DownloadRequest;
import androidx.media3.exoplayer.offline.DownloadRequest$b;
import androidx.media3.exoplayer.offline.DownloadService;
import androidx.media3.exoplayer.offline.c;
import com.blankj.utilcode.util.Utils;
import com.transsion.player.exo.DemoDownloadService;
import com.transsion.player.shorttv.preload.a;
import com.transsion.player.shorttv.preload.h;
import com.transsion.player.shorttv.preload.i;
import com.transsion.player.shorttv.preload.j;
import com.transsion.player.shorttv.preload.k;
import com.transsion.player.shorttv.preload.l;
import com.transsion.player.shorttv.preload.m;
import com.transsion.player.shorttv.preload.n;
import com.transsion.player.shorttv.preload.o;
import com.transsion.player.shorttv.preload.p;
import com.transsion.player.shorttv.preload.q$a;
import com.transsion.player.shorttv.preload.q$b;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import oo.d;
import oo.d$a;
import oo.e;

public final class q {
    public static final q a;
    private static final ConcurrentHashMap b;
    private static final Lazy c;
    private static final HandlerThread d;
    private static final Handler e;
    private static final long f;
    private static final Function0 g;
    private static final q$b h;
    private static boolean i;

    static {
        q q8;
        a = q8 = new q();
        Object object = new ConcurrentHashMap();
        b = object;
        object = new h();
        c = LazyKt.b((Function0)object);
        d = object = new HandlerThread("VideoPreloadUtil");
        f = 100;
        Object object2 = new i();
        g = object2;
        h = object2 = new q$b();
        ((Thread)object).start();
        object = ((HandlerThread)object).getLooper();
        q$a q$a = new q$a((Looper)object);
        e = q$a;
        co.a.h(q8.o()).d((DownloadManager$d)object2);
    }

    private q() {
    }

    private final void A() {
        boolean bl = i;
        if (bl) {
            return;
        }
        i = true;
        this.p();
    }

    private final void B() {
        i = false;
        Handler handler = e;
        Function0 function0 = g;
        k k8 = new k(function0);
        handler.removeCallbacks(k8);
    }

    private static final void C(Function0 function0) {
        function0.invoke();
    }

    private static final void E(String string2) {
        e e9 = oo.e.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("stopPreload   key:");
        stringBuilder.append(string2);
        String string3 = stringBuilder.toString();
        oo.e.d(e9, "VideoPreloadUtil", string3, false, 4, null);
        DownloadService.z(a.o(), DemoDownloadService.class, string2, 10086, false);
    }

    private static final Unit F() {
        int n8;
        Object object = co.a.h(a.o()).e().iterator();
        while ((n8 = object.hasNext()) != 0) {
            Object object2 = object.next();
            Object object3 = "next(...)";
            Intrinsics.g(object2, (String)object3);
            object2 = (c)object2;
            int n9 = ((c)object2).b;
            int n10 = 2;
            if (n9 != n10) continue;
            object3 = ((c)object2).a.id;
            long l8 = ((c)object2).a();
            long l9 = ((c)object2).e;
            float f9 = ((c)object2).b();
            StringBuilder stringBuilder = new StringBuilder();
            String string2 = "progress 111:  download.requestId:";
            stringBuilder.append(string2);
            stringBuilder.append((String)object3);
            stringBuilder.append("     bytesDownloaded:");
            stringBuilder.append(l8);
            stringBuilder.append("  contentLength:");
            stringBuilder.append(l9);
            stringBuilder.append("  percentDownloaded:");
            stringBuilder.append(f9);
            object3 = b;
            String string3 = ((c)object2).a.id;
            if ((object3 = (a)((ConcurrentHashMap)object3).get(string3)) == null) continue;
            l8 = ((c)object2).a();
            ((a)object3).h(l8);
            l8 = ((c)object2).e;
            ((a)object3).g(l8);
            l8 = ((a)object3).b();
            long l10 = 1L;
            l9 = ((a)object3).d();
            long l11 = l10 - l9;
            n8 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
            if (n8 > 0 || (n8 = (int)(l9 == l8 ? 0 : (l9 < l8 ? -1 : 1))) >= 0) continue;
            object2 = a;
            object3 = ((a)object3).e().id;
            string3 = "id";
            Intrinsics.g(object3, string3);
            ((q)object2).x((String)object3);
        }
        boolean bl = i;
        if (bl) {
            object = a;
            super.p();
        }
        return Unit.a;
    }

    public static /* synthetic */ void a(Function0 function0) {
        q.q(function0);
    }

    public static /* synthetic */ Application b() {
        return q.m();
    }

    public static /* synthetic */ void c(Function0 function0) {
        q.r(function0);
    }

    public static /* synthetic */ void d(a a9) {
        q.v(a9);
    }

    public static /* synthetic */ void e(String string2) {
        q.y(string2);
    }

    public static /* synthetic */ void f(ao.e e9) {
        q.u(e9);
    }

    public static /* synthetic */ void g(Function0 function0) {
        q.C(function0);
    }

    public static /* synthetic */ Unit h() {
        return q.F();
    }

    public static /* synthetic */ void i(String string2) {
        q.E(string2);
    }

    public static final /* synthetic */ ConcurrentHashMap j() {
        return b;
    }

    public static final /* synthetic */ void k(q q8) {
        q8.A();
    }

    public static final /* synthetic */ void l(q q8) {
        q8.B();
    }

    private static final Application m() {
        return Utils.a();
    }

    private final Context o() {
        Object object = c.getValue();
        Intrinsics.g(object, "getValue(...)");
        return (Context)object;
    }

    private final void p() {
        Handler handler = e;
        Function0 function0 = g;
        Runnable runnable2 = new n(function0);
        handler.removeCallbacks(runnable2);
        runnable2 = new o(function0);
        long l8 = f;
        handler.postDelayed(runnable2, l8);
    }

    private static final void q(Function0 function0) {
        function0.invoke();
    }

    private static final void r(Function0 function0) {
        function0.invoke();
    }

    private static final void u(ao.e object) {
        q q8 = a;
        object = q8.n((ao.e)object);
        q8.s((a)object);
    }

    private static final void v(a object) {
        long l8;
        Object object2 = ((a)object).c();
        long l9 = ((a)object).b();
        long l10 = ((a)object).d();
        long l11 = ((a)object).a();
        StringBuilder stringBuilder = new StringBuilder();
        String string2 = "preloadVideo id:";
        stringBuilder.append(string2);
        stringBuilder.append((String)object2);
        stringBuilder.append(" downloadLength:");
        stringBuilder.append(l9);
        stringBuilder.append("  maxLength:");
        stringBuilder.append(l10);
        stringBuilder.append(" contentLength:");
        stringBuilder.append(l11);
        object2 = stringBuilder.toString();
        String string3 = "VideoPreloadUtil";
        Log.e(string3, (String)object2);
        long l12 = ((a)object).d();
        long l13 = -1;
        long l14 = l12 == l13 ? 0 : (l12 < l13 ? -1 : 1);
        if (l14 == false || (l14 = (l8 = (l12 = ((a)object).b()) - (l13 = ((a)object).d())) == 0L ? 0 : (l8 < 0L ? -1 : 1)) < 0) {
            l14 = (long)((a)object).f();
            Object object3 = DemoDownloadService.class;
            if (l14 != false) {
                object2 = a.o();
                String string4 = ((a)object).c();
                DownloadService.z((Context)object2, object3, string4, 0, false);
                object2 = new StringBuilder();
                object3 = "checkToStart restart  shortTVItem:";
                ((StringBuilder)object2).append((String)object3);
                ((StringBuilder)object2).append(object);
                object = ((StringBuilder)object2).toString();
                Log.e(string3, (String)object);
            } else {
                object2 = a.o();
                DownloadRequest downloadRequest = ((a)object).e();
                DownloadService.x((Context)object2, object3, downloadRequest, false);
                object2 = new StringBuilder();
                object3 = "checkToStart add    shortTVItem:";
                ((StringBuilder)object2).append((String)object3);
                ((StringBuilder)object2).append(object);
                object = ((StringBuilder)object2).toString();
                Log.e(string3, (String)object);
            }
        }
    }

    private static final void y(String string2) {
        e e9 = oo.e.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("removePreload   key:");
        stringBuilder.append(string2);
        String string3 = stringBuilder.toString();
        oo.e.d(e9, "VideoPreloadUtil", string3, false, 4, null);
        DownloadService.y(a.o(), DemoDownloadService.class, string2, false);
    }

    public final void D(String string2) {
        Intrinsics.h(string2, "key");
        m m8 = new m(string2);
        this.z(m8);
    }

    public final String G(String object) {
        int n8;
        Object object2;
        String[] stringArray;
        String string2;
        int n9;
        if (object != null) {
            n9 = 6;
            string2 = "?";
            stringArray = null;
            object2 = object;
            n8 = StringsKt.o0((CharSequence)object, string2, 0, false, n9, null);
        } else {
            n8 = -1;
        }
        if (object != null && n8 >= 0) {
            object2 = oo.d.a;
            stringArray = new String[]{"?"};
            int n10 = 6;
            n9 = 0;
            object = StringsKt.S0((CharSequence)object, stringArray, false, 0, n10, null);
            string2 = null;
            object = (String)object.get(0);
            object = ((d$a)object2).a((String)object);
        } else {
            object2 = oo.d.a;
            if (object == null) {
                object = "";
            }
            object = ((d$a)object2).a((String)object);
        }
        return object;
    }

    public final a n(ao.e e9) {
        boolean bl;
        ao.e e10 = e9;
        Intrinsics.h(e9, "shortTVItem");
        Object object = b;
        Object object2 = e9.g();
        object2 = (a)((ConcurrentHashMap)object).get(object2);
        if (object2 != null) {
            e e11 = oo.e.a;
            object = new StringBuilder();
            ((StringBuilder)object).append("createDownloadRequest [from map]  shortTVItem:");
            ((StringBuilder)object).append(e9);
            String string2 = ((StringBuilder)object).toString();
            oo.e.b(e11, "VideoPreloadUtil", string2, false, 4, null);
            return object2;
        }
        object2 = co.a.h(Utils.a()).f();
        Object object3 = e9.g();
        if ((object2 = object2.h((String)object3)) != null && (object3 = ((c)object2).a) != null) {
            object3 = ((DownloadRequest)object3).id;
        } else {
            bl = false;
            object3 = null;
        }
        Object object4 = e9.g();
        bl = Intrinsics.c(object3, object4);
        if (bl) {
            object4 = oo.e.a;
            object = new StringBuilder();
            ((StringBuilder)object).append("createDownloadRequest [from currentDownloads]   shortTVItem:");
            ((StringBuilder)object).append(e10);
            String string3 = ((StringBuilder)object).toString();
            oo.e.b((e)object4, "VideoPreloadUtil", string3, false, 4, null);
            String string4 = e9.g();
            String string5 = e9.k();
            DownloadRequest downloadRequest = ((c)object2).a;
            Intrinsics.g(downloadRequest, "request");
            long l8 = ((c)object2).e;
            long l9 = ((c)object2).a();
            object = new a(string4, string5, downloadRequest, l8, l9, 307200L, true);
            return object;
        }
        object2 = e9.g();
        String string6 = e9.k();
        Object object5 = Uri.parse(string6);
        object4 = new DownloadRequest$b((String)object2, (Uri)object5);
        object4 = ((DownloadRequest$b)object4).b((String)object2).a();
        Intrinsics.g(object4, "build(...)");
        object3 = new a((String)object2, string6, (DownloadRequest)object4, -1, 0L, 307200L, false);
        object.put(object2, object3);
        object5 = oo.e.a;
        object = new StringBuilder();
        ((StringBuilder)object).append("createDownloadRequest [from new]  shortTVItem:");
        ((StringBuilder)object).append(e10);
        String string7 = ((StringBuilder)object).toString();
        oo.e.b((e)object5, "VideoPreloadUtil", string7, false, 4, null);
        return object3;
    }

    public final a s(a a9) {
        Intrinsics.h(a9, "shortTVDownloadBean");
        p p8 = new p(a9);
        this.z(p8);
        return a9;
    }

    public final void t(ao.e e9) {
        Intrinsics.h(e9, "shortTVItem");
        j j8 = new j(e9);
        this.z(j8);
    }

    public final a w(ao.e object) {
        Intrinsics.h(object, "shortTVItem");
        object = this.n((ao.e)object);
        this.s((a)object);
        return object;
    }

    public final void x(String string2) {
        Intrinsics.h(string2, "key");
        b.remove(string2);
        l l8 = new l(string2);
        this.z(l8);
    }

    public final void z(Runnable runnable2) {
        Intrinsics.h(runnable2, "runnable");
        e.post(runnable2);
    }
}

