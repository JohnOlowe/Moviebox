package com.transsion.athena.hatnea;

import android.os.Handler;
import androidx.annotation.NonNull;

/* compiled from: source */
public abstract class anateh implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    protected Handler f52062a;

    /* renamed from: b  reason: collision with root package name */
    protected Thread f52063b;

    protected anateh() {
    }

    /* access modifiers changed from: protected */
    public abstract void a();

    public String b() {
        return "Task-Athena-" + c();
    }

    /* access modifiers changed from: protected */
    public abstract String c();

    public void run() {
        Thread currentThread = Thread.currentThread();
        this.f52063b = currentThread;
        String name = currentThread.getName();
        this.f52063b.setName(b());
        try {
            a();
        } catch (Exception e11) {
            e11.printStackTrace();
        } finally {
            athena.a().b(this);
            this.f52063b.setName(name);
        }
    }

    protected anateh(@NonNull Handler handler) {
        this.f52062a = handler;
    }
}
