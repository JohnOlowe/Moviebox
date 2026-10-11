package com.transsion.transfer.wifi.create.adapter;

import android.net.wifi.p2p.WifiP2pConfig;
import android.net.wifi.p2p.WifiP2pGroup;
import android.net.wifi.p2p.WifiP2pInfo;
import android.net.wifi.p2p.WifiP2pManager;
import android.os.Build;
import android.os.Looper;
import android.provider.Settings;
import android.text.TextUtils;
import com.blankj.utilcode.util.Utils;
import com.transsion.transfer.wifi.util.WifiUtils;
import com.transsion.transfer.wifi.util.g;
import com.transsion.transfer.wifi.util.i;
import java.lang.reflect.Method;
import java.net.InetAddress;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;

/* compiled from: source */
public final class P2PWifiAdapter extends b {

    /* renamed from: d  reason: collision with root package name */
    private final int f68021d = 10;

    /* renamed from: e  reason: collision with root package name */
    private int f68022e;
    /* access modifiers changed from: private */

    /* renamed from: f  reason: collision with root package name */
    public int f68023f;

    /* renamed from: g  reason: collision with root package name */
    private final Lazy f68024g = LazyKt.b(new j());

    /* renamed from: h  reason: collision with root package name */
    private WifiP2pManager.Channel f68025h;

    /* compiled from: source */
    public static final class a implements WifiP2pManager.ActionListener {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ P2PWifiAdapter f68026a;

        a(P2PWifiAdapter p2PWifiAdapter) {
            this.f68026a = p2PWifiAdapter;
        }

        public void onFailure(int i11) {
            g gVar = g.f68105a;
            String b11 = this.f68026a.b();
            String b12 = i.f68106a.b(i11);
            g.b(gVar, b11 + " --> setDeviceName() --> 反射创建 --> onFailure() --> reason = " + b12 + " --> 失败重试", false, 2, (Object) null);
            this.f68026a.E();
        }

        public void onSuccess() {
            String string = Settings.Global.getString(Utils.a().getApplicationContext().getContentResolver(), "wifi_p2p_device_name");
            g gVar = g.f68105a;
            String b11 = this.f68026a.b();
            g.b(gVar, b11 + " --> setDeviceName() --> 反射创建 --> onSuccess() --> deviceName = " + string, false, 2, (Object) null);
            this.f68026a.s();
        }
    }

    /* access modifiers changed from: private */
    public static final void A(P2PWifiAdapter p2PWifiAdapter, WifiP2pGroup wifiP2pGroup, WifiP2pInfo wifiP2pInfo) {
        if (wifiP2pInfo != null) {
            InetAddress inetAddress = wifiP2pInfo.groupOwnerAddress;
            g gVar = g.f68105a;
            String b11 = p2PWifiAdapter.b();
            g.b(gVar, b11 + " --> requestConnectionInfo() --> Group Owner Address = " + inetAddress, false, 2, (Object) null);
            String v11 = p2PWifiAdapter.v(inetAddress);
            if (!TextUtils.isEmpty(v11)) {
                lv.a e11 = p2PWifiAdapter.e();
                if (e11 != null) {
                    e11.H(wifiP2pGroup.getNetworkName());
                }
                lv.a e12 = p2PWifiAdapter.e();
                if (e12 != null) {
                    e12.G(wifiP2pGroup.getPassphrase());
                }
                lv.a e13 = p2PWifiAdapter.e();
                if (e13 != null) {
                    e13.F(v11);
                }
                String b12 = p2PWifiAdapter.b();
                g.b(gVar, b12 + " --> requestConnectionInfo() --> 最终ip为 correctIp = " + v11, false, 2, (Object) null);
                n0 c11 = p2PWifiAdapter.c();
                if (c11 != null) {
                    t1 unused = k.d(c11, (CoroutineContext) null, (CoroutineStart) null, new P2PWifiAdapter$requestConnectionInfo$1$1$1(p2PWifiAdapter, (Continuation<? super P2PWifiAdapter$requestConnectionInfo$1$1$1>) null), 3, (Object) null);
                    return;
                }
                return;
            }
            String b13 = p2PWifiAdapter.b();
            g.b(gVar, b13 + " --> requestConnectionInfo() --> 获取可连接Ip失败 --> correctIp 为空", false, 2, (Object) null);
            p2PWifiAdapter.D();
            return;
        }
        g gVar2 = g.f68105a;
        String b14 = p2PWifiAdapter.b();
        g.b(gVar2, b14 + " --> requestConnectionInfo() --> 获取可连接信息失败 (p2pInfo == null)", false, 2, (Object) null);
        p2PWifiAdapter.D();
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x008c, code lost:
        if (r10 == null) goto L_0x008e;
     */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x0034  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x0078  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0026  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object B(kotlin.coroutines.Continuation r10) {
        /*
            r9 = this;
            boolean r0 = r10 instanceof com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter$requestGroupInfo$1
            if (r0 == 0) goto L_0x0013
            r0 = r10
            com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter$requestGroupInfo$1 r0 = (com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter$requestGroupInfo$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter$requestGroupInfo$1 r0 = new com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter$requestGroupInfo$1
            r0.<init>(r9, r10)
        L_0x0018:
            java.lang.Object r10 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 2
            r4 = 0
            r5 = 1
            r6 = 0
            if (r2 == 0) goto L_0x0034
            if (r2 != r5) goto L_0x002c
            kotlin.ResultKt.b(r10)
            goto L_0x0074
        L_0x002c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x0034:
            kotlin.ResultKt.b(r10)
            int r10 = r9.f68023f
            int r2 = r9.f68021d
            if (r10 < r2) goto L_0x0045
            r10 = 101(0x65, float:1.42E-43)
            r9.x(r10)
            kotlin.Unit r10 = kotlin.Unit.f74408a
            return r10
        L_0x0045:
            com.transsion.transfer.wifi.util.g r10 = com.transsion.transfer.wifi.util.g.f68105a
            java.lang.String r2 = r9.b()
            int r7 = r9.f68023f
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            r8.append(r2)
            java.lang.String r2 = " --> requestGroupInfo() --> Wi-Fi P2P 创建成功之后，将自己添加到群组 --> 第"
            r8.append(r2)
            r8.append(r7)
            java.lang.String r2 = " 次获取热点相关信息"
            r8.append(r2)
            java.lang.String r2 = r8.toString()
            com.transsion.transfer.wifi.util.g.b(r10, r2, r4, r3, r6)
            r0.label = r5
            r7 = 300(0x12c, double:1.48E-321)
            java.lang.Object r10 = kotlinx.coroutines.u0.a(r7, r0)
            if (r10 != r1) goto L_0x0074
            return r1
        L_0x0074:
            android.net.wifi.p2p.WifiP2pManager$Channel r10 = r9.f68025h
            if (r10 == 0) goto L_0x008e
            android.net.wifi.p2p.WifiP2pManager r10 = r9.w()
            if (r10 == 0) goto L_0x008b
            android.net.wifi.p2p.WifiP2pManager$Channel r0 = r9.f68025h
            com.transsion.transfer.wifi.create.adapter.k r1 = new com.transsion.transfer.wifi.create.adapter.k
            r1.<init>(r9)
            r10.requestGroupInfo(r0, r1)
            kotlin.Unit r10 = kotlin.Unit.f74408a
            goto L_0x008c
        L_0x008b:
            r10 = r6
        L_0x008c:
            if (r10 != 0) goto L_0x00ab
        L_0x008e:
            com.transsion.transfer.wifi.util.g r10 = com.transsion.transfer.wifi.util.g.f68105a
            java.lang.String r0 = r9.b()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r0)
            java.lang.String r0 = " --> requestGroupInfo() --> p2pChannel == null --> 失败重试 --> retryCreate()"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
            com.transsion.transfer.wifi.util.g.b(r10, r0, r4, r3, r6)
            r9.E()
        L_0x00ab:
            kotlin.Unit r10 = kotlin.Unit.f74408a
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter.B(kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* access modifiers changed from: private */
    public static final void C(P2PWifiAdapter p2PWifiAdapter, WifiP2pGroup wifiP2pGroup) {
        if (wifiP2pGroup != null) {
            g gVar = g.f68105a;
            String b11 = p2PWifiAdapter.b();
            g.b(gVar, b11 + " --> requestGroupInfo() --> requestGroupInfo() --> 获取Group信息成功,开始获取连接信息", false, 2, (Object) null);
            p2PWifiAdapter.z(wifiP2pGroup);
            return;
        }
        g gVar2 = g.f68105a;
        String b12 = p2PWifiAdapter.b();
        g.b(gVar2, b12 + " --> requestGroupInfo() --> 获取Group信息失败 --> wifiP2pGroup == null", false, 2, (Object) null);
        p2PWifiAdapter.D();
    }

    private final void D() {
        n0 c11 = c();
        if (c11 != null) {
            t1 unused = k.d(c11, (CoroutineContext) null, (CoroutineStart) null, new P2PWifiAdapter$retry$1(this, (Continuation<? super P2PWifiAdapter$retry$1>) null), 3, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void E() {
        int i11 = this.f68022e + 1;
        this.f68022e = i11;
        if (i11 <= this.f68021d) {
            g gVar = g.f68105a;
            String b11 = b();
            int i12 = this.f68022e;
            g.b(gVar, b11 + " --> retryCreate() --> 重新创建热点 -- 失败次数 = " + i12, false, 2, (Object) null);
            int i13 = this.f68022e;
            if (i13 <= 1 || i13 == 5) {
                r();
                return;
            }
            n0 c11 = c();
            if (c11 != null) {
                t1 unused = k.d(c11, (CoroutineContext) null, (CoroutineStart) null, new P2PWifiAdapter$retryCreate$1(this, (Continuation<? super P2PWifiAdapter$retryCreate$1>) null), 3, (Object) null);
                return;
            }
            return;
        }
        g gVar2 = g.f68105a;
        String b12 = b();
        int i14 = this.f68022e;
        g.b(gVar2, b12 + " --> retryCreate() --> 重试次数 = " + i14 + "，判定创建热点失败", false, 2, (Object) null);
        x(102);
    }

    private final void F() {
        Object obj;
        String str;
        String str2;
        String str3;
        a aVar = new a(this);
        try {
            Result.Companion companion = Result.Companion;
            WifiP2pManager w11 = w();
            if (w11 != null) {
                Method declaredMethod = w11.getClass().getDeclaredMethod("setDeviceName", new Class[]{WifiP2pManager.Channel.class, String.class, WifiP2pManager.ActionListener.class});
                g gVar = g.f68105a;
                String b11 = b();
                int i11 = Build.VERSION.SDK_INT;
                lv.a e11 = e();
                if (e11 != null) {
                    str = e11.p();
                } else {
                    str = null;
                }
                lv.a e12 = e();
                if (e12 != null) {
                    str2 = e12.m();
                } else {
                    str2 = null;
                }
                g.b(gVar, b11 + " --> setDeviceName() --> API < 29 -- Android" + i11 + "设备(Q以上下) 创建 --> WIFI名称 = " + str + " -- WIFI频段 = " + str2, false, 2, (Object) null);
                WifiP2pManager w12 = w();
                WifiP2pManager.Channel channel = this.f68025h;
                lv.a e13 = e();
                if (e13 != null) {
                    str3 = e13.p();
                } else {
                    str3 = null;
                }
                declaredMethod.invoke(w12, new Object[]{channel, str3, aVar});
            }
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r02 = Result.m4exceptionOrNullimpl(obj);
        if (r02 != null) {
            g.d(g.f68105a, b() + " --> setDeviceName() --> Build.VERSION.SDK_INT < Q --> 反射创建失败 -->exception = " + r02 + " --> 失败重试", false, 2, (Object) null);
            E();
        }
    }

    /* access modifiers changed from: private */
    public static final WifiP2pManager G() {
        Object systemService = Utils.a().getApplicationContext().getSystemService("wifip2p");
        if (systemService instanceof WifiP2pManager) {
            return (WifiP2pManager) systemService;
        }
        return null;
    }

    private final void r() {
        Ref.IntRef intRef = new Ref.IntRef();
        n0 c11 = c();
        if (c11 != null) {
            t1 unused = k.d(c11, y0.b(), (CoroutineStart) null, new P2PWifiAdapter$closeWifiAndReCreateHot$1(intRef, this, (Continuation<? super P2PWifiAdapter$closeWifiAndReCreateHot$1>) null), 2, (Object) null);
        }
    }

    /* access modifiers changed from: private */
    public final void s() {
        Unit unit;
        WifiP2pManager.Channel channel = this.f68025h;
        if (channel != null) {
            WifiP2pManager w11 = w();
            if (w11 != null) {
                w11.createGroup(channel, new P2PWifiAdapter$createGroup$1$1(this));
                unit = Unit.f74408a;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        g.b(g.f68105a, b() + " --> createGroup() --> p2pChannel == null --> 失败重试", false, 2, (Object) null);
        E();
    }

    private final void t(WifiP2pConfig.Builder builder) {
        Unit unit;
        WifiP2pManager.Channel channel = this.f68025h;
        if (channel != null) {
            WifiP2pManager w11 = w();
            if (w11 != null) {
                w11.createGroup(channel, builder.build(), new P2PWifiAdapter$createGroupQ$1$1(this));
                unit = Unit.f74408a;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        g.b(g.f68105a, b() + " --> createGroupQ() --> p2pChannel == null --> 失败重试", false, 2, (Object) null);
        E();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v11, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v12, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r3v13, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private final void u() {
        /*
            r10 = this;
            lv.a r0 = r10.e()
            java.lang.String r1 = ""
            if (r0 == 0) goto L_0x000e
            java.lang.String r0 = r0.p()
            if (r0 != 0) goto L_0x000f
        L_0x000e:
            r0 = r1
        L_0x000f:
            r2 = 0
            kotlin.Result$Companion r3 = kotlin.Result.Companion     // Catch:{ all -> 0x0028 }
            com.transsion.transfer.wifi.util.b r3 = com.transsion.transfer.wifi.util.b.f68098a     // Catch:{ all -> 0x0028 }
            java.lang.String r3 = r3.a(r0)     // Catch:{ all -> 0x0028 }
            r4 = 8
            java.lang.String r3 = r3.substring(r2, r4)     // Catch:{ all -> 0x0028 }
            java.lang.String r4 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r4)     // Catch:{ all -> 0x0028 }
            java.lang.Object r3 = kotlin.Result.m1constructorimpl(r3)     // Catch:{ all -> 0x0028 }
            goto L_0x0033
        L_0x0028:
            r3 = move-exception
            kotlin.Result$Companion r4 = kotlin.Result.Companion
            java.lang.Object r3 = kotlin.ResultKt.a(r3)
            java.lang.Object r3 = kotlin.Result.m1constructorimpl(r3)
        L_0x0033:
            java.lang.Throwable r4 = kotlin.Result.m4exceptionOrNullimpl(r3)
            if (r4 != 0) goto L_0x003a
            r1 = r3
        L_0x003a:
            java.lang.String r1 = (java.lang.String) r1
            android.net.wifi.p2p.WifiP2pConfig$Builder r3 = com.transsion.transfer.wifi.create.adapter.d.a()
            android.net.wifi.p2p.WifiP2pConfig$Builder r3 = r3.setNetworkName(r0)
            android.net.wifi.p2p.WifiP2pConfig$Builder r3 = r3.setPassphrase(r1)
            java.lang.String r4 = "setPassphrase(...)"
            kotlin.jvm.internal.Intrinsics.g(r3, r4)
            lv.a r4 = r10.e()
            r5 = 2
            r6 = 1
            if (r4 == 0) goto L_0x0061
            boolean r4 = r4.a()
            if (r4 != r6) goto L_0x0061
            android.net.wifi.p2p.WifiP2pConfig.Builder unused = r3.setGroupOperatingBand(r5)
            java.lang.String r4 = "5G"
            goto L_0x0066
        L_0x0061:
            android.net.wifi.p2p.WifiP2pConfig.Builder unused = r3.setGroupOperatingBand(r6)
            java.lang.String r4 = "2.4G"
        L_0x0066:
            com.transsion.transfer.wifi.util.g r6 = com.transsion.transfer.wifi.util.g.f68105a
            java.lang.String r7 = r10.b()
            int r8 = android.os.Build.VERSION.SDK_INT
            java.lang.StringBuilder r9 = new java.lang.StringBuilder
            r9.<init>()
            r9.append(r7)
            java.lang.String r7 = " --> createWifiP2pGroup() --> API >= 29 -- Android"
            r9.append(r7)
            r9.append(r8)
            java.lang.String r7 = "设备(Q及其以上) 创建 --> WIFI名称 = "
            r9.append(r7)
            r9.append(r0)
            java.lang.String r0 = " -- 密码 = "
            r9.append(r0)
            r9.append(r1)
            java.lang.String r0 = " -- WIFI频段 = "
            r9.append(r0)
            r9.append(r4)
            java.lang.String r0 = r9.toString()
            r1 = 0
            com.transsion.transfer.wifi.util.g.b(r6, r0, r2, r5, r1)
            r10.t(r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.transfer.wifi.create.adapter.P2PWifiAdapter.u():void");
    }

    private final String v(InetAddress inetAddress) {
        WifiUtils wifiUtils = WifiUtils.f68095a;
        String g11 = wifiUtils.g(inetAddress);
        if (!TextUtils.isEmpty(g11)) {
            g gVar = g.f68105a;
            String b11 = b();
            g.b(gVar, b11 + " --> getCorrectIp() --> ip --> getCorrectOwnerAddress() = " + g11, false, 2, (Object) null);
            return g11;
        }
        String l11 = wifiUtils.l();
        g gVar2 = g.f68105a;
        String b12 = b();
        g.b(gVar2, b12 + " --> getCorrectIp() --> ip --> localIP() = " + l11, false, 2, (Object) null);
        return l11;
    }

    private final WifiP2pManager w() {
        return (WifiP2pManager) this.f68024g.getValue();
    }

    private final void x(int i11) {
        n0 c11 = c();
        if (c11 != null) {
            t1 unused = k.d(c11, (CoroutineContext) null, (CoroutineStart) null, new P2PWifiAdapter$onFail$1(this, i11, (Continuation<? super P2PWifiAdapter$onFail$1>) null), 3, (Object) null);
        }
    }

    private final void z(WifiP2pGroup wifiP2pGroup) {
        Unit unit;
        WifiP2pManager.Channel channel = this.f68025h;
        if (channel != null) {
            WifiP2pManager w11 = w();
            if (w11 != null) {
                w11.requestConnectionInfo(channel, new l(this, wifiP2pGroup));
                unit = Unit.f74408a;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        g.b(g.f68105a, b() + " --> requestConnectionInfo() --> p2pChannel == null --> 失败重试 --> retryCreate()", false, 2, (Object) null);
        E();
    }

    public Object a(Continuation continuation) {
        WifiP2pManager.Channel channel;
        g gVar = g.f68105a;
        g.b(gVar, b() + " --> createWifiHot() --> start", false, 2, (Object) null);
        WifiP2pManager w11 = w();
        if (w11 != null) {
            channel = w11.initialize(Utils.a().getApplicationContext(), Looper.getMainLooper(), (WifiP2pManager.ChannelListener) null);
        } else {
            channel = null;
        }
        this.f68025h = channel;
        int i11 = Build.VERSION.SDK_INT;
        if (WifiUtils.f68095a.s()) {
            g.b(gVar, b() + " --> createWifiHot() --> Android" + i11 + "设备(Q以下) 开始创建P2P WIFI热点", false, 2, (Object) null);
            F();
        } else {
            g.b(gVar, b() + " --> createWifiHot() --> Android" + i11 + "设备(Q及其以上) 开始创建P2P WIFI热点", false, 2, (Object) null);
            u();
        }
        return Unit.f74408a;
    }

    public void f() {
        y();
        g((n0) null);
        h((com.transsion.transfer.wifi.create.a) null);
        this.f68025h = null;
    }

    public void y() {
        Object obj;
        try {
            Result.Companion companion = Result.Companion;
            i.f68106a.d(w(), this.f68025h, true, false, false, true);
            obj = Result.m1constructorimpl(Unit.f74408a);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            obj = Result.m1constructorimpl(ResultKt.a(th2));
        }
        Throwable r02 = Result.m4exceptionOrNullimpl(obj);
        if (r02 != null) {
            g gVar = g.f68105a;
            String b11 = b();
            g.d(gVar, b11 + " --> releaseWifiP2P() --> 关闭P2P频段异常 -- it = " + r02, false, 2, (Object) null);
        }
    }
}
