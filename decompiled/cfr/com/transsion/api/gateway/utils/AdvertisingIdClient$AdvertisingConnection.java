/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import com.transsion.api.gateway.utils.AdvertisingIdClient$1;
import java.util.concurrent.LinkedBlockingQueue;

public final class AdvertisingIdClient$AdvertisingConnection
implements ServiceConnection {
    private final LinkedBlockingQueue queue;
    public boolean retrieved = false;

    private AdvertisingIdClient$AdvertisingConnection() {
        LinkedBlockingQueue linkedBlockingQueue;
        this.queue = linkedBlockingQueue = new LinkedBlockingQueue(1);
    }

    public /* synthetic */ AdvertisingIdClient$AdvertisingConnection(AdvertisingIdClient.1 var1_1) {
        this();
    }

    public IBinder getBinder() {
        boolean bl = this.retrieved;
        if (!bl) {
            this.retrieved = true;
            return (IBinder)this.queue.take();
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
            object = this.queue;
            int n8 = ((LinkedBlockingQueue)object).size();
            if (n8 != 0) return;
            object = this.queue;
            ((LinkedBlockingQueue)object).put(iBinder);
            return;
        }
        catch (Exception exception) {
            return;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onServiceDisconnected(ComponentName object) {
        try {
            object = this.queue;
            int n8 = ((LinkedBlockingQueue)object).size();
            if (n8 <= 0) return;
            object = this.queue;
            ((LinkedBlockingQueue)object).clear();
            return;
        }
        catch (Exception exception) {
            return;
        }
    }
}

