/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.util;

import android.net.wifi.p2p.WifiP2pManager;
import android.os.Build;
import com.transsion.transfer.wifi.util.g;
import com.transsion.transfer.wifi.util.h;
import com.transsion.transfer.wifi.util.i$a;
import com.transsion.transfer.wifi.util.i$b;
import com.transsion.transfer.wifi.util.i$c;
import com.transsion.transfer.wifi.util.i$d;
import kotlin.jvm.internal.Intrinsics;

public final class i {
    public static final i a;

    static {
        i i8;
        a = i8 = new i();
    }

    private i() {
    }

    public static final /* synthetic */ String a(i i8) {
        return i8.c();
    }

    private final String c() {
        String string2 = i.class.getSimpleName();
        Intrinsics.g(string2, "getSimpleName(...)");
        return string2;
    }

    public static /* synthetic */ void e(i i8, WifiP2pManager wifiP2pManager, WifiP2pManager.Channel channel, boolean bl, boolean bl2, boolean bl3, boolean bl4, int n8, Object object) {
        int n9 = n8 & 4;
        boolean bl5 = true;
        boolean bl6 = n9 != 0 ? bl5 : bl;
        n9 = n8 & 8;
        boolean bl7 = n9 != 0 ? bl5 : bl2;
        n9 = n8 & 0x10;
        boolean bl8 = n9 != 0 ? bl5 : bl3;
        n9 = n8 & 0x20;
        boolean bl9 = n9 != 0 ? bl5 : bl4;
        i8.d(wifiP2pManager, channel, bl6, bl7, bl8, bl9);
    }

    public final String b(int n8) {
        int n9;
        String string2 = n8 != 0 ? (n8 != (n9 = 1) ? (n8 != (n9 = 2) ? (n8 != (n9 = 3) ? "unknown" : "3 -- \u8868\u793a {@link discoveryServices} \u5931\u8d25\uff0c\u56e0\u4e3a\u6ca1\u6709\u6dfb\u52a0\u670d\u52a1\u8bf7\u6c42\u3002\u4f7f\u7528 {@link addServiceRequest} \u6dfb\u52a0\u670d\u52a1\u8bf7\u6c42\u3002") : "2 -- \u8868\u793a\u64cd\u4f5c\u5931\u8d25\uff0c\u56e0\u4e3a\u6846\u67b6\u6b63\u5fd9\uff0c\u65e0\u6cd5\u5904\u7406\u8bf7\u6c42") : "1 -- \u8868\u793a\u64cd\u4f5c\u5931\u8d25\uff0c\u56e0\u4e3a\u8bbe\u5907\u4e0d\u652f\u6301 p2p\u3002") : "0 -- \u8868\u793a\u64cd\u4f5c\u7531\u4e8e\u5185\u90e8\u9519\u8bef\u800c\u5931\u8d25\u3002";
        return string2;
    }

    public final void d(WifiP2pManager wifiP2pManager, WifiP2pManager.Channel channel, boolean bl, boolean bl2, boolean bl3, boolean bl4) {
        if (channel != null) {
            WifiP2pManager.ActionListener actionListener;
            int n8 = Build.VERSION.SDK_INT;
            int n9 = 26;
            if (n8 > n9) {
                h.a(channel);
                g g9 = g.a;
                String string2 = a.c();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string2);
                stringBuilder.append(" --> release() --> WifiP2pManager.close() --> API27\u624d\u6709\u8fd9\u4e2a\u65b9\u6cd5 --> \u6210\u529f");
                string2 = stringBuilder.toString();
                int n10 = 2;
                g.b(g9, string2, false, n10, null);
            }
            if (bl4 && wifiP2pManager != null) {
                i$a i$a = new i$a();
                wifiP2pManager.clearLocalServices(channel, i$a);
            }
            if (bl && wifiP2pManager != null) {
                actionListener = new i$b();
                wifiP2pManager.removeGroup(channel, actionListener);
            }
            if (bl2 && wifiP2pManager != null) {
                actionListener = new i$c();
                wifiP2pManager.cancelConnect(channel, actionListener);
            }
            if (bl3 && wifiP2pManager != null) {
                actionListener = new i$d();
                wifiP2pManager.stopPeerDiscovery(channel, actionListener);
            }
        }
    }
}

