/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.future;

import com.transsion.transfer.androidasync.future.a;
import com.transsion.transfer.androidasync.future.c;
import com.transsion.transfer.androidasync.future.d;
import com.transsion.transfer.androidasync.future.e;
import com.transsion.transfer.androidasync.future.f;
import com.transsion.transfer.androidasync.future.g;
import com.transsion.transfer.androidasync.future.n;
import com.transsion.transfer.androidasync.future.o;
import com.transsion.transfer.androidasync.future.p;
import com.transsion.transfer.androidasync.future.q;
import com.transsion.transfer.androidasync.future.r;
import com.transsion.transfer.androidasync.future.s;
import com.transsion.transfer.androidasync.future.t;
import com.transsion.transfer.androidasync.future.u;
import com.transsion.transfer.androidasync.future.v;
import com.transsion.transfer.androidasync.future.w$a;
import com.transsion.transfer.androidasync.future.w$b;
import com.transsion.transfer.androidasync.future.x;
import com.transsion.transfer.androidasync.future.y;
import com.transsion.transfer.androidasync.future.z;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public class w
extends n
implements c {
    private com.transsion.transfer.androidasync.c a;
    private Exception b;
    private Object c;
    private boolean d;
    private w$a e;

    public w() {
    }

    public w(Object object) {
        this.J(object);
    }

    private static /* synthetic */ f A(y object, Object object2) {
        object = object.then(object2);
        w w8 = new w(object);
        return w8;
    }

    private f F(f f9, w$b object) {
        this.setParent(f9);
        w w8 = new w();
        boolean bl = f9 instanceof w;
        if (bl) {
            f9 = (w)f9;
            p p8 = new p(this, w8);
            ((w)f9).D((w$b)object, p8);
        } else {
            object = new q(this, w8);
            f9.f((g)object);
        }
        return w8;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean I(Exception object, Object object2, w$b w$b) {
        synchronized (this) {
            try {
                boolean bl = super.setComplete();
                if (!bl) {
                    return false;
                }
                this.c = object2;
                this.b = object;
                this.B();
                object = this.s();
                // MONITOREXIT @DISABLED, blocks:[0, 2] lbl11 : MonitorExitStatement: MONITOREXIT : this
                this.r(w$b, (w$a)object);
                return true;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public static /* synthetic */ void b(w w8, w w9, Exception exception, Object object) {
        w8.x(w9, exception, object);
    }

    public static /* synthetic */ void c(w w8, z z8, Exception exception, Object object, w$b b9) {
        w.z(w8, z8, exception, object, b9);
    }

    public static /* synthetic */ f d(d d9, Exception exception) {
        return w.t(d9, exception);
    }

    public static /* synthetic */ void g(g g9, Exception exception, Object object, w$b b9) {
        g9.a(exception, object);
    }

    public static /* synthetic */ void i(w w8, e e9, Exception exception, Object object, w$b b9) {
        w.u(w8, e9, exception, object, b9);
    }

    public static /* synthetic */ f k(y y8, Object object) {
        return w.A(y8, object);
    }

    public static /* synthetic */ void l(w w8, w w9, Exception exception, Object object, w$b b9) {
        w8.w(w9, exception, object, b9);
    }

    public static /* synthetic */ void m(x x8, w w8, Exception exception, Object object, w$b b9) {
        w.y(x8, w8, exception, object, b9);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private boolean n(boolean bl) {
        Object object;
        boolean bl2 = super.cancel();
        if (!bl2) {
            return false;
        }
        synchronized (this) {
            object = new CancellationException();
            this.b = object;
            this.B();
            object = this.s();
            this.d = bl;
        }
        this.r(null, (w$a)object);
        return true;
    }

    private Object q() {
        Exception exception = this.b;
        if (exception == null) {
            return this.c;
        }
        Exception exception2 = this.b;
        exception = new ExecutionException(exception2);
        throw exception;
    }

    private void r(w$b w$b, w$a object) {
        boolean bl = this.d;
        if (bl) {
            return;
        }
        if (object == null) {
            return;
        }
        if (w$b == null) {
            w$b = new w$b();
            bl = true;
        } else {
            bl = false;
        }
        w$b.c = object;
        w$b.a = object = this.b;
        w$b.b = object = this.c;
        if (bl) {
            w$b.a();
        }
    }

    private w$a s() {
        w$a w$a = this.e;
        this.e = null;
        return w$a;
    }

    private static /* synthetic */ f t(d object, Exception exception) {
        object.a(exception);
        object = new w(null);
        return object;
    }

    private static /* synthetic */ void u(w w8, e object, Exception exception, Object object2, w$b b9) {
        if (exception == null) {
            w8.I(exception, object2, b9);
            return;
        }
        try {
            object = object.a(exception);
            w8.F((f)object, b9);
        }
        catch (Exception exception2) {
            w8.I(exception2, null, b9);
            return;
        }
    }

    private /* synthetic */ void w(w w8, Exception exception, Object object, w$b b9) {
        boolean bl = this.I(exception, object, b9);
        if (bl) {
            bl = false;
            exception = null;
        } else {
            exception = new CancellationException();
        }
        w8.I(exception, object, b9);
    }

    private /* synthetic */ void x(w w8, Exception exception, Object object) {
        CancellationException cancellationException = null;
        boolean bl = this.I(exception, object, null);
        if (!bl) {
            cancellationException = new CancellationException();
        }
        w8.G(cancellationException);
    }

    private static /* synthetic */ void y(x x8, w w8, Exception exception, Object object, w$b b9) {
        if (exception == null) {
            try {
                x8.a(object);
            }
            catch (Exception exception2) {
                // empty catch block
            }
        }
        w8.I(exception, object, b9);
    }

    private static /* synthetic */ void z(w w8, z object, Exception exception, Object object2, w$b b9) {
        if (exception != null) {
            w8.I(exception, null, b9);
            return;
        }
        try {
            object = object.then(object2);
            w8.F((f)object, b9);
        }
        catch (Exception exception2) {
            w8.I(exception2, null, b9);
            return;
        }
    }

    void B() {
        com.transsion.transfer.androidasync.c c9 = this.a;
        if (c9 != null) {
            c9.b();
            c9 = null;
            this.a = null;
        }
    }

    public w C() {
        super.reset();
        this.c = null;
        this.b = null;
        this.a = null;
        this.e = null;
        this.d = false;
        return this;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void D(w$b w$b, w$a w$a) {
        synchronized (this) {
            try {
                this.e = w$a;
                boolean bl = this.isDone();
                if (!bl && !(bl = this.isCancelled())) {
                    return;
                }
                w$a = this.s();
                // MONITOREXIT @DISABLED, blocks:[0, 2] lbl9 : MonitorExitStatement: MONITOREXIT : this
                this.r(w$b, w$a);
                return;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public f E(f f9) {
        return this.F(f9, null);
    }

    public boolean G(Exception exception) {
        return this.I(exception, null, null);
    }

    public boolean H(Exception exception, Object object) {
        return this.I(exception, object, null);
    }

    public boolean J(Object object) {
        return this.I(null, object, null);
    }

    public f a(z z8) {
        w w8 = new w();
        w8.setParent(this);
        s s8 = new s(w8, z8);
        this.D(null, s8);
        return w8;
    }

    public boolean cancel() {
        boolean bl = this.d;
        return this.n(bl);
    }

    public boolean cancel(boolean bl) {
        return this.cancel();
    }

    public f e(d d9) {
        t t8 = new t(d9);
        return this.p(t8);
    }

    public void f(g g9) {
        if (g9 == null) {
            this.D(null, null);
        } else {
            o o8 = new o(g9);
            this.D(null, o8);
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Object get() {
        synchronized (this) {
            try {
                boolean bl = this.isCancelled();
                if (bl) return this.q();
                bl = this.isDone();
                if (bl) return this.q();
                com.transsion.transfer.androidasync.c c9 = this.o();
                // MONITOREXIT @DISABLED, blocks:[0, 2] lbl8 : MonitorExitStatement: MONITOREXIT : this
                c9.a();
                return this.q();
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public Object get(long l8, TimeUnit timeUnit) {
        synchronized (this) {
            try {
                boolean bl = this.isCancelled();
                if (bl) return this.q();
                bl = this.isDone();
                if (bl) return this.q();
                com.transsion.transfer.androidasync.c c9 = this.o();
                // MONITOREXIT @DISABLED, blocks:[0, 2] lbl8 : MonitorExitStatement: MONITOREXIT : this
                boolean bl2 = c9.c(l8, timeUnit);
                if (bl2) {
                    return this.q();
                }
                TimeoutException timeoutException = new TimeoutException();
                throw timeoutException;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    public f h(y y8) {
        r r8 = new r(y8);
        return this.a(r8);
    }

    public f j(x x8) {
        w w8 = new w();
        w8.setParent(this);
        v v8 = new v(x8, w8);
        this.D(null, v8);
        return w8;
    }

    com.transsion.transfer.androidasync.c o() {
        com.transsion.transfer.androidasync.c c9 = this.a;
        if (c9 == null) {
            this.a = c9 = new com.transsion.transfer.androidasync.c();
        }
        return this.a;
    }

    public f p(e e9) {
        w w8 = new w();
        w8.setParent(this);
        u u8 = new u(w8, e9);
        this.D(null, u8);
        return w8;
    }

    public boolean setComplete() {
        return this.J(null);
    }

    public boolean setParent(a a9) {
        return super.setParent(a9);
    }
}

