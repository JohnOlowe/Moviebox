/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.service;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import com.transsion.push.service.JobIntentService$h;

final class JobIntentService$c
extends JobIntentService$h {
    private final Context d;
    private final PowerManager.WakeLock e;
    private final PowerManager.WakeLock f;
    boolean g;
    boolean h;

    JobIntentService$c(Context object, ComponentName object2) {
        super((ComponentName)object2);
        Object object3 = ((Context)object).getApplicationContext();
        this.d = object3;
        object = (PowerManager)((Context)object).getSystemService("power");
        object3 = new StringBuilder();
        String string2 = ((ComponentName)object2).getClassName();
        ((StringBuilder)object3).append(string2);
        ((StringBuilder)object3).append(":launch");
        object3 = ((StringBuilder)object3).toString();
        int n8 = 1;
        this.e = object3 = ((PowerManager)object).newWakeLock(n8, (String)object3);
        ((PowerManager.WakeLock)object3).setReferenceCounted(false);
        object3 = new StringBuilder();
        object2 = ((ComponentName)object2).getClassName();
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(":run");
        object2 = ((StringBuilder)object3).toString();
        this.f = object = ((PowerManager)object).newWakeLock(n8, (String)object2);
        ((PowerManager.WakeLock)object).setReferenceCounted(false);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    void a(Intent object) {
        Intent intent = new Intent((Intent)object);
        object = this.a;
        intent.setComponent((ComponentName)object);
        object = this.d.startService(intent);
        if (object == null) return;
        synchronized (this) {
            try {
                boolean bl = this.g;
                if (bl) return;
                this.g = bl = true;
                bl = this.h;
                if (bl) return;
                object = this.e;
                long l8 = 60000L;
                ((PowerManager.WakeLock)object).acquire(l8);
                return;
            }
            catch (Throwable throwable) {}
            throw throwable;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c() {
        synchronized (this) {
            Throwable throwable2;
            block5: {
                block3: {
                    PowerManager.WakeLock wakeLock;
                    boolean bl;
                    block4: {
                        try {
                            bl = this.h;
                            if (!bl) break block3;
                            bl = this.g;
                            if (!bl) break block4;
                            wakeLock = this.e;
                            long l8 = 60000L;
                            wakeLock.acquire(l8);
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    bl = false;
                    wakeLock = null;
                    this.h = false;
                    wakeLock = this.f;
                    wakeLock.release();
                }
                return;
            }
            throw throwable2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void d() {
        synchronized (this) {
            Throwable throwable2;
            block4: {
                block3: {
                    try {
                        boolean bl = this.h;
                        if (bl) break block3;
                        this.h = bl = true;
                        PowerManager.WakeLock wakeLock = this.f;
                        long l8 = 600000L;
                        wakeLock.acquire(l8);
                        wakeLock = this.e;
                        wakeLock.release();
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                return;
            }
            throw throwable2;
        }
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void e() {
        synchronized (this) {
            Object var1_1 = null;
            this.g = false;
            return;
        }
    }
}

