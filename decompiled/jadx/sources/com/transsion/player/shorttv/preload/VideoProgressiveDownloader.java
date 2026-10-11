package com.transsion.player.shorttv.preload;

import androidx.media3.common.PriorityTaskManager;
import androidx.media3.common.t;
import androidx.media3.common.util.RunnableFutureTask;
import androidx.media3.common.util.a1;
import androidx.media3.datasource.cache.a;
import androidx.media3.datasource.cache.i;
import androidx.media3.exoplayer.offline.o;
import java.io.IOException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import w1.h;

/* compiled from: source */
public final class VideoProgressiveDownloader implements o {

    /* renamed from: a  reason: collision with root package name */
    private final Executor f57390a;

    /* renamed from: b  reason: collision with root package name */
    private final h f57391b;

    /* renamed from: c  reason: collision with root package name */
    private final a f57392c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public final i f57393d;

    /* renamed from: e  reason: collision with root package name */
    private final PriorityTaskManager f57394e;

    /* renamed from: f  reason: collision with root package name */
    private o.a f57395f;

    /* renamed from: g  reason: collision with root package name */
    private volatile RunnableFutureTask f57396g;

    /* renamed from: h  reason: collision with root package name */
    private volatile boolean f57397h;

    public VideoProgressiveDownloader(t tVar, a.c cVar, Executor executor) {
        this.f57390a = (Executor) androidx.media3.common.util.a.e(executor);
        androidx.media3.common.util.a.e(tVar.f11553b);
        h a11 = new h.b().i(tVar.f11553b.f11645a).f(tVar.f11553b.f11649e).b(4).a();
        this.f57391b = a11;
        a c11 = cVar.c();
        this.f57392c = c11;
        this.f57393d = new i(c11, a11, (byte[]) null, new r(this));
        this.f57394e = cVar.h();
    }

    /* access modifiers changed from: private */
    public void d(long j11, long j12, long j13) {
        float f11;
        o.a aVar = this.f57395f;
        if (aVar != null) {
            if (j11 == -1 || j11 == 0) {
                f11 = -1.0f;
            } else {
                f11 = (((float) j12) * 100.0f) / ((float) j11);
            }
            aVar.onProgress(j11, j12, f11);
        }
    }

    public void a(o.a aVar) {
        this.f57395f = aVar;
        PriorityTaskManager priorityTaskManager = this.f57394e;
        if (priorityTaskManager != null) {
            priorityTaskManager.a(-4000);
        }
        boolean z10 = false;
        while (!z10) {
            try {
                if (this.f57397h) {
                    break;
                }
                this.f57396g = new RunnableFutureTask<Void, IOException>() {
                    /* access modifiers changed from: protected */
                    public void cancelWork() {
                        VideoProgressiveDownloader.this.f57393d.b();
                    }

                    /* access modifiers changed from: protected */
                    public Void doWork() throws IOException {
                        VideoProgressiveDownloader.this.f57393d.a();
                        return null;
                    }
                };
                PriorityTaskManager priorityTaskManager2 = this.f57394e;
                if (priorityTaskManager2 != null) {
                    priorityTaskManager2.b(-4000);
                }
                this.f57390a.execute(this.f57396g);
                this.f57396g.get();
                z10 = true;
            } catch (ExecutionException e11) {
                Throwable th2 = (Throwable) androidx.media3.common.util.a.e(e11.getCause());
                if (!(th2 instanceof PriorityTaskManager.PriorityTooLowException)) {
                    if (!(th2 instanceof IOException)) {
                        a1.m1(th2);
                    } else {
                        throw ((IOException) th2);
                    }
                }
            } catch (Throwable th3) {
                ((RunnableFutureTask) androidx.media3.common.util.a.e(this.f57396g)).blockUntilFinished();
                PriorityTaskManager priorityTaskManager3 = this.f57394e;
                if (priorityTaskManager3 != null) {
                    priorityTaskManager3.d(-4000);
                }
                throw th3;
            }
        }
        ((RunnableFutureTask) androidx.media3.common.util.a.e(this.f57396g)).blockUntilFinished();
        PriorityTaskManager priorityTaskManager4 = this.f57394e;
        if (priorityTaskManager4 != null) {
            priorityTaskManager4.d(-4000);
        }
    }

    public void cancel() {
        this.f57397h = true;
        RunnableFutureTask runnableFutureTask = this.f57396g;
        if (runnableFutureTask != null) {
            runnableFutureTask.cancel(true);
        }
    }

    public void remove() {
    }
}
