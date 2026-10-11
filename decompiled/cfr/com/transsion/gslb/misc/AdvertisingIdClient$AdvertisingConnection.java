/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.gslb.misc;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.transsion.gslb.misc.AdvertisingIdClient$1;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

public final class AdvertisingIdClient$AdvertisingConnection
implements ServiceConnection {
    public final LinkedBlockingQueue queue;
    public boolean retrieved = false;

    public AdvertisingIdClient$AdvertisingConnection() {
        LinkedBlockingQueue linkedBlockingQueue;
        this.queue = linkedBlockingQueue = new LinkedBlockingQueue(1);
    }

    public /* synthetic */ AdvertisingIdClient$AdvertisingConnection(AdvertisingIdClient$1 advertisingIdClient$1) {
        this();
    }

    public IBinder getBinder() {
        boolean bl = this.retrieved;
        if (!bl) {
            this.retrieved = true;
            LinkedBlockingQueue linkedBlockingQueue = this.queue;
            TimeUnit timeUnit = TimeUnit.SECONDS;
            return (IBinder)linkedBlockingQueue.poll(10, timeUnit);
        }
        IllegalStateException illegalStateException = new IllegalStateException();
        throw illegalStateException;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public void onServiceConnected(ComponentName object, IBinder iBinder) {
        try {
            object = this.queue;
        }
        catch (InterruptedException interruptedException) {
            return;
        }
        ((LinkedBlockingQueue)object).put(iBinder);
    }

    public void onServiceDisconnected(ComponentName componentName) {
    }
}

