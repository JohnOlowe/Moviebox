package com.transsion.http.b;

import am.f;
import android.os.Looper;
import androidx.annotation.NonNull;
import bm.a;
import cm.d;
import com.transsion.http.impl.DownloadCallback;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import wl.b;
import xl.e;

/* compiled from: source */
public class c implements Runnable, Comparable<c> {

    /* renamed from: a  reason: collision with root package name */
    final b f54954a;

    /* renamed from: b  reason: collision with root package name */
    final DownloadCallback f54955b;

    /* renamed from: c  reason: collision with root package name */
    private String f54956c;

    /* renamed from: d  reason: collision with root package name */
    private String f54957d;

    /* renamed from: e  reason: collision with root package name */
    private final AtomicBoolean f54958e = new AtomicBoolean();

    /* renamed from: f  reason: collision with root package name */
    private final e f54959f = new e();

    /* renamed from: g  reason: collision with root package name */
    private final Object f54960g;

    /* renamed from: h  reason: collision with root package name */
    private String f54961h;

    /* renamed from: i  reason: collision with root package name */
    private long f54962i;

    /* renamed from: j  reason: collision with root package name */
    private boolean f54963j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public f f54964k;

    /* renamed from: l  reason: collision with root package name */
    private volatile boolean f54965l;

    /* renamed from: m  reason: collision with root package name */
    private final wl.c f54966m;

    /* renamed from: n  reason: collision with root package name */
    private a f54967n;

    /* renamed from: o  reason: collision with root package name */
    private long f54968o = 0;

    public c(b bVar, DownloadCallback downloadCallback) {
        this.f54954a = bVar;
        this.f54955b = downloadCallback;
        this.f54963j = bVar.c().k();
        this.f54960g = bVar.c().m();
        this.f54956c = bVar.c().i();
        String n11 = bVar.c().n();
        this.f54961h = n11;
        this.f54966m = new wl.c(n11);
    }

    private void e() {
        if (this.f54964k == null) {
            return;
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            new Thread(new b(this)).start();
        } else {
            this.f54964k.a();
        }
    }

    private synchronized void f() {
        DownloadCallback downloadCallback;
        if (!this.f54965l && this.f54958e.get() && (downloadCallback = this.f54955b) != null) {
            downloadCallback.e();
        }
    }

    private synchronized void g() {
        DownloadCallback downloadCallback;
        if (!this.f54965l && this.f54958e.get() && (downloadCallback = this.f54955b) != null) {
            downloadCallback.u();
        }
    }

    public void a(a aVar) {
    }

    public Object b() {
        return this.f54960g;
    }

    public boolean c() {
        return this.f54958e.get();
    }

    public int compareTo(@NonNull Object obj) {
        c cVar = (c) obj;
        return 0;
    }

    public boolean d() {
        this.f54958e.set(true);
        e();
        boolean z10 = this.f54958e.get();
        if (z10) {
            g();
        }
        return z10;
    }

    /* JADX WARNING: Removed duplicated region for block: B:51:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:59:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r7 = this;
            boolean r0 = r7.c()
            if (r0 == 0) goto L_0x0008
            goto L_0x00b4
        L_0x0008:
            com.transsion.http.impl.DownloadCallback r0 = r7.f54955b
            if (r0 == 0) goto L_0x000f
            r0.a()
        L_0x000f:
            wl.b r0 = r7.f54954a
            am.f r0 = r0.d()
            r7.f54964k = r0
            r1 = 0
            java.io.File r3 = r7.a((am.f) r0)     // Catch:{ all -> 0x0043 }
            if (r3 == 0) goto L_0x0045
            boolean r4 = r3.exists()     // Catch:{ all -> 0x0043 }
            if (r4 == 0) goto L_0x0045
            long r4 = r3.length()     // Catch:{ all -> 0x0043 }
            int r4 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r4 <= 0) goto L_0x0045
            boolean r4 = r7.c()     // Catch:{ all -> 0x0043 }
            if (r4 == 0) goto L_0x0035
            goto L_0x00a0
        L_0x0035:
            com.transsion.http.impl.DownloadCallback r4 = r7.f54955b     // Catch:{ all -> 0x0043 }
            if (r4 == 0) goto L_0x00a0
            int r5 = r0.f()     // Catch:{ all -> 0x0043 }
            java.lang.String r6 = r7.f54961h     // Catch:{ all -> 0x0043 }
            r4.A(r5, r6, r3)     // Catch:{ all -> 0x0043 }
            goto L_0x00a0
        L_0x0043:
            r3 = move-exception
            goto L_0x005c
        L_0x0045:
            boolean r3 = r7.c()     // Catch:{ all -> 0x0043 }
            if (r3 == 0) goto L_0x004c
            goto L_0x00a0
        L_0x004c:
            com.transsion.http.impl.DownloadCallback r3 = r7.f54955b     // Catch:{ all -> 0x0043 }
            if (r3 == 0) goto L_0x00a0
            int r4 = r0.f()     // Catch:{ all -> 0x0043 }
            java.lang.String r5 = r7.f54961h     // Catch:{ all -> 0x0043 }
            java.lang.String r6 = "file is null"
            r3.w(r4, r5, r6)     // Catch:{ all -> 0x0043 }
            goto L_0x00a0
        L_0x005c:
            java.io.File r4 = new java.io.File     // Catch:{ all -> 0x0086 }
            java.lang.String r5 = r7.f54956c     // Catch:{ all -> 0x0086 }
            r4.<init>(r5)     // Catch:{ all -> 0x0086 }
            boolean r5 = r4.exists()     // Catch:{ all -> 0x0086 }
            if (r5 == 0) goto L_0x0088
            long r5 = r4.length()     // Catch:{ all -> 0x0086 }
            int r1 = (r5 > r1 ? 1 : (r5 == r1 ? 0 : -1))
            if (r1 <= 0) goto L_0x0088
            boolean r1 = r7.c()     // Catch:{ all -> 0x0086 }
            if (r1 == 0) goto L_0x0078
            goto L_0x00a0
        L_0x0078:
            com.transsion.http.impl.DownloadCallback r1 = r7.f54955b     // Catch:{ all -> 0x0086 }
            if (r1 == 0) goto L_0x00a0
            int r2 = r0.f()     // Catch:{ all -> 0x0086 }
            java.lang.String r3 = r7.f54961h     // Catch:{ all -> 0x0086 }
            r1.A(r2, r3, r4)     // Catch:{ all -> 0x0086 }
            goto L_0x00a0
        L_0x0086:
            r1 = move-exception
            goto L_0x00b5
        L_0x0088:
            boolean r1 = r7.c()     // Catch:{ all -> 0x0086 }
            if (r1 == 0) goto L_0x008f
            goto L_0x00a0
        L_0x008f:
            com.transsion.http.impl.DownloadCallback r1 = r7.f54955b     // Catch:{ all -> 0x0086 }
            if (r1 == 0) goto L_0x00a0
            int r2 = r0.f()     // Catch:{ all -> 0x0086 }
            java.lang.String r4 = r7.f54961h     // Catch:{ all -> 0x0086 }
            java.lang.String r3 = r3.getMessage()     // Catch:{ all -> 0x0086 }
            r1.w(r2, r4, r3)     // Catch:{ all -> 0x0086 }
        L_0x00a0:
            r0.a()
            boolean r0 = r7.c()
            if (r0 == 0) goto L_0x00aa
            goto L_0x00b4
        L_0x00aa:
            com.transsion.http.impl.DownloadCallback r0 = r7.f54955b
            if (r0 == 0) goto L_0x00b1
            r0.b()
        L_0x00b1:
            r0 = 1
            r7.f54965l = r0
        L_0x00b4:
            return
        L_0x00b5:
            r0.a()
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.http.b.c.run():void");
    }

    private File a(f fVar) throws Throwable {
        FileOutputStream fileOutputStream;
        long j11;
        BufferedInputStream bufferedInputStream;
        this.f54959f.a(this.f54966m);
        this.f54957d = this.f54956c + ".tmp";
        File file = new File(this.f54957d);
        if (!file.exists()) {
            File parentFile = file.getParentFile();
            if (!parentFile.exists() && !parentFile.mkdirs()) {
                throw new IOException("can not create dir: " + parentFile.getAbsolutePath());
            }
        } else if (this.f54963j) {
            this.f54968o = file.length();
        }
        Map f11 = this.f54954a.c().f();
        f11.put("RANGE", "bytes=" + this.f54968o + "-");
        if (c()) {
            return null;
        }
        fVar.g();
        this.f54962i = fVar.b();
        InputStream c11 = fVar.c();
        File file2 = new File(this.f54957d);
        if (this.f54963j) {
            j11 = this.f54968o;
            fileOutputStream = new FileOutputStream(file2, true);
        } else {
            fileOutputStream = new FileOutputStream(file2);
            j11 = 0;
        }
        long j12 = this.f54962i + j11;
        BufferedInputStream bufferedInputStream2 = new BufferedInputStream(c11);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(fileOutputStream);
        if (c()) {
            return null;
        }
        DownloadCallback downloadCallback = this.f54955b;
        if (downloadCallback != null) {
            downloadCallback.y(this.f54964k.f(), this.f54961h, j11, j12);
        }
        byte[] bArr = new byte[4096];
        while (true) {
            int read = bufferedInputStream2.read(bArr);
            if (read == -1) {
                bufferedOutputStream.flush();
                d.a(bufferedInputStream2);
                d.a(bufferedOutputStream);
                this.f54959f.b(this.f54966m);
                if (!this.f54956c.equals(this.f54957d)) {
                    File file3 = new File(this.f54956c);
                    if (file2.renameTo(file3)) {
                        return file3;
                    }
                }
                return file2;
            } else if (file2.getParentFile().exists()) {
                bufferedOutputStream.write(bArr, 0, read);
                j11 += (long) read;
                if (c()) {
                    return null;
                }
                DownloadCallback downloadCallback2 = this.f54955b;
                if (downloadCallback2 != null) {
                    bufferedInputStream = bufferedInputStream2;
                    downloadCallback2.y(this.f54964k.f(), this.f54961h, j11, j12);
                } else {
                    bufferedInputStream = bufferedInputStream2;
                }
                bufferedInputStream2 = bufferedInputStream;
            } else {
                d.a(bufferedInputStream2);
                d.a(bufferedOutputStream);
                d.a(fileOutputStream);
                this.f54959f.b(this.f54966m);
                throw new IOException("parent be deleted!");
            }
        }
    }

    public boolean a() {
        a.f50361a.d("book", "cancel by tag");
        this.f54958e.set(true);
        f();
        e();
        return c();
    }
}
