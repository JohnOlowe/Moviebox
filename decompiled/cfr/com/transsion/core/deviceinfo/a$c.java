/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.core.deviceinfo;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.transsion.core.deviceinfo.a$a;
import java.util.concurrent.LinkedBlockingQueue;

final class a$c
implements ServiceConnection {
    boolean a = false;
    private final LinkedBlockingQueue b;

    private a$c() {
        LinkedBlockingQueue linkedBlockingQueue;
        this.b = linkedBlockingQueue = new LinkedBlockingQueue(1);
    }

    /* synthetic */ a$c(a$a a$a) {
        this();
    }

    public IBinder a() {
        boolean bl = this.a;
        if (!bl) {
            this.a = true;
            return (IBinder)this.b.take();
        }
        IllegalStateException illegalStateException = new IllegalStateException();
        throw illegalStateException;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onServiceConnected(ComponentName object, IBinder iBinder) {
        try {
            object = this.b;
            int n8 = ((LinkedBlockingQueue)object).size();
            if (n8 != 0) return;
            object = this.b;
            ((LinkedBlockingQueue)object).put(iBinder);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void onServiceDisconnected(ComponentName object) {
        try {
            object = this.b;
        }
        catch (Exception exception) {
            return;
        }
        ((LinkedBlockingQueue)object).clear();
    }
}

