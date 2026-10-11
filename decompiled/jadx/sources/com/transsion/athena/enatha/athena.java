package com.transsion.athena.enatha;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.transsion.athena.data.TrackData;

/* compiled from: source */
public abstract class athena {

    /* renamed from: a  reason: collision with root package name */
    protected Context f52022a;

    /* renamed from: b  reason: collision with root package name */
    protected Handler f52023b;

    public athena(Context context) {
        this.f52022a = context;
    }

    public void a() {
    }

    public abstract void a(Message message, long j11);

    public abstract void a(Runnable runnable);

    public abstract void a(Runnable runnable, long j11);

    public abstract void a(String str, TrackData trackData, long j11);

    public Handler b() {
        return this.f52023b;
    }

    public boolean c() {
        return true;
    }

    public void a(int i11) {
    }

    public void d() {
    }

    public void e() {
    }
}
