/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.create;

import android.content.Context;
import android.provider.Settings;
import com.blankj.utilcode.util.Utils;
import com.transsion.transfer.wifi.create.WifiCreateManager$createWifi$1;
import com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter;
import com.transsion.transfer.wifi.create.adapter.a;
import com.transsion.transfer.wifi.create.adapter.b;
import com.transsion.transfer.wifi.create.adapter.c;
import com.transsion.transfer.wifi.util.WifiUtils;
import com.transsion.transfer.wifi.util.f;
import com.transsion.transfer.wifi.util.g;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

public final class WifiCreateManager
implements com.transsion.transfer.wifi.create.a {
    public static final WifiCreateManager a;
    private static com.transsion.transfer.wifi.create.a b;
    private static b c;
    private static long d;

    static {
        WifiCreateManager wifiCreateManager;
        a = wifiCreateManager = new WifiCreateManager();
    }

    private WifiCreateManager() {
    }

    public static final /* synthetic */ b c() {
        return c;
    }

    public static final /* synthetic */ b d(WifiCreateManager wifiCreateManager) {
        return wifiCreateManager.i();
    }

    public static final /* synthetic */ void e(com.transsion.transfer.wifi.create.a a9) {
        b = a9;
    }

    public static final /* synthetic */ void f(b b9) {
        c = b9;
    }

    private final String h() {
        String string2 = WifiCreateManager.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    private final b i() {
        Object object = WifiUtils.a;
        boolean bl = ((WifiUtils)object).q();
        int n8 = 2;
        if (bl) {
            object = g.a;
            String string2 = this.h();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> initWifiAdapterWithAndroidVersion() --> wifiManager.isP2pSupported -> P2pWifiAdapter()");
            string2 = stringBuilder.toString();
            g.b((g)object, string2, false, n8, null);
            object = new P2PWifiAdapter();
        } else {
            object = ((Context)Utils.a()).getApplicationContext();
            bl = Settings.System.canWrite((Context)object);
            if (bl) {
                object = g.a;
                String string3 = this.h();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string3);
                stringBuilder.append(" --> initWifiAdapterWithAndroidVersion() --> checkCanWriteSetting(TransBaseApplication.CONTEXT) -> ApWifiAdapter()");
                string3 = stringBuilder.toString();
                g.b((g)object, string3, false, n8, null);
                object = new a();
            } else {
                object = g.a;
                String string4 = this.h();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string4);
                stringBuilder.append(" --> initWifiAdapterWithAndroidVersion() --> else -> LocalHostWifiAdapter()");
                string4 = stringBuilder.toString();
                g.b((g)object, string4, false, n8, null);
                object = new c();
            }
        }
        return object;
    }

    public void a(lv.a a9, long l8) {
        com.transsion.transfer.wifi.create.a a10 = b;
        if (a10 != null) {
            long l9 = System.currentTimeMillis();
            long l10 = d;
            a10.a(a9, l9 -= l10);
        }
    }

    public void b(int n8, long l8) {
        com.transsion.transfer.wifi.create.a a9 = b;
        if (a9 != null) {
            long l9 = System.currentTimeMillis();
            long l10 = d;
            a9.b(n8, l9 -= l10);
        }
        this.j();
    }

    public final void g(lv.a a9, n0 n02, com.transsion.transfer.wifi.create.a a10) {
        Intrinsics.h(a9, "wifiInfoModel");
        Intrinsics.h(n02, "scope");
        Intrinsics.h(a10, "listener");
        WifiCreateManager$createWifi$1 wifiCreateManager$createWifi$1 = new WifiCreateManager$createWifi$1(a10, a9, n02, null);
        i.d(n02, null, null, wifiCreateManager$createWifi$1, 3, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void j() {
        StringBuilder stringBuilder;
        Object object;
        Object object2;
        Object object3;
        int n8;
        block6: {
            Throwable throwable2;
            block5: {
                block4: {
                    block3: {
                        n8 = 2;
                        try {
                            object3 = Result.Companion;
                            b = null;
                            object3 = g.a;
                            object2 = a;
                            object = super.h();
                            stringBuilder = new StringBuilder();
                            stringBuilder.append((String)object);
                            object = " --> releaseWifi() --> \u53d1\u9001\u7aef\u5f00\u59cb\u91ca\u653e\u8d44\u6e90";
                            stringBuilder.append((String)object);
                            object = stringBuilder.toString();
                            g.h((g)object3, (String)object, false, n8, null);
                            object = WifiUtils.a;
                            ((WifiUtils)object).x();
                            object = kv.a.a;
                            ((kv.a)object).b();
                            object = f.a;
                            ((f)object).c();
                            object = c;
                            if (object == null) break block3;
                            ((b)object).f();
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    object2 = super.h();
                    object = new StringBuilder();
                    ((StringBuilder)object).append((String)object2);
                    object2 = " --> releaseWifi() --> wifiAdapter == null";
                    ((StringBuilder)object).append((String)object2);
                    object2 = ((StringBuilder)object).toString();
                    g.b((g)object3, (String)object2, false, n8, null);
                }
                c = null;
                object3 = Unit.a;
                object3 = Result.constructor-impl(object3);
                break block6;
            }
            object2 = Result.Companion;
            object3 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object3 = Result.exceptionOrNull-impl(object3);
        if (object3 == null) {
            return;
        }
        object2 = g.a;
        object = a.h();
        stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        object = " --> releaseWifi() --> exception = ";
        stringBuilder.append((String)object);
        stringBuilder.append(object3);
        object3 = stringBuilder.toString();
        g.d((g)object2, (String)object3, false, n8, null);
    }

    public void onStart() {
        long l8;
        d = l8 = System.currentTimeMillis();
        kv.c.a.k();
        com.transsion.transfer.wifi.create.a a9 = b;
        if (a9 != null) {
            a9.onStart();
        }
    }
}

