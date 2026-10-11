/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.androidasync.future;

import com.transsion.transfer.androidasync.future.Continuation$1;
import com.transsion.transfer.androidasync.future.Continuation$a;
import com.transsion.transfer.androidasync.future.Continuation$b;
import com.transsion.transfer.androidasync.future.a;
import com.transsion.transfer.androidasync.future.b;
import com.transsion.transfer.androidasync.future.c;
import com.transsion.transfer.androidasync.future.n;
import java.util.LinkedList;

public class Continuation
extends n
implements bv.c,
Runnable,
a {
    bv.a callback;
    Runnable cancelCallback;
    private boolean inNext;
    LinkedList mCallbacks;
    boolean started;
    private boolean waiting;

    public Continuation() {
        this(null);
    }

    public Continuation(bv.a a9) {
        this(a9, null);
    }

    public Continuation(bv.a a9, Runnable runnable2) {
        LinkedList linkedList;
        this.mCallbacks = linkedList = new LinkedList();
        this.cancelCallback = runnable2;
        this.callback = a9;
    }

    static /* bridge */ /* synthetic */ void b(Continuation continuation, boolean bl) {
        continuation.waiting = bl;
    }

    static /* bridge */ /* synthetic */ void c(Continuation continuation) {
        continuation.next();
    }

    private bv.c hook(bv.c c9) {
        boolean bl = c9 instanceof b;
        if (bl) {
            Object object = c9;
            object = (b)((Object)c9);
            object.setParent(this);
        }
        return c9;
    }

    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private void next() {
        var1_1 = this.inNext;
        if (var1_1 != 0) {
            return;
        }
        block4: while ((var1_1 = (var2_2 = this.mCallbacks).size()) > 0 && (var1_1 = (int)this.waiting) == 0 && (var1_1 = (int)this.isDone()) == 0 && (var1_1 = (int)this.isCancelled()) == 0) {
            var2_2 = (bv.c)this.mCallbacks.remove();
            var3_5 = true;
            this.inNext = var3_5;
            this.waiting = var3_5;
            var4_6 = this.wrap();
            var2_2.onContinue(this, var4_6);
lbl12:
            // 2 sources

            while (true) {
                this.inNext = false;
                continue block4;
                break;
            }
            {
                catch (Throwable var2_3) {
                }
                catch (Exception var2_4) {}
                {
                    this.reportCompleted(var2_4);
                    ** continue;
                }
            }
            this.inNext = false;
            throw var2_3;
        }
        var1_1 = (int)this.waiting;
        if (var1_1 != 0) {
            return;
        }
        var1_1 = (int)this.isDone();
        if (var1_1 != 0) {
            return;
        }
        var1_1 = (int)this.isCancelled();
        if (var1_1 != 0) {
            return;
        }
        this.reportCompleted(null);
    }

    private bv.a wrap() {
        Continuation$a continuation$a = new Continuation$a(this);
        return continuation$a;
    }

    public Continuation add(bv.c c9) {
        LinkedList linkedList = this.mCallbacks;
        c9 = this.hook(c9);
        linkedList.add(c9);
        return this;
    }

    public Continuation add(c c9) {
        c9.setParent(this);
        Continuation$b continuation$b = new Continuation$b(this, c9);
        this.add(continuation$b);
        return this;
    }

    public boolean cancel() {
        boolean bl = super.cancel();
        if (!bl) {
            return false;
        }
        Runnable runnable2 = this.cancelCallback;
        if (runnable2 != null) {
            runnable2.run();
        }
        return true;
    }

    public bv.a getCallback() {
        return this.callback;
    }

    public Runnable getCancelCallback() {
        return this.cancelCallback;
    }

    public Continuation insert(bv.c c9) {
        LinkedList linkedList = this.mCallbacks;
        c9 = this.hook(c9);
        linkedList.add(0, c9);
        return this;
    }

    public void onContinue(Continuation continuation, bv.a a9) {
        this.setCallback(a9);
        this.start();
    }

    void reportCompleted(Exception exception) {
        boolean bl = this.setComplete();
        if (!bl) {
            return;
        }
        bv.a a9 = this.callback;
        if (a9 != null) {
            a9.g(exception);
        }
    }

    public void run() {
        this.start();
    }

    public void setCallback(bv.a a9) {
        this.callback = a9;
    }

    public void setCancelCallback(a a9) {
        if (a9 == null) {
            this.cancelCallback = null;
            return;
        }
        Continuation$1 continuation$1 = new Continuation$1(this, a9);
        this.cancelCallback = continuation$1;
    }

    public void setCancelCallback(Runnable runnable2) {
        this.cancelCallback = runnable2;
    }

    public Continuation start() {
        boolean bl = this.started;
        if (!bl) {
            this.started = true;
            this.next();
            return this;
        }
        IllegalStateException illegalStateException = new IllegalStateException("already started");
        throw illegalStateException;
    }
}

