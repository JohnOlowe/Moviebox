/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.http;

import am.f;
import android.os.Looper;
import cm.a;
import com.transsion.http.impl.r;
import java.io.File;
import java.io.InputStream;
import java.lang.ref.WeakReference;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicBoolean;
import wl.b;
import wl.d;
import wl.e;
import xl.h;
import xl.h$a;
import xl.j;

public class c
implements Runnable,
Comparable {
    private final r a;
    private final f b;
    private final AtomicBoolean c;
    private final h d;
    private volatile boolean e;

    public c(b weakReference, r object) {
        AtomicBoolean atomicBoolean;
        this.c = atomicBoolean = new AtomicBoolean();
        this.a = object;
        this.b = object = ((b)((Object)weakReference)).d();
        weakReference = ((b)((Object)weakReference)).b();
        this.d = weakReference;
        object = ((f)object).e().m();
        weakReference = new WeakReference<Object>(object);
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void b() {
        Throwable throwable2;
        block7: {
            Object object;
            Object object2;
            try {
                object2 = this.b;
                ((f)object2).g();
                boolean bl = this.a();
                if (bl) {
                    this.b.a();
                    return;
                }
            }
            catch (Throwable throwable2) {
                break block7;
            }
            object2 = this.b;
            object2 = ((f)object2).c();
            object2 = cm.a.b((InputStream)object2);
            object2 = cm.a.d((ByteBuffer)object2);
            Object object3 = this.a;
            if (object3 != null) {
                object = this.b;
                int n8 = ((f)object).f();
                object3.c(n8, (byte[])object2);
            }
            object3 = this.b;
            boolean bl = ((am.e)(object3 = ((f)object3).e())).o();
            if (bl && (object3 = this.d) != null) {
                object3 = new xl.a();
                object2 = ByteBuffer.wrap((byte[])object2);
                object = new j((xl.a)object3, object2);
                object2 = this.d;
                Object object4 = this.b;
                object4 = ((f)object4).e();
                object4 = ((am.e)object4).n();
                object3 = new d((String)object4);
                object2 = (xl.b)object2;
                {
                    ((xl.b)object2).c((e)object3, (h$a)object);
                }
            }
            this.b.a();
            return;
        }
        this.b.a();
        throw throwable2;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void c() {
        synchronized (this) {
            Throwable throwable2;
            block5: {
                block4: {
                    try {
                        Object object;
                        boolean bl = this.e;
                        if (bl || !(bl = ((AtomicBoolean)(object = this.c)).get()) || (object = this.a) == null) break block4;
                        object.e();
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

    public boolean a() {
        AtomicBoolean atomicBoolean = this.c;
        boolean bl = atomicBoolean.get();
        if (bl) {
            this.c();
        }
        return bl;
    }

    public int compareTo(Object object) {
        object = (c)object;
        return 0;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void run() {
        block15: {
            block19: {
                block21: {
                    block20: {
                        block13: {
                            block14: {
                                block16: {
                                    block17: {
                                        block18: {
                                            var1_1 = "image";
                                            var2_4 = bm.a.a;
                                            var3_5 = new StringBuilder();
                                            var3_5.append("run Current Looper:");
                                            var4_6 = Looper.myLooper();
                                            var5_7 = Looper.getMainLooper();
                                            var4_6 = var4_6 == var5_7 ? "Main Looper" : "thread Looper";
                                            var3_5.append((String)var4_6);
                                            var3_5 = var3_5.toString();
                                            var4_6 = "book";
                                            var2_4.d((String)var4_6, (String)var3_5);
                                            var6_8 = this.a();
                                            if (var6_8) {
                                                return;
                                            }
                                            var2_4 = this.a;
                                            if (var2_4 != null) {
                                                var2_4.a();
                                            }
                                            try {
                                                var2_4 = this.b;
                                                var2_4 = var2_4.e();
                                                var6_8 = var2_4.o();
                                                if (!var6_8) break block13;
                                                var2_4 = this.d;
                                                if (var2_4 == null) break block14;
                                                var4_6 = this.b;
                                                var4_6 = var4_6.e();
                                                var4_6 = var4_6.n();
                                                var3_5 = new d((String)var4_6);
                                            }
                                            catch (Throwable var1_2) {
                                                break block15;
                                            }
                                            catch (Exception var1_3) {
                                                ** GOTO lbl-1000
                                            }
                                            var2_4 = (xl.b)var2_4;
                                            {
                                                var2_4 = var2_4.a((e)var3_5);
                                                if (var2_4 == null || (var7_9 = (int)var2_4.exists()) == 0 || (var7_9 = (int)((cfr_temp_0 = (var8_10 = var2_4.length()) - (var10_11 = 0L)) == 0L ? 0 : (cfr_temp_0 < 0L ? -1 : 1))) <= 0) break block16;
                                                var3_5 = bm.a.a;
                                                var4_6 = new StringBuilder();
                                                var5_7 = "image url:";
                                                var4_6.append((String)var5_7);
                                                var5_7 = this.b;
                                                var5_7 = var5_7.e();
                                                var5_7 = var5_7.n();
                                                var4_6.append((String)var5_7);
                                                var4_6 = var4_6.toString();
                                                var3_5.d((String)var1_1, (String)var4_6);
                                                var3_5 = bm.a.a;
                                                var4_6 = new StringBuilder();
                                                var5_7 = "image path:";
                                                var4_6.append((String)var5_7);
                                                var5_7 = var2_4.getPath();
                                                var4_6.append((String)var5_7);
                                                var4_6 = var4_6.toString();
                                                var3_5.d((String)var1_1, (String)var4_6);
                                                var12_12 = this.a();
                                                if (!var12_12) break block17;
                                                this.b.a();
                                                var1_1 = this.d;
                                                if (var1_1 == null) break block18;
                                            }
                                            var1_1 = (xl.b)var1_1;
                                            var1_1.b();
                                        }
                                        return;
                                    }
                                    var1_1 = this.a;
                                    if (var1_1 != null) {
                                        var2_4 = cm.a.a((File)var2_4);
                                        var2_4 = cm.a.d((ByteBuffer)var2_4);
                                        var7_9 = 250;
                                        var1_1.c(var7_9, (byte[])var2_4);
                                    }
                                    break block20;
                                }
                                this.b();
                                break block20;
                            }
                            this.b();
                            break block20;
                        }
                        this.b();
                    }
                    this.b.a();
                    var1_1 = this.d;
                    if (var1_1 == null) break block19;
                    break block21;
lbl-1000:
                    // 1 sources

                    {
                        var6_8 = this.a();
                        if (!var6_8 && (var2_4 = this.a) != null) {
                            var3_5 = this.b;
                            var7_9 = var3_5.f();
                            var4_6 = null;
                            var2_4.d(var7_9, null, var1_3);
                        }
                        this.b.a();
                        var1_1 = this.d;
                        if (var1_1 == null) break block19;
                    }
                }
                var1_1 = (xl.b)var1_1;
                var1_1.b();
            }
            if (var12_12 = this.a()) {
                return;
            }
            var1_1 = this.a;
            if (var1_1 != null) {
                var1_1.b();
            }
            this.e = true;
            return;
        }
        this.b.a();
        var2_4 = this.d;
        if (var2_4 != null) {
            var2_4 = (xl.b)var2_4;
            var2_4.b();
        }
        throw var1_2;
    }
}

