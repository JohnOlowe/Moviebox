/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect.adapter;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkRequest;
import android.net.NetworkSpecifier;
import android.net.wifi.WifiNetworkSpecifier;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.cloud.tmc.integration.bridge.r;
import com.cloud.tmc.integration.bridge.u;
import com.cloud.tmc.integration.bridge.v;
import com.cloud.tmc.integration.bridge.w;
import com.cloud.tmc.integration.bridge.x;
import com.cloud.tmc.integration.bridge.y;
import com.transsion.transfer.wifi.connect.adapter.BaseWifiConnectAdapter;
import com.transsion.transfer.wifi.connect.adapter.WifiNetworkSpecifierAdapter$a;
import com.transsion.transfer.wifi.connect.adapter.WifiNetworkSpecifierAdapter$b;
import com.transsion.transfer.wifi.connect.adapter.WifiNetworkSpecifierAdapter$doClose$1$1;
import com.transsion.transfer.wifi.connect.adapter.WifiNetworkSpecifierAdapter$doConnect$1;
import com.transsion.transfer.wifi.connect.adapter.e;
import com.transsion.transfer.wifi.util.g;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import lv.a;

public final class WifiNetworkSpecifierAdapter
extends BaseWifiConnectAdapter {
    private final Lazy e;
    private ConnectivityManager.NetworkCallback f;
    private boolean g;
    private final WifiNetworkSpecifierAdapter$b h;

    public WifiNetworkSpecifierAdapter() {
        Object object = new e();
        this.e = object = LazyKt.b((Function0)object);
        this.f = object = new WifiNetworkSpecifierAdapter$a(this);
        this.h = object = new WifiNetworkSpecifierAdapter$b(this);
    }

    public static /* synthetic */ ConnectivityManager l() {
        return WifiNetworkSpecifierAdapter.r();
    }

    public static final /* synthetic */ ConnectivityManager m(WifiNetworkSpecifierAdapter wifiNetworkSpecifierAdapter) {
        return wifiNetworkSpecifierAdapter.q();
    }

    public static final /* synthetic */ WifiNetworkSpecifierAdapter$b n(WifiNetworkSpecifierAdapter wifiNetworkSpecifierAdapter) {
        return wifiNetworkSpecifierAdapter.h;
    }

    public static final /* synthetic */ boolean o(WifiNetworkSpecifierAdapter wifiNetworkSpecifierAdapter) {
        return wifiNetworkSpecifierAdapter.g;
    }

    public static final /* synthetic */ void p(WifiNetworkSpecifierAdapter wifiNetworkSpecifierAdapter, boolean bl) {
        wifiNetworkSpecifierAdapter.g = bl;
    }

    private final ConnectivityManager q() {
        return (ConnectivityManager)this.e.getValue();
    }

    private static final ConnectivityManager r() {
        Object object = ((Context)Utils.a()).getSystemService("connectivity");
        Intrinsics.f(object, "null cannot be cast to non-null type android.net.ConnectivityManager");
        return (ConnectivityManager)object;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void c() {
        StringBuilder stringBuilder;
        CharSequence charSequence;
        Object object;
        Object object2;
        int n8;
        block5: {
            Throwable throwable2;
            block4: {
                block3: {
                    n8 = 2;
                    try {
                        object2 = Result.Companion;
                        object = this.g();
                        if (object == null) break block3;
                        WifiNetworkSpecifierAdapter$doClose$1$1 wifiNetworkSpecifierAdapter$doClose$1$1 = new WifiNetworkSpecifierAdapter$doClose$1$1(this, null);
                        int n9 = 3;
                        charSequence = null;
                        stringBuilder = null;
                        i.d((n0)object, null, null, wifiNetworkSpecifierAdapter$doClose$1$1, n9, null);
                    }
                    catch (Throwable throwable2) {
                        break block4;
                    }
                }
                object2 = this.q();
                object = this.f;
                ((ConnectivityManager)object2).unregisterNetworkCallback((ConnectivityManager.NetworkCallback)object);
                object2 = this.q();
                ((ConnectivityManager)object2).bindProcessToNetwork(null);
                object2 = com.transsion.transfer.wifi.util.g.a;
                object = this.e();
                charSequence = new StringBuilder();
                ((StringBuilder)charSequence).append((String)object);
                object = " --> close() --> end";
                ((StringBuilder)charSequence).append((String)object);
                object = ((StringBuilder)charSequence).toString();
                com.transsion.transfer.wifi.util.g.h((g)object2, (String)object, false, n8, null);
                object2 = Unit.a;
                object2 = Result.constructor-impl(object2);
                break block5;
            }
            object = Result.Companion;
            object2 = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object2 = Result.exceptionOrNull-impl(object2);
        if (object2 == null) {
            return;
        }
        object = com.transsion.transfer.wifi.util.g.a;
        charSequence = this.e();
        stringBuilder = new StringBuilder();
        stringBuilder.append((String)charSequence);
        charSequence = " --> close() --> \u53d1\u751f\u5f02\u5e38 --> it = ";
        stringBuilder.append((String)charSequence);
        stringBuilder.append(object2);
        object2 = stringBuilder.toString();
        com.transsion.transfer.wifi.util.g.d((g)object, (String)object2, false, n8, null);
    }

    public void d() {
        boolean bl;
        Object object = com.transsion.transfer.wifi.util.g.a;
        Object object2 = this.e();
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object2);
        ((StringBuilder)object3).append(" --> connect() --> start connect with WifiNetworkSpecifier --> start ....");
        object2 = ((StringBuilder)object3).toString();
        object3 = null;
        int n8 = 2;
        String string2 = null;
        com.transsion.transfer.wifi.util.g.b((g)object, (String)object2, false, n8, null);
        n0 n02 = this.g();
        if (n02 != null) {
            WifiNetworkSpecifierAdapter$doConnect$1 wifiNetworkSpecifierAdapter$doConnect$1 = new WifiNetworkSpecifierAdapter$doConnect$1(this, null);
            int n9 = 3;
            i.d(n02, null, null, wifiNetworkSpecifierAdapter$doConnect$1, n9, null);
        }
        object = y.a();
        object2 = this.i();
        object3 = "";
        if (object2 == null || (object2 = ((a)object2).p()) == null) {
            object2 = object3;
        }
        object = r.a((WifiNetworkSpecifier.Builder)object, (String)object2);
        Intrinsics.g(object, "setSsid(...)");
        object2 = this.i();
        if (object2 != null) {
            string2 = ((a)object2).o();
        }
        if (!(bl = TextUtils.isEmpty(string2))) {
            object2 = this.i();
            if (object2 != null && (object2 = ((a)object2).o()) != null) {
                object3 = object2;
            }
            u.a((WifiNetworkSpecifier.Builder)object, (String)object3);
        }
        object2 = new NetworkRequest.Builder();
        object2 = ((NetworkRequest.Builder)object2).addTransportType(1).removeCapability(12);
        object = w.a(v.a((WifiNetworkSpecifier.Builder)object));
        object = x.a((NetworkRequest.Builder)object2, (NetworkSpecifier)object).build();
        object2 = this.q();
        object3 = this.f;
        ((ConnectivityManager)object2).requestNetwork((NetworkRequest)object, (ConnectivityManager.NetworkCallback)object3);
    }
}

