/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.util;

import android.content.Context;
import android.net.wifi.WifiManager;
import android.os.PowerManager;
import com.blankj.utilcode.util.Utils;
import com.transsion.transfer.wifi.util.g;
import kotlin.jvm.internal.Intrinsics;

public final class f {
    public static final f a;
    private static WifiManager.WifiLock b;
    private static PowerManager.WakeLock c;

    static {
        f f9;
        a = f9 = new f();
    }

    private f() {
    }

    private final String b() {
        String string2 = f.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void a() {
        Exception exception2;
        block5: {
            boolean bl;
            int n8;
            String string2;
            String string3;
            Object object;
            block4: {
                try {
                    object = b;
                    string3 = "MB:Wifi-Connect";
                    if (object != null) break block4;
                    object = Utils.a();
                    object = ((Context)object).getApplicationContext();
                    string2 = "wifi";
                    object = ((Context)object).getSystemService(string2);
                    string2 = "null cannot be cast to non-null type android.net.wifi.WifiManager";
                    Intrinsics.f(object, string2);
                    object = (WifiManager)object;
                    n8 = 3;
                    b = object = ((WifiManager)object).createWifiLock(n8, string3);
                }
                catch (Exception exception2) {
                    break block5;
                }
            }
            if ((object = c) == null) {
                object = Utils.a();
                string2 = "power";
                object = ((Context)object).getSystemService(string2);
                string2 = "null cannot be cast to non-null type android.os.PowerManager";
                Intrinsics.f(object, string2);
                object = (PowerManager)object;
                n8 = 1;
                c = object = ((PowerManager)object).newWakeLock(n8, string3);
            }
            if ((object = b) != null && !(bl = ((WifiManager.WifiLock)object).isHeld()) && (object = b) != null) {
                ((WifiManager.WifiLock)object).acquire();
            }
            if ((object = c) == null) return;
            bl = ((PowerManager.WakeLock)object).isHeld();
            if (bl) return;
            object = c;
            if (object == null) return;
            long l8 = 600000L;
            ((PowerManager.WakeLock)object).acquire(l8);
            return;
        }
        exception2.printStackTrace();
    }

    public final void c() {
        CharSequence charSequence;
        boolean bl;
        Object object = b;
        int n8 = 2;
        boolean bl2 = true;
        if (object != null && (bl = ((WifiManager.WifiLock)object).isHeld()) == bl2) {
            object = b;
            if (object != null) {
                ((WifiManager.WifiLock)object).release();
            }
            b = null;
            object = g.a;
            charSequence = this.b();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)charSequence);
            stringBuilder.append(" --> release() --> mWifiLock?.release() --> success");
            charSequence = stringBuilder.toString();
            g.b((g)object, (String)charSequence, false, n8, null);
        }
        if ((object = c) != null && (bl = ((PowerManager.WakeLock)object).isHeld()) == bl2) {
            object = c;
            if (object != null) {
                ((PowerManager.WakeLock)object).release();
            }
            c = null;
            object = g.a;
            String string2 = this.b();
            charSequence = new StringBuilder();
            ((StringBuilder)charSequence).append(string2);
            ((StringBuilder)charSequence).append(" --> release() --> mWakeLock?.release() --> success");
            string2 = ((StringBuilder)charSequence).toString();
            g.b((g)object, string2, false, n8, null);
        }
    }
}

