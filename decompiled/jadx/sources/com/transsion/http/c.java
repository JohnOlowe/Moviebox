package com.transsion.http;

import am.f;
import androidx.annotation.NonNull;
import cm.a;
import com.transsion.http.impl.r;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import wl.b;
import wl.d;
import xl.h;
import xl.j;

/* compiled from: source */
public class c implements Runnable, Comparable<c> {

    /* renamed from: a  reason: collision with root package name */
    private final r f54969a;

    /* renamed from: b  reason: collision with root package name */
    private final f f54970b;

    /* renamed from: c  reason: collision with root package name */
    private final AtomicBoolean f54971c = new AtomicBoolean();

    /* renamed from: d  reason: collision with root package name */
    private final h f54972d;

    /* renamed from: e  reason: collision with root package name */
    private volatile boolean f54973e;

    public c(b bVar, r rVar) {
        this.f54969a = rVar;
        f d11 = bVar.d();
        this.f54970b = d11;
        this.f54972d = bVar.b();
        new WeakReference(d11.e().m());
    }

    private void b() throws IOException {
        try {
            this.f54970b.g();
            if (a()) {
                this.f54970b.a();
                return;
            }
            byte[] d11 = a.d(a.b(this.f54970b.c()));
            r rVar = this.f54969a;
            if (rVar != null) {
                rVar.c(this.f54970b.f(), d11);
            }
            if (this.f54970b.e().o() && this.f54972d != null) {
                ((xl.b) this.f54972d).c(new d(this.f54970b.e().n()), new j(new xl.a(), ByteBuffer.wrap(d11)));
            }
            this.f54970b.a();
        } catch (Throwable th2) {
            this.f54970b.a();
            throw th2;
        }
    }

    private synchronized void c() {
        r rVar;
        if (!this.f54973e && this.f54971c.get() && (rVar = this.f54969a) != null) {
            rVar.e();
        }
    }

    public boolean a() {
        boolean z10 = this.f54971c.get();
        if (z10) {
            c();
        }
        return z10;
    }

    public int compareTo(@NonNull Object obj) {
        c cVar = (c) obj;
        return 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:47:0x00e5, code lost:
        if (r0 != null) goto L_0x0105;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:55:0x0103, code lost:
        if (r0 == null) goto L_0x010a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:56:0x0105, code lost:
        ((xl.b) r0).b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:58:0x010e, code lost:
        if (a() == false) goto L_0x0111;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:59:0x0110, code lost:
        return;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0111, code lost:
        r0 = r6.f54969a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x0113, code lost:
        if (r0 == null) goto L_0x0118;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:62:0x0115, code lost:
        r0.b();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:63:0x0118, code lost:
        r6.f54973e = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:64:0x011b, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r6 = this;
            java.lang.String r0 = "image"
            bm.c r1 = bm.a.f50361a
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "run Current Looper:"
            r2.append(r3)
            android.os.Looper r3 = android.os.Looper.myLooper()
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            if (r3 != r4) goto L_0x001b
            java.lang.String r3 = "Main Looper"
            goto L_0x001d
        L_0x001b:
            java.lang.String r3 = "thread Looper"
        L_0x001d:
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            java.lang.String r3 = "book"
            r1.d(r3, r2)
            boolean r1 = r6.a()
            if (r1 == 0) goto L_0x0030
            return
        L_0x0030:
            com.transsion.http.impl.r r1 = r6.f54969a
            if (r1 == 0) goto L_0x0037
            r1.a()
        L_0x0037:
            am.f r1 = r6.f54970b     // Catch:{ Exception -> 0x00d1 }
            am.e r1 = r1.e()     // Catch:{ Exception -> 0x00d1 }
            boolean r1 = r1.o()     // Catch:{ Exception -> 0x00d1 }
            if (r1 == 0) goto L_0x00db
            xl.h r1 = r6.f54972d     // Catch:{ Exception -> 0x00d1 }
            if (r1 == 0) goto L_0x00d7
            wl.d r2 = new wl.d     // Catch:{ Exception -> 0x00d1 }
            am.f r3 = r6.f54970b     // Catch:{ Exception -> 0x00d1 }
            am.e r3 = r3.e()     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r3 = r3.n()     // Catch:{ Exception -> 0x00d1 }
            r2.<init>(r3)     // Catch:{ Exception -> 0x00d1 }
            xl.b r1 = (xl.b) r1
            java.io.File r1 = r1.a(r2)     // Catch:{ Exception -> 0x00d1 }
            if (r1 == 0) goto L_0x00d3
            boolean r2 = r1.exists()     // Catch:{ Exception -> 0x00d1 }
            if (r2 == 0) goto L_0x00d3
            long r2 = r1.length()     // Catch:{ Exception -> 0x00d1 }
            r4 = 0
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 <= 0) goto L_0x00d3
            bm.c r2 = bm.a.f50361a     // Catch:{ Exception -> 0x00d1 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00d1 }
            r3.<init>()     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r4 = "image url:"
            r3.append(r4)     // Catch:{ Exception -> 0x00d1 }
            am.f r4 = r6.f54970b     // Catch:{ Exception -> 0x00d1 }
            am.e r4 = r4.e()     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r4 = r4.n()     // Catch:{ Exception -> 0x00d1 }
            r3.append(r4)     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x00d1 }
            r2.d(r0, r3)     // Catch:{ Exception -> 0x00d1 }
            bm.c r2 = bm.a.f50361a     // Catch:{ Exception -> 0x00d1 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x00d1 }
            r3.<init>()     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r4 = "image path:"
            r3.append(r4)     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r4 = r1.getPath()     // Catch:{ Exception -> 0x00d1 }
            r3.append(r4)     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x00d1 }
            r2.d(r0, r3)     // Catch:{ Exception -> 0x00d1 }
            boolean r0 = r6.a()     // Catch:{ Exception -> 0x00d1 }
            if (r0 == 0) goto L_0x00bd
            am.f r0 = r6.f54970b
            r0.a()
            xl.h r0 = r6.f54972d
            if (r0 == 0) goto L_0x00bc
            xl.b r0 = (xl.b) r0
            r0.b()
        L_0x00bc:
            return
        L_0x00bd:
            com.transsion.http.impl.r r0 = r6.f54969a     // Catch:{ Exception -> 0x00d1 }
            if (r0 == 0) goto L_0x00de
            java.nio.ByteBuffer r1 = cm.a.a(r1)     // Catch:{ Exception -> 0x00d1 }
            byte[] r1 = cm.a.d(r1)     // Catch:{ Exception -> 0x00d1 }
            r2 = 250(0xfa, float:3.5E-43)
            r0.c(r2, r1)     // Catch:{ Exception -> 0x00d1 }
            goto L_0x00de
        L_0x00cf:
            r0 = move-exception
            goto L_0x011c
        L_0x00d1:
            r0 = move-exception
            goto L_0x00e8
        L_0x00d3:
            r6.b()     // Catch:{ Exception -> 0x00d1 }
            goto L_0x00de
        L_0x00d7:
            r6.b()     // Catch:{ Exception -> 0x00d1 }
            goto L_0x00de
        L_0x00db:
            r6.b()     // Catch:{ Exception -> 0x00d1 }
        L_0x00de:
            am.f r0 = r6.f54970b
            r0.a()
            xl.h r0 = r6.f54972d
            if (r0 == 0) goto L_0x010a
            goto L_0x0105
        L_0x00e8:
            boolean r1 = r6.a()     // Catch:{ all -> 0x00cf }
            if (r1 != 0) goto L_0x00fc
            com.transsion.http.impl.r r1 = r6.f54969a     // Catch:{ all -> 0x00cf }
            if (r1 == 0) goto L_0x00fc
            am.f r2 = r6.f54970b     // Catch:{ all -> 0x00cf }
            int r2 = r2.f()     // Catch:{ all -> 0x00cf }
            r3 = 0
            r1.d(r2, r3, r0)     // Catch:{ all -> 0x00cf }
        L_0x00fc:
            am.f r0 = r6.f54970b
            r0.a()
            xl.h r0 = r6.f54972d
            if (r0 == 0) goto L_0x010a
        L_0x0105:
            xl.b r0 = (xl.b) r0
            r0.b()
        L_0x010a:
            boolean r0 = r6.a()
            if (r0 == 0) goto L_0x0111
            return
        L_0x0111:
            com.transsion.http.impl.r r0 = r6.f54969a
            if (r0 == 0) goto L_0x0118
            r0.b()
        L_0x0118:
            r0 = 1
            r6.f54973e = r0
            return
        L_0x011c:
            am.f r1 = r6.f54970b
            r1.a()
            xl.h r1 = r6.f54972d
            if (r1 == 0) goto L_0x012a
            xl.b r1 = (xl.b) r1
            r1.b()
        L_0x012a:
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.http.c.run():void");
    }
}
