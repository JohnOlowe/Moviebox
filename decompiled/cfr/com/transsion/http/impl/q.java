/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.http.impl;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import bm.a;
import bm.c;
import cm.b;
import com.transsion.http.impl.q$a;
import com.transsion.http.impl.r;
import java.io.IOException;

public abstract class q
implements r {
    private Handler a;
    private boolean b;
    private boolean c;
    private Looper d;

    public q() {
        this(null);
    }

    public q(Looper looper) {
        if (looper == null) {
            looper = Looper.myLooper();
        }
        this(looper, false);
    }

    private q(Looper object, boolean bl) {
        q$a q$a = null;
        this.d = null;
        boolean bl2 = false;
        boolean bl3 = true;
        if (!bl) {
            if (object != null) {
                bl2 = bl3;
            }
            cm.b.a(bl2, "use looper thread, must call Looper.prepare() first!");
            this.d = object;
            q$a = new q$a(this, (Looper)object);
            this.a = q$a;
        } else {
            if (object == null) {
                bl2 = bl3;
            }
            object = "use pool thread, looper should be null!";
            cm.b.a(bl2, (String)object);
            this.d = null;
            this.a = null;
        }
        this.c = bl;
    }

    public void a() {
        Message message = this.f(2, null);
        this.i(message);
    }

    public void b() {
        Message message = this.f(3, null);
        this.i(message);
    }

    public void c(int n8, byte[] byArray) {
        Object object = Thread.currentThread();
        boolean n9 = ((Thread)object).isInterrupted();
        if (!n9) {
            int n10 = 300;
            if (n8 >= n10) {
                object = new IOException();
                this.d(n8, byArray, (Throwable)object);
            } else {
                this.v(n8, byArray);
            }
        }
    }

    public void d(int n8, byte[] byArray, Throwable throwable) {
        Object object = n8;
        Object[] objectArray = new Object[3];
        objectArray[0] = object;
        n8 = 1;
        objectArray[n8] = byArray;
        objectArray[2] = throwable;
        object = this.f(n8, objectArray);
        this.i((Message)object);
    }

    public final void e() {
        Message message = this.f(6, null);
        this.i(message);
    }

    protected Message f(int n8, Object object) {
        return Message.obtain(this.a, n8, object);
    }

    /*
     * Exception decompiling
     */
    protected void g(Message var1_1) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Back jump on a try block [egrp 2[TRYBLOCK] [2 : 78->89)] java.lang.Throwable
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op02WithProcessedDataAndRefs.insertExceptionBlocks(Op02WithProcessedDataAndRefs.java:2283)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:415)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    protected void h(Runnable runnable2) {
        if (runnable2 != null) {
            Handler handler;
            boolean bl = this.k();
            if (!bl && (handler = this.a) != null) {
                handler.post(runnable2);
            } else {
                runnable2.run();
            }
        }
    }

    protected void i(Message message) {
        Object object;
        boolean bl = this.k();
        if (!bl && (object = this.a) != null) {
            object = Thread.currentThread();
            bl = ((Thread)object).isInterrupted();
            if (!bl) {
                object = this.a;
                if (object != null) {
                    bl = true;
                } else {
                    bl = false;
                    object = null;
                }
                String string2 = "handler should not be null!";
                cm.b.a(bl, string2);
                object = this.a;
                ((Handler)object).sendMessage(message);
            }
        } else {
            this.g(message);
        }
    }

    public boolean j() {
        return this.c;
    }

    public boolean k() {
        return this.b;
    }

    public void l() {
        bm.a.a.d("HttpCallbackImpl", "Request got cancelled");
    }

    public abstract void m(int var1, byte[] var2, Throwable var3);

    public void n() {
    }

    public void o() {
        bm.a.a.d("HttpCallbackImpl", "Request got onPaused");
    }

    public void p(long l8, long l9) {
        double d9;
        c c9 = bm.a.a;
        Long l10 = l8;
        Long l11 = l9;
        long l12 = 0L;
        double d10 = 0.0;
        long l13 = l9 == l12 ? 0 : (l9 < l12 ? -1 : 1);
        if (l13 > 0) {
            d9 = l8;
            l12 = 0x3FF0000000000000L;
            d10 = 1.0;
            d9 *= d10;
            double d11 = l9;
            d9 /= d11;
            l9 = 4636737291354636288L;
            d11 = 100.0;
            d9 *= d11;
        } else {
            l8 = -4616189618054758400L;
            d9 = -1.0;
        }
        Object object = d9;
        Object[] objectArray = new Object[]{l10, l11, object};
        object = String.format("Progress %d from %d (%2.0f%%)", objectArray);
        c9.v("HttpCallbackImpl", (String)object);
    }

    public void q(int n8) {
        c c9 = bm.a.a;
        Object object = n8;
        Object[] objectArray = new Object[]{object};
        object = String.format("Request retry no. %d", objectArray);
        c9.d("HttpCallbackImpl", (String)object);
    }

    public void r() {
    }

    public abstract void s(int var1, byte[] var2);

    public void t(Throwable throwable) {
        bm.a.a.e("HttpCallbackImpl", "User-space exception detected!", throwable);
        RuntimeException runtimeException = new RuntimeException(throwable);
        throw runtimeException;
    }

    public void u() {
        Message message = this.f(7, null);
        this.i(message);
    }

    public void v(int n8, byte[] byArray) {
        Object object = n8;
        Object[] objectArray = new Object[]{object, byArray};
        object = this.f(0, objectArray);
        this.i((Message)object);
    }
}

