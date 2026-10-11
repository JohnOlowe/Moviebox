package com.transsion.transfer.wifi.util;

import android.net.wifi.p2p.WifiP2pManager;
import android.os.Build;
import com.cloud.tmc.kernel.constants.TmcConstants;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    public static final i f68106a = new i();

    /* compiled from: source */
    public static final class a implements WifiP2pManager.ActionListener {
        a() {
        }

        public void onFailure(int i11) {
            g gVar = g.f68105a;
            i iVar = i.f68106a;
            String a11 = iVar.c();
            String b11 = iVar.b(i11);
            g.b(gVar, a11 + " --> release() --> clearLocalServices() --> onFailure() --> reason = " + b11, false, 2, (Object) null);
        }

        public void onSuccess() {
            g gVar = g.f68105a;
            String a11 = i.f68106a.c();
            g.b(gVar, a11 + " --> release() --> clearLocalServices() --> onSuccess()", false, 2, (Object) null);
        }
    }

    /* compiled from: source */
    public static final class b implements WifiP2pManager.ActionListener {
        b() {
        }

        public void onFailure(int i11) {
            g gVar = g.f68105a;
            i iVar = i.f68106a;
            String a11 = iVar.c();
            String b11 = iVar.b(i11);
            g.b(gVar, a11 + " --> release() --> removeGroup() --> onFailure() --> reason = " + b11, false, 2, (Object) null);
        }

        public void onSuccess() {
            g gVar = g.f68105a;
            String a11 = i.f68106a.c();
            g.b(gVar, a11 + " --> release() --> removeGroup() --> onSuccess()", false, 2, (Object) null);
        }
    }

    /* compiled from: source */
    public static final class c implements WifiP2pManager.ActionListener {
        c() {
        }

        public void onFailure(int i11) {
            g gVar = g.f68105a;
            i iVar = i.f68106a;
            String a11 = iVar.c();
            String b11 = iVar.b(i11);
            g.b(gVar, a11 + " --> release() --> cancelConnect() --> onFailure() --> reason = " + b11, false, 2, (Object) null);
        }

        public void onSuccess() {
            g gVar = g.f68105a;
            String a11 = i.f68106a.c();
            g.b(gVar, a11 + " --> release() --> cancelConnect() --> onSuccess()", false, 2, (Object) null);
        }
    }

    /* compiled from: source */
    public static final class d implements WifiP2pManager.ActionListener {
        d() {
        }

        public void onFailure(int i11) {
            g gVar = g.f68105a;
            i iVar = i.f68106a;
            String a11 = iVar.c();
            String b11 = iVar.b(i11);
            g.b(gVar, a11 + " --> release() --> stopPeerDiscovery() --> onFailure() --> reason = " + b11, false, 2, (Object) null);
        }

        public void onSuccess() {
            g gVar = g.f68105a;
            String a11 = i.f68106a.c();
            g.b(gVar, a11 + " --> release() --> stopPeerDiscovery() --> onSuccess()", false, 2, (Object) null);
        }
    }

    private i() {
    }

    /* access modifiers changed from: private */
    public final String c() {
        String simpleName = i.class.getSimpleName();
        Intrinsics.g(simpleName, "getSimpleName(...)");
        return simpleName;
    }

    public static /* synthetic */ void e(i iVar, WifiP2pManager wifiP2pManager, WifiP2pManager.Channel channel, boolean z10, boolean z11, boolean z12, boolean z13, int i11, Object obj) {
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        if ((i11 & 4) != 0) {
            z14 = true;
        } else {
            z14 = z10;
        }
        if ((i11 & 8) != 0) {
            z15 = true;
        } else {
            z15 = z11;
        }
        if ((i11 & 16) != 0) {
            z16 = true;
        } else {
            z16 = z12;
        }
        if ((i11 & 32) != 0) {
            z17 = true;
        } else {
            z17 = z13;
        }
        iVar.d(wifiP2pManager, channel, z14, z15, z16, z17);
    }

    public final String b(int i11) {
        if (i11 == 0) {
            return "0 -- 表示操作由于内部错误而失败。";
        }
        if (i11 == 1) {
            return "1 -- 表示操作失败，因为设备不支持 p2p。";
        }
        if (i11 == 2) {
            return "2 -- 表示操作失败，因为框架正忙，无法处理请求";
        }
        if (i11 != 3) {
            return TmcConstants.ROUTE_UNKNOWN;
        }
        return "3 -- 表示 {@link discoveryServices} 失败，因为没有添加服务请求。使用 {@link addServiceRequest} 添加服务请求。";
    }

    public final void d(WifiP2pManager wifiP2pManager, WifiP2pManager.Channel channel, boolean z10, boolean z11, boolean z12, boolean z13) {
        if (channel != null) {
            if (Build.VERSION.SDK_INT > 26) {
                channel.close();
                g gVar = g.f68105a;
                String c11 = f68106a.c();
                g.b(gVar, c11 + " --> release() --> WifiP2pManager.close() --> API27才有这个方法 --> 成功", false, 2, (Object) null);
            }
            if (z13 && wifiP2pManager != null) {
                wifiP2pManager.clearLocalServices(channel, new a());
            }
            if (z10 && wifiP2pManager != null) {
                wifiP2pManager.removeGroup(channel, new b());
            }
            if (z11 && wifiP2pManager != null) {
                wifiP2pManager.cancelConnect(channel, new c());
            }
            if (z12 && wifiP2pManager != null) {
                wifiP2pManager.stopPeerDiscovery(channel, new d());
            }
        }
    }
}
