/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.api.gateway.utils;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import com.transsion.api.gateway.utils.AdvertisingIdClient$AdInfo;
import com.transsion.api.gateway.utils.AdvertisingIdClient$AdvertisingConnection;
import com.transsion.api.gateway.utils.AdvertisingIdClient$AdvertisingInterface;
import java.io.IOException;

public class AdvertisingIdClient {
    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Loose catch block
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static AdvertisingIdClient$AdInfo getAdvertisingIdInfo(Context object) {
        Throwable throwable2222222;
        Object object2;
        Object object3 = Looper.myLooper();
        if (object3 == (object2 = Looper.getMainLooper())) {
            object = new IllegalStateException("Cannot be called from the main thread");
            throw object;
        }
        ((Context)object).getPackageManager().getPackageInfo("com.android.vending", 0);
        object3 = new AdvertisingIdClient$AdvertisingConnection(null);
        object2 = new Intent("com.google.android.gms.ads.identifier.service.START");
        String string2 = "com.google.android.gms";
        ((Intent)object2).setPackage(string2);
        boolean bl = true;
        boolean bl2 = ((Context)object).bindService((Intent)object2, (ServiceConnection)object3, bl ? 1 : 0);
        if (!bl2) {
            object = new IOException("Google Play connection failed");
            throw object;
        }
        Object object4 = ((AdvertisingIdClient$AdvertisingConnection)object3).getBinder();
        object2 = new AdvertisingIdClient$AdvertisingInterface((IBinder)object4);
        String string3 = ((AdvertisingIdClient$AdvertisingInterface)object2).getId();
        bl2 = ((AdvertisingIdClient$AdvertisingInterface)object2).isLimitAdTrackingEnabled(bl);
        object4 = new AdvertisingIdClient$AdInfo(string3, bl2);
        ((Context)object).unbindService((ServiceConnection)object3);
        return object4;
        {
            catch (Throwable throwable2222222) {
            }
            catch (Exception exception) {}
            {
                throw exception;
            }
        }
        ((Context)object).unbindService((ServiceConnection)object3);
        throw throwable2222222;
    }
}

