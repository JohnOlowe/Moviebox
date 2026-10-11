/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect.adapter;

import android.net.ConnectivityManager;
import android.net.Network;
import com.transsion.transfer.wifi.connect.adapter.BaseWifiConnectAdapter;
import com.transsion.transfer.wifi.connect.adapter.WifiNetworkSpecifierAdapter;
import com.transsion.transfer.wifi.util.g;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

public final class WifiNetworkSpecifierAdapter$a
extends ConnectivityManager.NetworkCallback {
    final /* synthetic */ WifiNetworkSpecifierAdapter a;

    WifiNetworkSpecifierAdapter$a(WifiNetworkSpecifierAdapter wifiNetworkSpecifierAdapter) {
        this.a = wifiNetworkSpecifierAdapter;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void onAvailable(Network object) {
        int n8;
        Object object2;
        Object object3;
        block6: {
            Throwable throwable2;
            block5: {
                block4: {
                    block3: {
                        Intrinsics.h(object, "network");
                        super.onAvailable((Network)object);
                        object3 = g.a;
                        object2 = this.a.e();
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append((String)object2);
                        stringBuilder.append(" --> connect() --> onAvailable() --> WifiNetworkSpecifier connect success");
                        object2 = stringBuilder.toString();
                        stringBuilder = null;
                        n8 = 2;
                        g.b((g)object3, (String)object2, false, n8, null);
                        object3 = this.a;
                        try {
                            object2 = Result.Companion;
                            object2 = WifiNetworkSpecifierAdapter.m((WifiNetworkSpecifierAdapter)object3);
                            ((ConnectivityManager)object2).bindProcessToNetwork((Network)object);
                            object = ((BaseWifiConnectAdapter)object3).h();
                            if (object == null) break block3;
                            object.c(null);
                            object = Unit.a;
                            break block4;
                        }
                        catch (Throwable throwable2) {
                            break block5;
                        }
                    }
                    object = null;
                }
                object = Result.constructor-impl(object);
                break block6;
            }
            object3 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable2));
        }
        object3 = this.a;
        object = Result.exceptionOrNull-impl(object);
        if (object == null) {
            return;
        }
        object2 = g.a;
        String string2 = ((BaseWifiConnectAdapter)object3).e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        string2 = " --> connect() --> onAvailable() --> it = ";
        stringBuilder.append(string2);
        stringBuilder.append(object);
        object = stringBuilder.toString();
        g.d((g)object2, (String)object, false, n8, null);
        object = ((BaseWifiConnectAdapter)object3).h();
        if (object == null) return;
        int n9 = 2010;
        object.b(n9);
    }

    public void onLost(Network network) {
        Intrinsics.h(network, "network");
        super.onLost(network);
        Object object = this.a;
        int n8 = 2;
        Object object2 = Result.Companion;
        object2 = WifiNetworkSpecifierAdapter.m((WifiNetworkSpecifierAdapter)object);
        ((ConnectivityManager)object2).bindProcessToNetwork(null);
        object2 = g.a;
        object = ((BaseWifiConnectAdapter)object).e();
        Object object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object);
        object = " --> connect() --> onLost() --> bindProcessToNetwork(null) --> success";
        ((StringBuilder)object3).append((String)object);
        object = ((StringBuilder)object3).toString();
        g.b((g)object2, (String)object, false, n8, null);
        object = Unit.a;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object2 = this.a;
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            object3 = g.a;
            object2 = ((BaseWifiConnectAdapter)object2).e();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object2);
            object2 = " --> connect() --> onLost() --> bindProcessToNetwork() --> \u53d1\u751f\u5f02\u5e38 --> it = ";
            stringBuilder.append((String)object2);
            stringBuilder.append(object);
            object = stringBuilder.toString();
            g.b((g)object3, (String)object, false, n8, null);
        }
        object = this.a.h();
        if (object != null) {
            object.a(network);
        }
    }

    public void onUnavailable() {
        super.onUnavailable();
        Object object = g.a;
        String string2 = this.a.e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> connect() --> onUnavailable() --> \u5982\u679c\u5728\u6307\u5b9a\u7684\u8d85\u65f6\u65f6\u95f4\u5185\u6ca1\u6709\u627e\u5230\u7f51\u7edc\uff0c\u5219\u8c03\u7528,\u7528\u6237\u4e3b\u52a8\u53d6\u6d88\u4e5f\u8c03\u7528\u8fd9\u4e2a\u3002");
        string2 = stringBuilder.toString();
        int n8 = 2;
        g.b((g)object, string2, false, n8, null);
        object = this.a.h();
        if (object != null) {
            int n9 = 2011;
            object.b(n9);
        }
    }
}

