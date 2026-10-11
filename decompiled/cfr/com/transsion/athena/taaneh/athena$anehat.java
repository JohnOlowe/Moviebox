/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.athena.taaneh;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import java.util.AbstractCollection;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

final class athena$anehat
implements ServiceConnection {
    boolean a = false;
    private final LinkedBlockingQueue b;

    private athena$anehat() {
        LinkedBlockingQueue linkedBlockingQueue;
        this.b = linkedBlockingQueue = new LinkedBlockingQueue(1);
    }

    public IBinder a() {
        boolean bl = this.a;
        if (!bl) {
            this.a = true;
            LinkedBlockingQueue linkedBlockingQueue = this.b;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            return (IBinder)linkedBlockingQueue.poll(10, timeUnit);
        }
        IllegalStateException illegalStateException = new IllegalStateException();
        throw illegalStateException;
    }

    public void onServiceConnected(ComponentName object, IBinder iBinder) {
        block5: {
            object = this.b;
            boolean bl = ((AbstractCollection)object).isEmpty();
            if (!bl) break block5;
            object = this.b;
            try {
                ((LinkedBlockingQueue)object).put(iBinder);
            }
            catch (InterruptedException interruptedException) {
                interruptedException.printStackTrace();
                object = Thread.currentThread();
                ((Thread)object).interrupt();
            }
        }
    }

    public void onServiceDisconnected(ComponentName componentName) {
    }
}

