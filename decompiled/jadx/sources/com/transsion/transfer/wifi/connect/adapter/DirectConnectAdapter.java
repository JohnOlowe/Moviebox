package com.transsion.transfer.wifi.connect.adapter;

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
import com.transsion.transfer.wifi.connect.b;
import com.transsion.transfer.wifi.util.WifiUtils;
import com.transsion.transfer.wifi.util.g;
import com.transsion.transfer.wifi.util.i;
import java.net.InetAddress;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;

/* compiled from: source */
public final class DirectConnectAdapter extends BaseWifiConnectAdapter {

    /* renamed from: e  reason: collision with root package name */
    private final Lazy f67995e = LazyKt.b(new b());

    /* renamed from: f  reason: collision with root package name */
    private WifiP2PReceive f67996f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public WifiP2pManager.Channel f67997g;

    /* renamed from: h  reason: collision with root package name */
    private WifiP2pDevice f67998h;

    /* renamed from: i  reason: collision with root package name */
    private InetAddress f67999i;
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public boolean f68000j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public int f68001k;
    /* access modifiers changed from: private */

    /* renamed from: l  reason: collision with root package name */
    public int f68002l = 10;

    /* renamed from: m  reason: collision with root package name */
    private final Handler f68003m = new Handler(Looper.getMainLooper());

    /* renamed from: n  reason: collision with root package name */
    private Runnable f68004n = new c(this);

    /* renamed from: o  reason: collision with root package name */
    private boolean f68005o;

    @Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\r\u001a\u00020\u000b2<\u0010\f\u001a8\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0004¢\u0006\u0004\b\r\u0010\u000eJ#\u0010\u000f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0010RN\u0010\u0012\u001a:\u0012\u0015\u0012\u0013\u0018\u00010\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0015\u0012\u0013\u0018\u00010\t¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b\u0018\u00010\u00048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/transsion/transfer/wifi/connect/adapter/DirectConnectAdapter$WifiP2PReceive;", "Landroid/content/BroadcastReceiver;", "<init>", "()V", "Lkotlin/Function2;", "Landroid/content/Context;", "Lkotlin/ParameterName;", "name", "context", "Landroid/content/Intent;", "intent", "", "callback", "a", "(Lkotlin/jvm/functions/Function2;)V", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "Lkotlin/jvm/functions/Function2;", "mCallback", "Transfer_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
    /* compiled from: source */
    public static final class WifiP2PReceive extends BroadcastReceiver {

        /* renamed from: a  reason: collision with root package name */
        private Function2 f68006a;

        public final void a(Function2 function2) {
            Intrinsics.h(function2, "callback");
            this.f68006a = function2;
        }

        public void onReceive(Context context, Intent intent) {
            Function2 function2 = this.f68006a;
            if (function2 != null) {
                Unit unit = (Unit) function2.invoke(context, intent);
            }
        }
    }

    public DirectConnectAdapter() {
        WifiP2pManager y10 = y();
        this.f67997g = y10 != null ? y10.initialize(Utils.a(), Looper.getMainLooper(), (WifiP2pManager.ChannelListener) null) : null;
    }

    private final void A(int i11) {
        g gVar = g.f68105a;
        String e11 = e();
        g.d(gVar, e11 + " --> onFail() --> reason = " + i11, false, 2, (Object) null);
        this.f68003m.removeCallbacks(this.f68004n);
        b h11 = h();
        if (h11 != null) {
            h11.b(i11);
        }
    }

    private final void B() {
        g gVar = g.f68105a;
        String e11 = e();
        InetAddress inetAddress = this.f67999i;
        g.b(gVar, e11 + " --> onSuccess() --> mAddress = " + inetAddress, false, 2, (Object) null);
        this.f68005o = true;
        this.f68003m.removeCallbacks(this.f68004n);
        b h11 = h();
        if (h11 != null) {
            h11.c(this.f67999i);
        }
    }

    private final void C(Intent intent) {
        String str;
        Integer num;
        NetworkInfo.State state = null;
        if (intent != null) {
            str = intent.getAction();
        } else {
            str = null;
        }
        if (str != null) {
            switch (str.hashCode()) {
                case -1772632330:
                    if (str.equals("android.net.wifi.p2p.CONNECTION_STATE_CHANGE")) {
                        NetworkInfo networkInfo = (NetworkInfo) intent.getParcelableExtra("networkInfo");
                        g gVar = g.f68105a;
                        g.b(gVar, e() + " --> registerReceiver() --> onReceive() --> networkInfo = " + networkInfo, false, 2, (Object) null);
                        if (networkInfo == null || !networkInfo.isConnected()) {
                            if (networkInfo != null) {
                                state = networkInfo.getState();
                            }
                            if (state == NetworkInfo.State.DISCONNECTED) {
                                this.f68000j = false;
                                F();
                                return;
                            }
                            return;
                        }
                        g.b(gVar, e() + " --> registerReceiver() --> onReceive() --> 已连接到对等设备 --> requestConnectionInfo()", false, 2, (Object) null);
                        WifiP2pGroup wifiP2pGroup = (WifiP2pGroup) intent.getParcelableExtra("p2pGroupInfo");
                        if (wifiP2pGroup != null) {
                            this.f67998h = wifiP2pGroup.getOwner();
                        }
                        WifiP2pInfo wifiP2pInfo = (WifiP2pInfo) intent.getParcelableExtra("wifiP2pInfo");
                        if (wifiP2pInfo == null || !wifiP2pInfo.groupFormed) {
                            G();
                            return;
                        }
                        this.f67999i = wifiP2pInfo.groupOwnerAddress;
                        B();
                        return;
                    }
                    return;
                case -1566767901:
                    if (str.equals("android.net.wifi.p2p.THIS_DEVICE_CHANGED")) {
                        WifiP2pDevice wifiP2pDevice = (WifiP2pDevice) intent.getParcelableExtra("wifiP2pDevice");
                        g gVar2 = g.f68105a;
                        String e11 = e();
                        if (wifiP2pDevice != null) {
                            num = Integer.valueOf(wifiP2pDevice.status);
                        } else {
                            num = null;
                        }
                        g.b(gVar2, e11 + " --> registerReceiver() --> onReceive() --> 本设备的 Wi-Fi 状态已更改 --> CONNECTED = 0｜INVITED = 1｜FAILED = 2｜AVAILABLE = 3｜UNAVAILABLE = 4 --> " + num + " ", false, 2, (Object) null);
                        return;
                    }
                    return;
                case -1394739139:
                    str.equals("android.net.wifi.p2p.PEERS_CHANGED");
                    return;
                case 1695662461:
                    if (str.equals("android.net.wifi.p2p.STATE_CHANGED")) {
                        if (intent.getIntExtra("wifi_p2p_state", -1) == 2) {
                            g.b(g.f68105a, e() + " --> registerReceiver() --> onReceive() --> Wi-Fi P2P 已启用 -- Wi-Fi P2P is enabled.", false, 2, (Object) null);
                            return;
                        }
                        g.b(g.f68105a, e() + " --> registerReceiver() --> onReceive() --> Wi-Fi P2P 未启用 -- Wi-Fi P2P is not enabled.", false, 2, (Object) null);
                        return;
                    }
                    return;
                default:
                    return;
            }
        }
    }

    private final void D() {
        if (this.f67996f == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.p2p.STATE_CHANGED");
            intentFilter.addAction("android.net.wifi.p2p.PEERS_CHANGED");
            intentFilter.addAction("android.net.wifi.p2p.CONNECTION_STATE_CHANGE");
            intentFilter.addAction("android.net.wifi.p2p.THIS_DEVICE_CHANGED");
            WifiP2PReceive wifiP2PReceive = new WifiP2PReceive();
            this.f67996f = wifiP2PReceive;
            wifiP2PReceive.a(new d(this));
            Utils.a().registerReceiver(this.f67996f, intentFilter);
            g gVar = g.f68105a;
            String e11 = e();
            g.b(gVar, e11 + " --> registerReceiver() --> 广播注册成功", false, 2, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public static final Unit E(DirectConnectAdapter directConnectAdapter, Context context, Intent intent) {
        if (!directConnectAdapter.f68005o) {
            directConnectAdapter.C(intent);
        } else {
            g gVar = g.f68105a;
            String e11 = directConnectAdapter.e();
            boolean z10 = directConnectAdapter.f68005o;
            g.b(gVar, e11 + " --> isSuccess = " + z10 + " --> 如果已经连接成功了，后续的广播就不再处理了， 这一个操作是为了兼容业务 --> 这里将导致断开重连功能失效", false, 2, (Object) null);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void F() {
        if (!this.f68000j) {
            int i11 = this.f68001k;
            if (i11 < this.f68002l) {
                int i12 = i11 + 1;
                this.f68001k = i12;
                if (i12 == 5) {
                    n0 g11 = g();
                    if (g11 != null) {
                        t1 unused = k.d(g11, (CoroutineContext) null, (CoroutineStart) null, new DirectConnectAdapter$requestConnect$1(this, (Continuation<? super DirectConnectAdapter$requestConnect$1>) null), 3, (Object) null);
                        return;
                    }
                    return;
                }
                g gVar = g.f68105a;
                String e11 = e();
                int i13 = this.f68001k;
                int i14 = this.f68002l;
                g.b(gVar, e11 + " --> requestConnect() --> connectRetry = " + i13 + " --> retryCount = " + i14, false, 2, (Object) null);
                x();
                return;
            }
            g gVar2 = g.f68105a;
            String e12 = e();
            int i15 = this.f68001k;
            int i16 = this.f68002l;
            g.b(gVar2, e12 + " --> requestConnect() --> connectRetry = " + i15 + " --> retryCount = " + i16 + " --> 重试次数用完了,请求失败", false, 2, (Object) null);
            A(2020);
            return;
        }
        g gVar3 = g.f68105a;
        String e13 = e();
        boolean z10 = this.f68000j;
        g.d(gVar3, e13 + " --> requestConnect() --> mConnecting = " + z10, false, 2, (Object) null);
    }

    /* access modifiers changed from: private */
    public final void G() {
        g gVar = g.f68105a;
        String e11 = e();
        Unit unit = null;
        g.b(gVar, e11 + " --> requestConnectionInfo() --> start...", false, 2, (Object) null);
        WifiP2pManager.Channel channel = this.f67997g;
        if (channel != null) {
            WifiP2pManager y10 = y();
            if (y10 != null) {
                y10.requestConnectionInfo(channel, new a(this));
                unit = Unit.f74408a;
            }
            if (unit != null) {
                return;
            }
        }
        A(2023);
    }

    /* access modifiers changed from: private */
    public static final void H(DirectConnectAdapter directConnectAdapter, WifiP2pInfo wifiP2pInfo) {
        g gVar = g.f68105a;
        String e11 = directConnectAdapter.e();
        g.b(gVar, e11 + " --> requestConnectionInfo() --> start --> info = " + wifiP2pInfo, false, 2, (Object) null);
        if (wifiP2pInfo == null) {
            n0 g11 = directConnectAdapter.g();
            if (g11 != null) {
                t1 unused = k.d(g11, (CoroutineContext) null, (CoroutineStart) null, new DirectConnectAdapter$requestConnectionInfo$1$1$2(directConnectAdapter, (Continuation<? super DirectConnectAdapter$requestConnectionInfo$1$1$2>) null), 3, (Object) null);
            }
        } else if (wifiP2pInfo.groupFormed) {
            directConnectAdapter.f67999i = wifiP2pInfo.groupOwnerAddress;
            String e12 = directConnectAdapter.e();
            g.b(gVar, e12 + " --> requestConnectionInfo() --> start --> 11111", false, 2, (Object) null);
            directConnectAdapter.B();
        } else {
            n0 g12 = directConnectAdapter.g();
            if (g12 != null) {
                t1 unused2 = k.d(g12, (CoroutineContext) null, (CoroutineStart) null, new DirectConnectAdapter$requestConnectionInfo$1$1$1(directConnectAdapter, (Continuation<? super DirectConnectAdapter$requestConnectionInfo$1$1$1>) null), 3, (Object) null);
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void I(DirectConnectAdapter directConnectAdapter) {
        directConnectAdapter.A(2022);
    }

    private final void J() {
        WifiP2PReceive wifiP2PReceive = this.f67996f;
        if (wifiP2PReceive != null) {
            Utils.a().unregisterReceiver(wifiP2PReceive);
            g gVar = g.f68105a;
            String e11 = e();
            g.b(gVar, e11 + " --> unregisterReceiver() --> success", false, 2, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void x() {
        this.f68000j = true;
        WifiP2pManager.Channel channel = this.f67997g;
        if (channel != null) {
            WifiP2pManager y10 = y();
            Unit unit = null;
            if (y10 != null) {
                y10.cancelConnect(channel, (WifiP2pManager.ActionListener) null);
            }
            WifiP2pConfig f11 = WifiUtils.f68095a.f(i(), this.f67998h);
            if (f11 == null) {
                A(2021);
                return;
            }
            g gVar = g.f68105a;
            String e11 = e();
            g.b(gVar, e11 + " --> connectP2P() --> 开始连接 --> mWifiP2pManager.connect()", false, 2, (Object) null);
            WifiP2pManager y11 = y();
            if (y11 != null) {
                y11.connect(channel, f11, new DirectConnectAdapter$connectP2P$1$1(this));
                unit = Unit.f74408a;
            }
            if (unit != null) {
                return;
            }
        }
        A(2023);
    }

    /* access modifiers changed from: private */
    public final WifiP2pManager y() {
        return (WifiP2pManager) this.f67995e.getValue();
    }

    /* access modifiers changed from: private */
    public static final WifiP2pManager z() {
        Object systemService = Utils.a().getApplicationContext().getSystemService("wifip2p");
        if (systemService instanceof WifiP2pManager) {
            return (WifiP2pManager) systemService;
        }
        return null;
    }

    public void c() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            this.f68003m.removeCallbacksAndMessages((Object) null);
            this.f67998h = null;
            this.f67999i = null;
            this.f68001k = 0;
            this.f68000j = false;
            i.e(i.f68106a, y(), this.f67997g, false, false, false, false, 60, (Object) null);
            this.f67997g = null;
            J();
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r22 = Result.m4exceptionOrNullimpl(obj);
        if (r22 != null) {
            g gVar = g.f68105a;
            String e11 = e();
            g.d(gVar, e11 + " --> stop() --> p2p stop Exception = " + r22, false, 2, (Object) null);
        }
    }

    public void d() {
        g gVar = g.f68105a;
        String e11 = e();
        g.b(gVar, e11 + " --> start() --> 开启直连....", false, 2, (Object) null);
        D();
        F();
        this.f68003m.postDelayed(this.f68004n, 90000);
    }
}
