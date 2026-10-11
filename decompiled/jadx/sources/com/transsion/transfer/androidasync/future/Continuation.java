package com.transsion.transfer.androidasync.future;

import bv.c;
import java.util.LinkedList;

/* compiled from: source */
public class Continuation extends n implements c, Runnable, a {
    bv.a callback;
    Runnable cancelCallback;
    private boolean inNext;
    LinkedList<c> mCallbacks;
    boolean started;
    /* access modifiers changed from: private */
    public boolean waiting;

    /* compiled from: source */
    class a implements bv.a {

        /* renamed from: a  reason: collision with root package name */
        boolean f67344a;

        a() {
        }

        public void g(Exception exc) {
            if (!this.f67344a) {
                this.f67344a = true;
                Continuation.this.waiting = false;
                if (exc == null) {
                    Continuation.this.next();
                } else {
                    Continuation.this.reportCompleted(exc);
                }
            }
        }
    }

    /* compiled from: source */
    class b implements c {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ c f67346a;

        b(c cVar) {
            this.f67346a = cVar;
        }

        public void onContinue(Continuation continuation, bv.a aVar) {
            this.f67346a.get();
            aVar.g((Exception) null);
        }
    }

    public Continuation() {
        this((bv.a) null);
    }

    private c hook(c cVar) {
        if (cVar instanceof b) {
            ((b) cVar).setParent(this);
        }
        return cVar;
    }

    /* access modifiers changed from: private */
    public void next() {
        if (!this.inNext) {
            while (this.mCallbacks.size() > 0 && !this.waiting && !isDone() && !isCancelled()) {
                c remove = this.mCallbacks.remove();
                try {
                    this.inNext = true;
                    this.waiting = true;
                    remove.onContinue(this, wrap());
                } catch (Exception e11) {
                    reportCompleted(e11);
                } catch (Throwable th2) {
                    this.inNext = false;
                    throw th2;
                }
                this.inNext = false;
            }
            if (!this.waiting && !isDone() && !isCancelled()) {
                reportCompleted((Exception) null);
            }
        }
    }

    private bv.a wrap() {
        return new a();
    }

    public Continuation add(c cVar) {
        this.mCallbacks.add(hook(cVar));
        return this;
    }

    public boolean cancel() {
        if (!super.cancel()) {
            return false;
        }
        Runnable runnable = this.cancelCallback;
        if (runnable == null) {
            return true;
        }
        runnable.run();
        return true;
    }

    public bv.a getCallback() {
        return this.callback;
    }

    public Runnable getCancelCallback() {
        return this.cancelCallback;
    }

    public Continuation insert(c cVar) {
        this.mCallbacks.add(0, hook(cVar));
        return this;
    }

    public void onContinue(Continuation continuation, bv.a aVar) throws Exception {
        setCallback(aVar);
        start();
    }

    /* access modifiers changed from: package-private */
    public void reportCompleted(Exception exc) {
        bv.a aVar;
        if (setComplete() && (aVar = this.callback) != null) {
            aVar.g(exc);
        }
    }

    public void run() {
        start();
    }

    public void setCallback(bv.a aVar) {
        this.callback = aVar;
    }

    public void setCancelCallback(Runnable runnable) {
        this.cancelCallback = runnable;
    }

    public Continuation start() {
        if (!this.started) {
            this.started = true;
            next();
            return this;
        }
        throw new IllegalStateException("already started");
    }

    public Continuation(bv.a aVar) {
        this(aVar, (Runnable) null);
    }

    public Continuation add(c cVar) {
        cVar.setParent(this);
        add((c) new b(cVar));
        return this;
    }

    public void setCancelCallback(final a aVar) {
        if (aVar == null) {
            this.cancelCallback = null;
        } else {
            this.cancelCallback = new Runnable() {
                public void run() {
                    aVar.cancel();
                }
            };
        }
    }

    public Continuation(bv.a aVar, Runnable runnable) {
        this.mCallbacks = new LinkedList<>();
        this.cancelCallback = runnable;
        this.callback = aVar;
    }
}
