package com.transsion.postdetail.layer;

import android.os.Handler;
import android.os.HandlerThread;

/* compiled from: source */
public final class SystemTimeManager {
    /* access modifiers changed from: private */

    /* renamed from: a  reason: collision with root package name */
    public Handler f57777a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public a f57778b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f57779c;

    /* renamed from: d  reason: collision with root package name */
    private final HandlerThread f57780d;

    /* renamed from: e  reason: collision with root package name */
    private final Runnable f57781e = new SystemTimeManager$mTrackingRunnable$1(this);

    /* compiled from: source */
    public interface a {
        long a();
    }

    public SystemTimeManager(a aVar) {
        HandlerThread handlerThread = new HandlerThread("SystemTimeManager");
        this.f57780d = handlerThread;
        handlerThread.start();
        this.f57777a = new Handler(handlerThread.getLooper());
        this.f57778b = aVar;
    }

    public final void c() {
        e();
        this.f57779c = false;
        Handler handler = this.f57777a;
        if (handler != null) {
            handler.removeCallbacksAndMessages((Object) null);
        }
        this.f57777a = null;
        this.f57778b = null;
        this.f57780d.quitSafely();
    }

    public final void d() {
        if (!this.f57779c) {
            this.f57779c = true;
            Handler handler = this.f57777a;
            if (handler != null) {
                handler.removeCallbacks(this.f57781e);
            }
            Handler handler2 = this.f57777a;
            if (handler2 != null) {
                handler2.post(this.f57781e);
            }
        }
    }

    public final void e() {
        if (this.f57779c) {
            this.f57779c = false;
            Handler handler = this.f57777a;
            if (handler != null) {
                handler.removeCallbacks(this.f57781e);
            }
        }
    }
}
