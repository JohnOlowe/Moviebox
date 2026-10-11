package com.transsion.transfer.androidasync;

import java.util.concurrent.Semaphore;

/* compiled from: source */
public final /* synthetic */ class d implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ Runnable f67340a;

    /* renamed from: b  reason: collision with root package name */
    public final /* synthetic */ Semaphore f67341b;

    public /* synthetic */ d(Runnable runnable, Semaphore semaphore) {
        this.f67340a = runnable;
        this.f67341b = semaphore;
    }

    public final void run() {
        AsyncServer.v(this.f67340a, this.f67341b);
    }
}
