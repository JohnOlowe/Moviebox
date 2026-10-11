/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.enatha;

import android.content.Context;
import android.os.Handler;
import android.os.Message;
import com.transsion.athena.data.TrackData;

public abstract class athena {
    protected Context a;
    protected Handler b;

    public athena(Context context) {
        this.a = context;
    }

    public void a() {
    }

    public void a(int n8) {
    }

    public abstract void a(Message var1, long var2);

    public abstract void a(Runnable var1);

    public abstract void a(Runnable var1, long var2);

    public abstract void a(String var1, TrackData var2, long var3);

    public Handler b() {
        return this.b;
    }

    public boolean c() {
        return true;
    }

    public void d() {
    }

    public void e() {
    }
}

