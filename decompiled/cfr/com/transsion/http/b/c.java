/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.http.b;

import am.f;
import android.os.Looper;
import cm.d;
import com.transsion.http.b.a;
import com.transsion.http.b.b;
import com.transsion.http.impl.DownloadCallback;
import com.transsion.http.impl.q;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.concurrent.atomic.AtomicBoolean;
import wl.e;

public class c
implements Runnable,
Comparable {
    final wl.b a;
    final DownloadCallback b;
    private String c;
    private String d;
    private final AtomicBoolean e;
    private final xl.e f;
    private final Object g;
    private String h;
    private long i;
    private boolean j;
    private f k;
    private volatile boolean l;
    private final wl.c m;
    private a n;
    private long o;

    public c(wl.b object, DownloadCallback object2) {
        boolean bl;
        Object object3 = new AtomicBoolean();
        this.e = object3;
        this.f = object3 = new xl.e();
        this.o = 0L;
        this.a = object;
        this.b = object2;
        this.j = bl = ((wl.b)object).c().k();
        this.g = object2 = ((wl.b)object).c().m();
        this.c = object2 = ((wl.b)object).c().i();
        this.h = object = ((wl.b)object).c().n();
        this.m = object2 = new wl.c((String)object);
    }

    static /* synthetic */ f a(c c9) {
        return c9.k;
    }

    private File a(f f9) {
        Object object;
        block15: {
            FileOutputStream fileOutputStream;
            int n8;
            long l8;
            c c9 = this;
            Object object2 = this.f;
            object = this.m;
            ((xl.e)object2).a((e)object);
            object2 = new StringBuilder();
            object = this.c;
            ((StringBuilder)object2).append((String)object);
            ((StringBuilder)object2).append(".tmp");
            object = this.d = (object2 = ((StringBuilder)object2).toString());
            object2 = new File((String)object);
            boolean bl = ((File)object2).exists();
            if (!bl) {
                bl = ((File)(object2 = ((File)object2).getParentFile())).exists();
                if (!bl && !(bl = ((File)object2).mkdirs())) {
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append("can not create dir: ");
                    object2 = ((File)object2).getAbsolutePath();
                    stringBuilder.append((String)object2);
                    object2 = stringBuilder.toString();
                    object = new IOException((String)object2);
                    throw object;
                }
            } else {
                bl = this.j;
                if (bl) {
                    long l9;
                    this.o = l9 = ((File)object2).length();
                }
            }
            object2 = c9.a.c().f();
            object = new StringBuilder();
            ((StringBuilder)object).append("bytes=");
            long l10 = c9.o;
            ((StringBuilder)object).append(l10);
            ((StringBuilder)object).append("-");
            object = ((StringBuilder)object).toString();
            Object object3 = "RANGE";
            object2.put(object3, object);
            boolean bl2 = this.c();
            bl = false;
            object = null;
            if (bl2) {
                return null;
            }
            f9.g();
            c9.i = l10 = f9.b();
            object2 = f9.c();
            String string2 = c9.d;
            object3 = new File(string2);
            boolean bl3 = c9.j;
            if (bl3) {
                l8 = c9.o;
                n8 = 1;
                fileOutputStream = new FileOutputStream((File)object3, n8 != 0);
            } else {
                fileOutputStream = new FileOutputStream((File)object3);
                l8 = 0L;
            }
            long l11 = c9.i;
            long l12 = l11 + l8;
            Object object4 = new BufferedInputStream((InputStream)object2);
            object2 = new BufferedOutputStream(fileOutputStream);
            n8 = this.c();
            if (n8 == 0) {
                int n9;
                Object object5;
                int n10;
                Object object6;
                Object object7 = c9.b;
                if (object7 != null) {
                    object6 = c9.k;
                    n10 = ((f)object6).f();
                    object5 = c9.h;
                    ((DownloadCallback)object7).y(n10, (String)object5, l8, l12);
                }
                n8 = 4096;
                object7 = new byte[n8];
                while ((n10 = ((InputStream)object4).read((byte[])object7)) != (n9 = -1)) {
                    object5 = ((File)object3).getParentFile();
                    n9 = ((File)object5).exists() ? 1 : 0;
                    if (n9 != 0) {
                        n9 = 0;
                        object5 = null;
                        ((BufferedOutputStream)object2).write((byte[])object7, 0, n10);
                        long l13 = n10;
                        l8 += l13;
                        n10 = this.c() ? 1 : 0;
                        if (n10 == 0) {
                            object5 = c9.b;
                            if (object5 != null) {
                                int n11 = c9.k.f();
                                String string3 = c9.h;
                                object6 = object4;
                                ((DownloadCallback)object5).y(n11, string3, l8, l12);
                            } else {
                                object6 = object4;
                            }
                            object4 = object6;
                            continue;
                        }
                        break block15;
                    }
                    object6 = object4;
                    cm.d.a((Closeable)object4);
                    cm.d.a((Closeable)object2);
                    cm.d.a(fileOutputStream);
                    object2 = c9.f;
                    object = c9.m;
                    ((xl.e)object2).b((e)object);
                    object2 = new IOException("parent be deleted!");
                    throw object2;
                }
                object6 = object4;
                ((BufferedOutputStream)object2).flush();
                cm.d.a((Closeable)object4);
                cm.d.a((Closeable)object2);
                object2 = c9.f;
                object = c9.m;
                ((xl.e)object2).b((e)object);
                object2 = c9.c;
                object = c9.d;
                bl2 = ((String)object2).equals(object);
                if (bl2 || !(bl2 = ((File)object3).renameTo((File)(object = new File((String)(object2 = c9.c)))))) {
                    object = object3;
                }
            }
        }
        return object;
    }

    private void e() {
        Object object = this.k;
        if (object != null) {
            Object object2;
            object = Looper.myLooper();
            if (object == (object2 = Looper.getMainLooper())) {
                object2 = new b(this);
                object = new Thread((Runnable)object2);
                ((Thread)object).start();
            } else {
                object = this.k;
                ((f)object).a();
            }
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void f() {
        synchronized (this) {
            Throwable throwable2;
            block5: {
                block4: {
                    try {
                        Object object;
                        boolean bl = this.l;
                        if (bl || !(bl = ((AtomicBoolean)(object = this.e)).get()) || (object = this.b) == null) break block4;
                        ((q)object).e();
                    }
                    catch (Throwable throwable2) {
                        break block5;
                    }
                }
                return;
            }
            throw throwable2;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void g() {
        synchronized (this) {
            Throwable throwable2;
            block5: {
                block4: {
                    try {
                        Object object;
                        boolean bl = this.l;
                        if (bl || !(bl = ((AtomicBoolean)(object = this.e)).get()) || (object = this.b) == null) break block4;
                        ((q)object).u();
                    }
                    catch (Throwable throwable2) {
                        break block5;
                    }
                }
                return;
            }
            throw throwable2;
        }
    }

    public void a(a a9) {
    }

    public boolean a() {
        bm.a.a.d("book", "cancel by tag");
        this.e.set(true);
        this.f();
        this.e();
        return this.c();
    }

    public Object b() {
        return this.g;
    }

    public boolean c() {
        return this.e.get();
    }

    public int compareTo(Object object) {
        object = (c)object;
        return 0;
    }

    public boolean d() {
        AtomicBoolean atomicBoolean = this.e;
        boolean bl = true;
        atomicBoolean.set(bl);
        this.e();
        atomicBoolean = this.e;
        boolean bl2 = atomicBoolean.get();
        if (bl2) {
            this.g();
        }
        return bl2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void run() {
        Throwable throwable3;
        Object object;
        block16: {
            boolean bl;
            block13: {
                DownloadCallback downloadCallback;
                int n8;
                Object object2;
                Throwable throwable22;
                block15: {
                    long l8;
                    block14: {
                        int n9;
                        Object object3;
                        block12: {
                            bl = this.c();
                            if (bl) {
                                return;
                            }
                            object = this.b;
                            if (object != null) {
                                ((q)object).a();
                            }
                            this.k = object = this.a.d();
                            l8 = 0L;
                            try {
                                DownloadCallback downloadCallback2;
                                long l9;
                                long l10;
                                object3 = this.a((f)object);
                                if (object3 == null || (n9 = ((File)object3).exists()) == 0 || (n9 = (l10 = (l9 = ((File)object3).length()) - l8) == 0L ? 0 : (l10 < 0L ? -1 : 1)) <= 0) break block12;
                                n9 = this.c() ? 1 : 0;
                                if (n9 == 0 && (downloadCallback2 = this.b) != null) {
                                    int n10 = ((f)object).f();
                                    String string2 = this.h;
                                    downloadCallback2.A(n10, string2, (File)object3);
                                }
                                break block13;
                            }
                            catch (Throwable throwable22) {
                                break block14;
                            }
                        }
                        boolean bl2 = this.c();
                        if (!bl2 && (object3 = this.b) != null) {
                            n9 = ((f)object).f();
                            String string3 = this.h;
                            String string4 = "file is null";
                            ((DownloadCallback)object3).w(n9, string3, string4);
                        }
                        break block13;
                    }
                    try {
                        DownloadCallback downloadCallback3;
                        long l11;
                        long l12;
                        String string5 = this.c;
                        object2 = new File(string5);
                        boolean bl3 = ((File)object2).exists();
                        if (!bl3 || (n8 = (l12 = (l11 = ((File)object2).length()) - l8) == 0L ? 0 : (l12 < 0L ? -1 : 1)) <= 0) break block15;
                        n8 = this.c() ? 1 : 0;
                        if (n8 == 0 && (downloadCallback3 = this.b) != null) {
                            int n11 = ((f)object).f();
                            String string6 = this.h;
                            downloadCallback3.A(n11, string6, (File)object2);
                        }
                        break block13;
                    }
                    catch (Throwable throwable3) {
                        break block16;
                    }
                }
                n8 = this.c();
                if (n8 == 0 && (downloadCallback = this.b) != null) {
                    int n12 = ((f)object).f();
                    object2 = this.h;
                    String string7 = throwable22.getMessage();
                    downloadCallback.w(n12, (String)object2, string7);
                }
            }
            ((f)object).a();
            bl = this.c();
            if (bl) {
                return;
            }
            object = this.b;
            if (object != null) {
                ((q)object).b();
            }
            this.l = bl = true;
            return;
        }
        ((f)object).a();
        throw throwable3;
    }
}

