/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect.adapter;

import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.NetworkInfo;
import android.net.wifi.p2p.WifiP2pConfig;
import android.net.wifi.p2p.WifiP2pDevice;
import android.net.wifi.p2p.WifiP2pGroup;
import android.net.wifi.p2p.WifiP2pInfo;
import android.net.wifi.p2p.WifiP2pManager;
import android.os.Handler;
import android.os.Looper;
import com.blankj.utilcode.util.Utils;
import com.transsion.transfer.wifi.connect.adapter.BaseWifiConnectAdapter;
import com.transsion.transfer.wifi.connect.adapter.DirectConnectAdapter$WifiP2PReceive;
import com.transsion.transfer.wifi.connect.adapter.DirectConnectAdapter$connectP2P$1$1;
import com.transsion.transfer.wifi.connect.adapter.DirectConnectAdapter$requestConnect$1;
import com.transsion.transfer.wifi.connect.adapter.DirectConnectAdapter$requestConnectionInfo$1$1$1;
import com.transsion.transfer.wifi.connect.adapter.DirectConnectAdapter$requestConnectionInfo$1$1$2;
import com.transsion.transfer.wifi.connect.adapter.a;
import com.transsion.transfer.wifi.connect.adapter.b;
import com.transsion.transfer.wifi.connect.adapter.c;
import com.transsion.transfer.wifi.connect.adapter.d;
import com.transsion.transfer.wifi.util.WifiUtils;
import com.transsion.transfer.wifi.util.g;
import java.net.InetAddress;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;

public final class DirectConnectAdapter
extends BaseWifiConnectAdapter {
    private final Lazy e;
    private DirectConnectAdapter$WifiP2PReceive f;
    private WifiP2pManager.Channel g;
    private WifiP2pDevice h;
    private InetAddress i;
    private boolean j;
    private int k;
    private int l;
    private final Handler m;
    private Runnable n;
    private boolean o;

    public DirectConnectAdapter() {
        int n8;
        Object object = new b();
        this.e = object = LazyKt.b((Function0)object);
        this.l = n8 = 10;
        Object object2 = Looper.getMainLooper();
        this.m = object = new Handler((Looper)object2);
        this.n = object = new c(this);
        object = this.y();
        object2 = null;
        if (object != null) {
            Application application = Utils.a();
            Looper looper = Looper.getMainLooper();
            object2 = ((WifiP2pManager)object).initialize(application, looper, null);
        }
        this.g = object2;
    }

    private final void A(int n8) {
        Object object = com.transsion.transfer.wifi.util.g.a;
        Object object2 = this.e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> onFail() --> reason = ");
        stringBuilder.append(n8);
        object2 = stringBuilder.toString();
        int n9 = 2;
        com.transsion.transfer.wifi.util.g.d((g)object, (String)object2, false, n9, null);
        object = this.m;
        object2 = this.n;
        ((Handler)object).removeCallbacks((Runnable)object2);
        object = this.h();
        if (object != null) {
            object.b(n8);
        }
    }

    private final void B() {
        boolean bl;
        Object object = com.transsion.transfer.wifi.util.g.a;
        Object object2 = this.e();
        InetAddress inetAddress = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> onSuccess() --> mAddress = ");
        stringBuilder.append(inetAddress);
        object2 = stringBuilder.toString();
        int n8 = 2;
        stringBuilder = null;
        com.transsion.transfer.wifi.util.g.b((g)object, (String)object2, false, n8, null);
        this.o = bl = true;
        object = this.m;
        object2 = this.n;
        ((Handler)object).removeCallbacks((Runnable)object2);
        object = this.h();
        if (object != null) {
            object2 = this.i;
            object.c((InetAddress)object2);
        }
    }

    private final void C(Intent object) {
        boolean bl;
        Object object2;
        boolean bl2 = false;
        Object object3 = null;
        if (object != null) {
            object2 = ((Intent)object).getAction();
        } else {
            bl = false;
            object2 = null;
        }
        if (object2 != null) {
            int n8 = ((String)object2).hashCode();
            int n9 = 2;
            switch (n8) {
                default: {
                    break;
                }
                case 1695662461: {
                    CharSequence charSequence = "android.net.wifi.p2p.STATE_CHANGED";
                    bl = ((String)object2).equals(charSequence);
                    if (!bl) break;
                    object2 = "wifi_p2p_state";
                    n8 = -1;
                    int n10 = ((Intent)object).getIntExtra((String)object2, n8);
                    if (n10 == n9) {
                        object = com.transsion.transfer.wifi.util.g.a;
                        object2 = this.e();
                        charSequence = new StringBuilder();
                        ((StringBuilder)charSequence).append((String)object2);
                        ((StringBuilder)charSequence).append(" --> registerReceiver() --> onReceive() --> Wi-Fi P2P \u5df2\u542f\u7528 -- Wi-Fi P2P is enabled.");
                        object2 = ((StringBuilder)charSequence).toString();
                        com.transsion.transfer.wifi.util.g.b((g)object, (String)object2, false, n9, null);
                        break;
                    }
                    object = com.transsion.transfer.wifi.util.g.a;
                    object2 = this.e();
                    charSequence = new StringBuilder();
                    ((StringBuilder)charSequence).append((String)object2);
                    ((StringBuilder)charSequence).append(" --> registerReceiver() --> onReceive() --> Wi-Fi P2P \u672a\u542f\u7528 -- Wi-Fi P2P is not enabled.");
                    object2 = ((StringBuilder)charSequence).toString();
                    com.transsion.transfer.wifi.util.g.b((g)object, (String)object2, false, n9, null);
                    break;
                }
                case -1394739139: {
                    object = "android.net.wifi.p2p.PEERS_CHANGED";
                    ((String)object2).equals(object);
                    break;
                }
                case -1566767901: {
                    String string2 = "android.net.wifi.p2p.THIS_DEVICE_CHANGED";
                    bl = ((String)object2).equals(string2);
                    if (!bl) break;
                    object = (WifiP2pDevice)((Intent)object).getParcelableExtra("wifiP2pDevice");
                    object2 = com.transsion.transfer.wifi.util.g.a;
                    string2 = this.e();
                    if (object != null) {
                        int n11 = ((WifiP2pDevice)object).status;
                        object = n11;
                    } else {
                        boolean bl3 = false;
                        object = null;
                    }
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string2);
                    string2 = " --> registerReceiver() --> onReceive() --> \u672c\u8bbe\u5907\u7684 Wi-Fi \u72b6\u6001\u5df2\u66f4\u6539 --> CONNECTED = 0\uff5cINVITED = 1\uff5cFAILED = 2\uff5cAVAILABLE = 3\uff5cUNAVAILABLE = 4 --> ";
                    stringBuilder.append(string2);
                    stringBuilder.append(object);
                    stringBuilder.append(" ");
                    object = stringBuilder.toString();
                    com.transsion.transfer.wifi.util.g.b((g)object2, (String)object, false, n9, null);
                    break;
                }
                case -1772632330: {
                    boolean bl4;
                    boolean bl5;
                    Object object4 = "android.net.wifi.p2p.CONNECTION_STATE_CHANGE";
                    bl = ((String)object2).equals(object4);
                    if (!bl) break;
                    object2 = (NetworkInfo)((Intent)object).getParcelableExtra("networkInfo");
                    object4 = com.transsion.transfer.wifi.util.g.a;
                    CharSequence charSequence = this.e();
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append((String)charSequence);
                    stringBuilder.append(" --> registerReceiver() --> onReceive() --> networkInfo = ");
                    stringBuilder.append(object2);
                    charSequence = stringBuilder.toString();
                    com.transsion.transfer.wifi.util.g.b((g)object4, (String)charSequence, false, n9, null);
                    if (object2 != null && (bl5 = ((NetworkInfo)object2).isConnected()) == (bl4 = true)) {
                        object2 = this.e();
                        charSequence = new StringBuilder();
                        ((StringBuilder)charSequence).append((String)object2);
                        ((StringBuilder)charSequence).append(" --> registerReceiver() --> onReceive() --> \u5df2\u8fde\u63a5\u5230\u5bf9\u7b49\u8bbe\u5907 --> requestConnectionInfo()");
                        object2 = ((StringBuilder)charSequence).toString();
                        com.transsion.transfer.wifi.util.g.b((g)object4, (String)object2, false, n9, null);
                        object3 = (WifiP2pGroup)((Intent)object).getParcelableExtra("p2pGroupInfo");
                        if (object3 != null) {
                            this.h = object3 = ((WifiP2pGroup)object3).getOwner();
                        }
                        if ((object = (WifiP2pInfo)((Intent)object).getParcelableExtra((String)(object3 = "wifiP2pInfo"))) != null && (bl2 = ((WifiP2pInfo)object).groupFormed)) {
                            this.i = object = ((WifiP2pInfo)object).groupOwnerAddress;
                            this.B();
                            break;
                        }
                        this.G();
                        break;
                    }
                    if (object2 != null) {
                        object3 = ((NetworkInfo)object2).getState();
                    }
                    if (object3 != (object = NetworkInfo.State.DISCONNECTED)) break;
                    this.j = false;
                    this.F();
                }
            }
        }
    }

    private final void D() {
        Object object = this.f;
        if (object == null) {
            object = new IntentFilter();
            ((IntentFilter)object).addAction("android.net.wifi.p2p.STATE_CHANGED");
            ((IntentFilter)object).addAction("android.net.wifi.p2p.PEERS_CHANGED");
            ((IntentFilter)object).addAction("android.net.wifi.p2p.CONNECTION_STATE_CHANGE");
            ((IntentFilter)object).addAction("android.net.wifi.p2p.THIS_DEVICE_CHANGED");
            Object object2 = new DirectConnectAdapter$WifiP2PReceive();
            this.f = object2;
            Object object3 = new d(this);
            ((DirectConnectAdapter$WifiP2PReceive)object2).a((Function2)object3);
            object2 = Utils.a();
            object3 = this.f;
            ((Context)object2).registerReceiver((BroadcastReceiver)object3, (IntentFilter)object);
            object = com.transsion.transfer.wifi.util.g.a;
            object2 = this.e();
            object3 = new StringBuilder();
            ((StringBuilder)object3).append((String)object2);
            ((StringBuilder)object3).append(" --> registerReceiver() --> \u5e7f\u64ad\u6ce8\u518c\u6210\u529f");
            object2 = ((StringBuilder)object3).toString();
            int n8 = 2;
            com.transsion.transfer.wifi.util.g.b((g)object, (String)object2, false, n8, null);
        }
    }

    private static final Unit E(DirectConnectAdapter object, Context object2, Intent object3) {
        boolean bl = ((DirectConnectAdapter)object).o;
        if (!bl) {
            ((DirectConnectAdapter)object).C((Intent)object3);
        } else {
            object2 = com.transsion.transfer.wifi.util.g.a;
            object3 = ((BaseWifiConnectAdapter)object).e();
            boolean bl2 = ((DirectConnectAdapter)object).o;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append((String)object3);
            object3 = " --> isSuccess = ";
            stringBuilder.append((String)object3);
            stringBuilder.append(bl2);
            stringBuilder.append(" --> \u5982\u679c\u5df2\u7ecf\u8fde\u63a5\u6210\u529f\u4e86\uff0c\u540e\u7eed\u7684\u5e7f\u64ad\u5c31\u4e0d\u518d\u5904\u7406\u4e86\uff0c \u8fd9\u4e00\u4e2a\u64cd\u4f5c\u662f\u4e3a\u4e86\u517c\u5bb9\u4e1a\u52a1 --> \u8fd9\u91cc\u5c06\u5bfc\u81f4\u65ad\u5f00\u91cd\u8fde\u529f\u80fd\u5931\u6548");
            object = stringBuilder.toString();
            int n8 = 2;
            stringBuilder = null;
            com.transsion.transfer.wifi.util.g.b((g)object2, (String)object, false, n8, null);
        }
        return Unit.a;
    }

    private final void F() {
        int n8 = this.j;
        int n9 = 2;
        if (n8 == 0) {
            n8 = this.k;
            int n10 = this.l;
            String string2 = " --> retryCount = ";
            String string3 = " --> requestConnect() --> connectRetry = ";
            if (n8 < n10) {
                this.k = ++n8;
                n10 = 5;
                if (n8 == n10) {
                    n0 n02 = this.g();
                    if (n02 != null) {
                        DirectConnectAdapter$requestConnect$1 directConnectAdapter$requestConnect$1 = new DirectConnectAdapter$requestConnect$1(this, null);
                        int n11 = 3;
                        boolean bl = false;
                        Object var10_13 = null;
                        kotlinx.coroutines.i.d(n02, null, null, directConnectAdapter$requestConnect$1, n11, null);
                    }
                } else {
                    g g9 = com.transsion.transfer.wifi.util.g.a;
                    String string4 = this.e();
                    int n12 = this.k;
                    int n13 = this.l;
                    StringBuilder stringBuilder = new StringBuilder();
                    stringBuilder.append(string4);
                    stringBuilder.append(string3);
                    stringBuilder.append(n12);
                    stringBuilder.append(string2);
                    stringBuilder.append(n13);
                    string4 = stringBuilder.toString();
                    com.transsion.transfer.wifi.util.g.b(g9, string4, false, n9, null);
                    this.x();
                }
            } else {
                g g10 = com.transsion.transfer.wifi.util.g.a;
                String string5 = this.e();
                int n14 = this.k;
                int n15 = this.l;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string5);
                stringBuilder.append(string3);
                stringBuilder.append(n14);
                stringBuilder.append(string2);
                stringBuilder.append(n15);
                stringBuilder.append(" --> \u91cd\u8bd5\u6b21\u6570\u7528\u5b8c\u4e86,\u8bf7\u6c42\u5931\u8d25");
                string5 = stringBuilder.toString();
                com.transsion.transfer.wifi.util.g.b(g10, string5, false, n9, null);
                n8 = 2020;
                this.A(n8);
            }
        } else {
            g g11 = com.transsion.transfer.wifi.util.g.a;
            String string6 = this.e();
            boolean bl = this.j;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string6);
            stringBuilder.append(" --> requestConnect() --> mConnecting = ");
            stringBuilder.append(bl);
            string6 = stringBuilder.toString();
            com.transsion.transfer.wifi.util.g.d(g11, string6, false, n9, null);
        }
    }

    private final void G() {
        block5: {
            block4: {
                Object object = com.transsion.transfer.wifi.util.g.a;
                Object object2 = this.e();
                Object object3 = new StringBuilder();
                ((StringBuilder)object3).append((String)object2);
                ((StringBuilder)object3).append(" --> requestConnectionInfo() --> start...");
                object2 = ((StringBuilder)object3).toString();
                object3 = null;
                int n8 = 2;
                Unit unit = null;
                com.transsion.transfer.wifi.util.g.b((g)object, (String)object2, false, n8, null);
                object = this.g;
                if (object == null) break block4;
                object2 = this.y();
                if (object2 != null) {
                    object3 = new a(this);
                    ((WifiP2pManager)object2).requestConnectionInfo((WifiP2pManager.Channel)object, (WifiP2pManager.ConnectionInfoListener)object3);
                    unit = Unit.a;
                }
                if (unit != null) break block5;
            }
            int n9 = 2023;
            this.A(n9);
        }
    }

    private static final void H(DirectConnectAdapter directConnectAdapter, WifiP2pInfo wifiP2pInfo) {
        g g9 = com.transsion.transfer.wifi.util.g.a;
        Object object = directConnectAdapter.e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object);
        stringBuilder.append(" --> requestConnectionInfo() --> start --> info = ");
        stringBuilder.append(wifiP2pInfo);
        object = stringBuilder.toString();
        int n8 = 0;
        stringBuilder = null;
        int n9 = 2;
        com.transsion.transfer.wifi.util.g.b(g9, (String)object, false, n9, null);
        if (wifiP2pInfo != null) {
            boolean bl = wifiP2pInfo.groupFormed;
            if (bl) {
                Object object2 = wifiP2pInfo.groupOwnerAddress;
                directConnectAdapter.i = object2;
                object2 = directConnectAdapter.e();
                object = new StringBuilder();
                ((StringBuilder)object).append((String)object2);
                ((StringBuilder)object).append(" --> requestConnectionInfo() --> start --> 11111");
                object2 = ((StringBuilder)object).toString();
                com.transsion.transfer.wifi.util.g.b(g9, (String)object2, false, n9, null);
                directConnectAdapter.B();
            } else {
                n0 n02 = directConnectAdapter.g();
                if (n02 != null) {
                    DirectConnectAdapter$requestConnectionInfo$1$1$1 directConnectAdapter$requestConnectionInfo$1$1$1 = new DirectConnectAdapter$requestConnectionInfo$1$1$1(directConnectAdapter, null);
                    int n10 = 3;
                    kotlinx.coroutines.i.d(n02, null, null, directConnectAdapter$requestConnectionInfo$1$1$1, n10, null);
                }
            }
        } else {
            n0 n03 = directConnectAdapter.g();
            if (n03 != null) {
                object = new DirectConnectAdapter$requestConnectionInfo$1$1$2(directConnectAdapter, null);
                n8 = 3;
                n9 = 0;
                n0 n04 = n03;
                n03 = null;
                g9 = null;
                kotlinx.coroutines.i.d(n04, null, null, (Function2)object, n8, null);
            }
        }
    }

    private static final void I(DirectConnectAdapter directConnectAdapter) {
        directConnectAdapter.A(2022);
    }

    private final void J() {
        Object object = this.f;
        if (object != null) {
            ((Context)Utils.a()).unregisterReceiver((BroadcastReceiver)object);
            object = com.transsion.transfer.wifi.util.g.a;
            String string2 = this.e();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" --> unregisterReceiver() --> success");
            string2 = stringBuilder.toString();
            int n8 = 2;
            com.transsion.transfer.wifi.util.g.b((g)object, string2, false, n8, null);
        }
    }

    public static /* synthetic */ WifiP2pManager l() {
        return DirectConnectAdapter.z();
    }

    public static /* synthetic */ Unit m(DirectConnectAdapter directConnectAdapter, Context context, Intent intent) {
        return DirectConnectAdapter.E(directConnectAdapter, context, intent);
    }

    public static /* synthetic */ void n(DirectConnectAdapter directConnectAdapter, WifiP2pInfo wifiP2pInfo) {
        DirectConnectAdapter.H(directConnectAdapter, wifiP2pInfo);
    }

    public static /* synthetic */ void o(DirectConnectAdapter directConnectAdapter) {
        DirectConnectAdapter.I(directConnectAdapter);
    }

    public static final /* synthetic */ void p(DirectConnectAdapter directConnectAdapter) {
        directConnectAdapter.x();
    }

    public static final /* synthetic */ int q(DirectConnectAdapter directConnectAdapter) {
        return directConnectAdapter.k;
    }

    public static final /* synthetic */ WifiP2pManager.Channel r(DirectConnectAdapter directConnectAdapter) {
        return directConnectAdapter.g;
    }

    public static final /* synthetic */ WifiP2pManager s(DirectConnectAdapter directConnectAdapter) {
        return directConnectAdapter.y();
    }

    public static final /* synthetic */ int t(DirectConnectAdapter directConnectAdapter) {
        return directConnectAdapter.l;
    }

    public static final /* synthetic */ void u(DirectConnectAdapter directConnectAdapter) {
        directConnectAdapter.F();
    }

    public static final /* synthetic */ void v(DirectConnectAdapter directConnectAdapter) {
        directConnectAdapter.G();
    }

    public static final /* synthetic */ void w(DirectConnectAdapter directConnectAdapter, boolean bl) {
        directConnectAdapter.j = bl;
    }

    private final void x() {
        block7: {
            int n8;
            block6: {
                Object object;
                this.j = n8 = 1;
                WifiP2pManager.Channel channel = this.g;
                if (channel == null) break block6;
                Object object2 = this.y();
                Object object3 = null;
                if (object2 != null) {
                    ((WifiP2pManager)object2).cancelConnect(channel, null);
                }
                object2 = WifiUtils.a;
                Object object4 = this.i();
                if ((object2 = ((WifiUtils)object2).f((lv.a)object4, (WifiP2pDevice)(object = this.h))) == null) {
                    this.A(2021);
                    return;
                }
                object4 = com.transsion.transfer.wifi.util.g.a;
                object = this.e();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)object);
                stringBuilder.append(" --> connectP2P() --> \u5f00\u59cb\u8fde\u63a5 --> mWifiP2pManager.connect()");
                object = stringBuilder.toString();
                stringBuilder = null;
                int n9 = 2;
                com.transsion.transfer.wifi.util.g.b((g)object4, (String)object, false, n9, null);
                object4 = this.y();
                if (object4 != null) {
                    object3 = new DirectConnectAdapter$connectP2P$1$1(this);
                    ((WifiP2pManager)object4).connect(channel, (WifiP2pConfig)object2, (WifiP2pManager.ActionListener)object3);
                    object3 = Unit.a;
                }
                if (object3 != null) break block7;
            }
            n8 = 2023;
            this.A(n8);
        }
    }

    private final WifiP2pManager y() {
        return (WifiP2pManager)this.e.getValue();
    }

    private static final WifiP2pManager z() {
        Object object = ((Context)Utils.a()).getApplicationContext();
        String string2 = "wifip2p";
        boolean bl = (object = ((Context)object).getSystemService(string2)) instanceof WifiP2pManager;
        object = bl ? (WifiP2pManager)object : null;
        return object;
    }

    public void c() {
        Object object = Result.Companion;
        object = this.m;
        ((Handler)object).removeCallbacksAndMessages(null);
        this.h = null;
        this.i = null;
        this.k = 0;
        this.j = false;
        Object object2 = com.transsion.transfer.wifi.util.i.a;
        Object object3 = this.y();
        Object object4 = this.g;
        int n8 = 60;
        com.transsion.transfer.wifi.util.i.e((com.transsion.transfer.wifi.util.i)object2, (WifiP2pManager)object3, (WifiP2pManager.Channel)object4, false, false, false, false, n8, null);
        this.g = null;
        this.J();
        object = Unit.a;
        try {
            object = Result.constructor-impl(object);
        }
        catch (Throwable throwable) {
            object2 = Result.Companion;
            object = Result.constructor-impl(ResultKt.a(throwable));
        }
        object = Result.exceptionOrNull-impl(object);
        if (object != null) {
            object2 = com.transsion.transfer.wifi.util.g.a;
            object3 = this.e();
            object4 = new StringBuilder();
            ((StringBuilder)object4).append((String)object3);
            object3 = " --> stop() --> p2p stop Exception = ";
            ((StringBuilder)object4).append((String)object3);
            ((StringBuilder)object4).append(object);
            object = ((StringBuilder)object4).toString();
            int n9 = 2;
            com.transsion.transfer.wifi.util.g.d((g)object2, (String)object, false, n9, null);
        }
    }

    public void d() {
        Object object = com.transsion.transfer.wifi.util.g.a;
        Object object2 = this.e();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> start() --> \u5f00\u542f\u76f4\u8fde....");
        object2 = stringBuilder.toString();
        com.transsion.transfer.wifi.util.g.b((g)object, (String)object2, false, 2, null);
        this.D();
        this.F();
        object = this.m;
        object2 = this.n;
        ((Handler)object).postDelayed((Runnable)object2, 90000L);
    }
}

