package com.transsion.transfer.wifi.util;

import android.net.wifi.WifiManager;
import android.os.PowerManager;
import com.blankj.utilcode.util.Utils;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class f {

    /* renamed from: a  reason: collision with root package name */
    public static final f f68102a = new f();

    /* renamed from: b  reason: collision with root package name */
    private static WifiManager.WifiLock f68103b;

    /* renamed from: c  reason: collision with root package name */
    private static PowerManager.WakeLock f68104c;

    private f() {
    }

    private final String b() {
        String simpleName = f.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public final void a() {
        PowerManager.WakeLock wakeLock;
        WifiManager.WifiLock wifiLock;
        try {
            if (f68103b == null) {
                Object systemService = Utils.a().getApplicationContext().getSystemService("wifi");
                Intrinsics.f(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
                f68103b = ((WifiManager) systemService).createWifiLock(3, "MB:Wifi-Connect");
            }
            if (f68104c == null) {
                Object systemService2 = Utils.a().getSystemService("power");
                Intrinsics.f(systemService2, "null cannot be cast to non-null type android.os.PowerManager");
                f68104c = ((PowerManager) systemService2).newWakeLock(1, "MB:Wifi-Connect");
            }
            WifiManager.WifiLock wifiLock2 = f68103b;
            if (!(wifiLock2 == null || wifiLock2.isHeld() || (wifiLock = f68103b) == null)) {
                wifiLock.acquire();
            }
            PowerManager.WakeLock wakeLock2 = f68104c;
            if (wakeLock2 != null && !wakeLock2.isHeld() && (wakeLock = f68104c) != null) {
                wakeLock.acquire(600000);
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    public final void c() {
        WifiManager.WifiLock wifiLock = f68103b;
        if (wifiLock != null && wifiLock.isHeld()) {
            WifiManager.WifiLock wifiLock2 = f68103b;
            if (wifiLock2 != null) {
                wifiLock2.release();
            }
            f68103b = null;
            g gVar = g.f68105a;
            String b11 = b();
            g.b(gVar, b11 + " --> release() --> mWifiLock?.release() --> success", false, 2, (Object) null);
        }
        PowerManager.WakeLock wakeLock = f68104c;
        if (wakeLock != null && wakeLock.isHeld()) {
            PowerManager.WakeLock wakeLock2 = f68104c;
            if (wakeLock2 != null) {
                wakeLock2.release();
            }
            f68104c = null;
            g gVar2 = g.f68105a;
            String b12 = b();
            g.b(gVar2, b12 + " --> release() --> mWakeLock?.release() --> success", false, 2, (Object) null);
        }
    }
}
