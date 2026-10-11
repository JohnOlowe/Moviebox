/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.gslb.misc;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Looper;
import com.transsion.gslb.misc.AdvertisingIdClient$AdInfo;
import com.transsion.gslb.misc.AdvertisingIdClient$AdvertisingConnection;
import com.transsion.gslb.misc.AdvertisingIdClient$AdvertisingInterface;
import java.io.IOException;

public class AdvertisingIdClient {
    /*
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public static AdvertisingIdClient$AdInfo getAdvertisingIdInfo(Context object) {
        block8: {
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
            if (bl2) {
                Throwable throwable2;
                block7: {
                    try {
                        object2 = ((AdvertisingIdClient$AdvertisingConnection)object3).getBinder();
                        if (object2 != null) {
                            AdvertisingIdClient$AdvertisingInterface advertisingIdClient$AdvertisingInterface = new AdvertisingIdClient$AdvertisingInterface((IBinder)object2);
                            String string3 = advertisingIdClient$AdvertisingInterface.getId();
                            bl = advertisingIdClient$AdvertisingInterface.isLimitAdTrackingEnabled(bl);
                            object2 = new AdvertisingIdClient$AdInfo(string3, bl);
                            ((Context)object).unbindService((ServiceConnection)object3);
                            return object2;
                        }
                    }
                    catch (Throwable throwable2) {
                        break block7;
                    }
                    catch (Exception exception) {
                        throw exception;
                    }
                    ((Context)object).unbindService((ServiceConnection)object3);
                    break block8;
                }
                ((Context)object).unbindService((ServiceConnection)object3);
                throw throwable2;
            }
        }
        object = new IOException("Google Play connection failed");
        throw object;
    }
}

