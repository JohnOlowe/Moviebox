package com.transsion.transfer.wifi.ui;

import android.app.Activity;
import android.content.Intent;
import android.net.Network;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import androidx.lifecycle.y0;
import com.cloud.tmc.kernel.utils.NetworkUtil;
import com.google.zxing.BarcodeFormat;
import com.gyf.immersionbar.ImmersionBar;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.transfer.R$string;
import com.transsion.transfer.impl.ClientViewModel;
import com.transsion.transfer.impl.TransferStatusActivity;
import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.wifi.connect.TransferWifiConnectDialog;
import com.transsion.transfer.wifi.connect.WifiConnectionManager;
import com.transsion.transfer.wifi.connect.b;
import com.transsion.transfer.wifi.permission.PermissionsActivity;
import com.transsion.transfer.wifi.permission.d;
import com.transsion.transfer.wifi.qrcode.QrCodeUtil;
import com.transsion.transfer.wifi.util.WifiUtils;
import com.transsion.transfer.wifi.util.g;
import f.j;
import iv.h;
import java.net.InetAddress;
import java.util.List;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import xe.k;

@Metadata(d1 = {"\u0000x\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\nJ\u0017\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0011\u0010\u000eJ\u000f\u0010\u0012\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0012\u0010\u0004J\u001f\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001b\u001a\u00020\u00052\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0014¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u001d\u0010\u0004J\u000f\u0010\u001f\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0005H\u0014¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0002H\u0016¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\u000bH\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010'\u001a\u00020\u001eH\u0016¢\u0006\u0004\b'\u0010 J\u000f\u0010(\u001a\u00020\u0005H\u0016¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\u0005H\u0016¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\u0005H\u0016¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\u0005H\u0016¢\u0006\u0004\b+\u0010\u0004J\u000f\u0010,\u001a\u00020\u0005H\u0016¢\u0006\u0004\b,\u0010\u0004J\u000f\u0010-\u001a\u00020\u0005H\u0016¢\u0006\u0004\b-\u0010\u0004J\r\u0010.\u001a\u00020\u0005¢\u0006\u0004\b.\u0010\u0004R\u001b\u00104\u001a\u00020/8BX\u0002¢\u0006\f\n\u0004\b0\u00101\u001a\u0004\b2\u00103R\u0018\u00107\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b5\u00106R\u0016\u0010:\u001a\u00020\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b8\u00109R\u0016\u0010>\u001a\u00020;8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020\u001e8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u00109R\u0018\u0010D\u001a\u0004\u0018\u00010A8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0014\u0010H\u001a\u00020E8\u0002X\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\u001c\u0010M\u001a\b\u0012\u0004\u0012\u00020J0I8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u001a\u0010S\u001a\u00020N8\u0016X\u0004¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010R¨\u0006T"}, d2 = {"Lcom/transsion/transfer/wifi/ui/WifiConnectActivity;", "Lcom/transsion/baseui/activity/BaseNewActivity;", "Lgv/c;", "<init>", "()V", "", "d1", "Llv/a;", "wifiInfoModel", "p1", "(Llv/a;)V", "", "scannedText", "j1", "(Ljava/lang/String;)V", "X0", "ip", "Z0", "r1", "Landroid/view/View;", "view", "", "marginTop", "o1", "(Landroid/view/View;I)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "onResume", "", "q0", "()Z", "onPause", "onDestroy", "f1", "()Lgv/c;", "i0", "()Ljava/lang/String;", "setImmersionStatusBar", "o0", "p0", "n0", "s0", "t0", "retryLoadData", "Y0", "Lcom/transsion/transfer/impl/ClientViewModel;", "i", "Lkotlin/Lazy;", "e1", "()Lcom/transsion/transfer/impl/ClientViewModel;", "clientViewModel", "j", "Ljava/lang/String;", "serverIp", "k", "Z", "clientReleaseTag", "", "l", "J", "onScanNotSupportTime", "m", "transferLaunched", "Lcom/transsion/transfer/wifi/connect/TransferWifiConnectDialog;", "n", "Lcom/transsion/transfer/wifi/connect/TransferWifiConnectDialog;", "loadingDialog", "Lxe/a;", "o", "Lxe/a;", "callback", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "p", "Landroidx/activity/result/b;", "permissionResult", "Lhj/b;", "q", "Lhj/b;", "getLogViewConfig", "()Lhj/b;", "logViewConfig", "Transfer_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class WifiConnectActivity extends BaseNewActivity<gv.c> {

    /* renamed from: i  reason: collision with root package name */
    private final Lazy f68046i = LazyKt.b(new g(this));
    /* access modifiers changed from: private */

    /* renamed from: j  reason: collision with root package name */
    public String f68047j;
    /* access modifiers changed from: private */

    /* renamed from: k  reason: collision with root package name */
    public boolean f68048k;

    /* renamed from: l  reason: collision with root package name */
    private long f68049l = System.currentTimeMillis();

    /* renamed from: m  reason: collision with root package name */
    private boolean f68050m;

    /* renamed from: n  reason: collision with root package name */
    private TransferWifiConnectDialog f68051n;

    /* renamed from: o  reason: collision with root package name */
    private final xe.a f68052o = new a(this);

    /* renamed from: p  reason: collision with root package name */
    private androidx.activity.result.b f68053p = registerForActivityResult(new j(), new h(this));

    /* renamed from: q  reason: collision with root package name */
    private final hj.b f68054q = new hj.b("wifi_connect_page", false, 2, (DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a implements xe.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WifiConnectActivity f68055a;

        a(WifiConnectActivity wifiConnectActivity) {
            this.f68055a = wifiConnectActivity;
        }

        public void a(List list) {
            Intrinsics.h(list, "resultPoints");
        }

        public void b(xe.c cVar) {
            Intrinsics.h(cVar, "result");
            if (cVar.e() != null) {
                ((gv.c) this.f68055a.getMViewBinding()).f73707d.pause();
                String e11 = cVar.e();
                WifiConnectActivity wifiConnectActivity = this.f68055a;
                Intrinsics.e(e11);
                wifiConnectActivity.j1(e11);
            }
        }
    }

    /* compiled from: source */
    public static final class b implements com.transsion.transfer.wifi.connect.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WifiConnectActivity f68056a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ lv.a f68057b;

        b(WifiConnectActivity wifiConnectActivity, lv.a aVar) {
            this.f68056a = wifiConnectActivity;
            this.f68057b = aVar;
        }

        public void a(Network network) {
            b.a.b(this, network);
        }

        public void b(int i11) {
            g gVar = g.f68105a;
            String classTag = this.f68056a.getClassTag();
            g.h(gVar, classTag + " --> connectWifi() --> onFail() --> code = " + i11, false, 2, (Object) null);
            ((gv.c) this.f68056a.getMViewBinding()).f73707d.resume();
            this.f68056a.Y0();
            uh.b.f35468a.e(this.f68056a.getResources().getString(R$string.transfer_wifi_connect_dialog_failed));
        }

        public void c(InetAddress inetAddress) {
            b.a.e(this, inetAddress);
        }

        public void d(int i11) {
            b.a.a(this, i11);
        }

        public void e(String str) {
            Intrinsics.h(str, "ip");
            b.a.c(this, str);
            String l11 = WifiUtils.f68095a.l();
            StringBuilder sb2 = new StringBuilder();
            sb2.append("onParsingSuccess: ip:");
            sb2.append(str);
            sb2.append(", WifiUtils.getLocalIP():");
            sb2.append(l11);
            if (this.f68056a.f68048k) {
                this.f68056a.Z0(str);
            } else {
                this.f68056a.f68047j = str;
            }
        }

        public void onStart() {
            b.a.d(this);
            this.f68056a.p1(this.f68057b);
        }
    }

    /* compiled from: source */
    static final class c implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f68058a;

        c(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f68058a = function1;
        }

        public final Function a() {
            return this.f68058a;
        }

        public final boolean equals(Object obj) {
            if (!(obj instanceof c0) || !(obj instanceof FunctionAdapter)) {
                return false;
            }
            return Intrinsics.c(a(), ((FunctionAdapter) obj).a());
        }

        public final int hashCode() {
            return a().hashCode();
        }

        public final /* synthetic */ void onChanged(Object obj) {
            this.f68058a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public static final ClientViewModel W0(WifiConnectActivity wifiConnectActivity) {
        return (ClientViewModel) new v0((y0) wifiConnectActivity).a(ClientViewModel.class);
    }

    private final void X0(lv.a aVar) {
        WifiConnectionManager.f67967a.n(this, aVar, v.a(this), new b(this, aVar));
    }

    /* access modifiers changed from: private */
    public final void Z0(String str) {
        TransferClient.a aVar = TransferClient.f67800t;
        TransferClient.a.m(aVar, str, WifiUtils.f68095a.l(), (String) null, new k(this), 4, (Object) null);
        kv.b.f75613a.n(aVar.k());
    }

    /* access modifiers changed from: private */
    public static final Unit a1(WifiConnectActivity wifiConnectActivity) {
        wifiConnectActivity.e1().k(new n(wifiConnectActivity));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit b1(WifiConnectActivity wifiConnectActivity, boolean z10, String str) {
        Intrinsics.h(str, "error");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("connectWifi connect res:");
        sb2.append(z10);
        if (!z10) {
            wifiConnectActivity.e1().k(new e(wifiConnectActivity));
        } else {
            kv.b.f75613a.e(TransferClient.f67800t.k());
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit c1(WifiConnectActivity wifiConnectActivity, boolean z10, String str) {
        Intrinsics.h(str, "autoError");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("connectWifi auto retry connect res:");
        sb2.append(z10);
        sb2.append(", autoError:");
        sb2.append(str);
        if (!z10) {
            kv.b.f75613a.d(str, TransferClient.f67800t.k());
            wifiConnectActivity.Y0();
            WifiConnectionManager.f67967a.s();
            t1 unused = k.d(v.a(wifiConnectActivity), kotlinx.coroutines.y0.c(), (CoroutineStart) null, new WifiConnectActivity$doConnect$1$1$1$1(wifiConnectActivity, (Continuation<? super WifiConnectActivity$doConnect$1$1$1$1>) null), 2, (Object) null);
        } else {
            kv.b.f75613a.e(TransferClient.f67800t.k());
        }
        return Unit.f74408a;
    }

    private final void d1() {
        ((gv.c) getMViewBinding()).f73707d.setDecoderFactory(new k(CollectionsKt.o(BarcodeFormat.QR_CODE, BarcodeFormat.CODE_39)));
        ((gv.c) getMViewBinding()).f73707d.initializeFromIntent(getIntent());
        ((gv.c) getMViewBinding()).f73707d.decodeContinuous(this.f68052o);
    }

    private final ClientViewModel e1() {
        return (ClientViewModel) this.f68046i.getValue();
    }

    /* access modifiers changed from: private */
    public static final void g1(WifiConnectActivity wifiConnectActivity, View view) {
        wifiConnectActivity.finish();
    }

    /* access modifiers changed from: private */
    public static final Unit h1(WifiConnectActivity wifiConnectActivity, Boolean bool) {
        if (bool.booleanValue() && !wifiConnectActivity.f68050m) {
            kv.b.f75613a.e(TransferClient.f67800t.k());
            wifiConnectActivity.f68050m = true;
            wifiConnectActivity.r1();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit i1(WifiConnectActivity wifiConnectActivity) {
        wifiConnectActivity.f68048k = true;
        String str = wifiConnectActivity.f68047j;
        if (str != null) {
            wifiConnectActivity.Z0(str);
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public final void j1(String str) {
        g gVar = g.f68105a;
        String classTag = getClassTag();
        g.b(gVar, classTag + " --> onScanSuccess() --> scannedText = " + str + " --> 扫码成功 开始解析 建立连接", false, 2, (Object) null);
        QrCodeUtil.f68042a.e(str, new l(this));
    }

    /* access modifiers changed from: private */
    public static final Unit k1(WifiConnectActivity wifiConnectActivity, lv.a aVar) {
        if (aVar == null) {
            uh.b.f35468a.e(wifiConnectActivity.getResources().getString(R$string.transfer_wifi_connect_error_tip_no_mb_qr_code, new Object[]{com.blankj.utilcode.util.c.c()}));
            ((gv.c) wifiConnectActivity.getMViewBinding()).f73707d.resume();
        } else if (!TextUtils.equals(NetworkUtil.NETWORK_TYPE_5G, aVar.m()) || WifiUtils.f68095a.n()) {
            g gVar = g.f68105a;
            String classTag = wifiConnectActivity.getClassTag();
            String m11 = aVar.m();
            g.b(gVar, classTag + " --> onScanSuccess() --> 预期使用" + m11 + "通道，且设备支持 -- 开始连接....", false, 2, (Object) null);
            av.c cVar = av.c.f64458a;
            if (!cVar.c() || !cVar.a()) {
                wifiConnectActivity.X0(aVar);
            } else {
                cVar.g(new m(wifiConnectActivity, aVar));
            }
        } else {
            if (System.currentTimeMillis() - wifiConnectActivity.f68049l > 1000) {
                uh.b.f35468a.e(wifiConnectActivity.getResources().getString(R$string.transfer_wifi_connect_error_tip_no_support));
            }
            ((gv.c) wifiConnectActivity.getMViewBinding()).f73707d.resume();
            g gVar2 = g.f68105a;
            String classTag2 = wifiConnectActivity.getClassTag();
            g.d(gVar2, classTag2 + " --> onScanSuccess() --> 预期使用5G通道，但是设备不支持", false, 2, (Object) null);
            wifiConnectActivity.f68049l = System.currentTimeMillis();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit l1(WifiConnectActivity wifiConnectActivity, lv.a aVar) {
        ((gv.c) wifiConnectActivity.getMViewBinding()).getRoot().post(new o(wifiConnectActivity, aVar));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void m1(WifiConnectActivity wifiConnectActivity, lv.a aVar) {
        wifiConnectActivity.X0(aVar);
    }

    /* access modifiers changed from: private */
    public static final void n1(WifiConnectActivity wifiConnectActivity, ActivityResult activityResult) {
        Intrinsics.h(activityResult, "result");
        if (activityResult.getResultCode() != -1) {
            wifiConnectActivity.finish();
        }
    }

    private final void o1(View view, int i11) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
        bVar.topMargin = i11;
        view.setLayoutParams(bVar);
    }

    /* access modifiers changed from: private */
    public final void p1(lv.a aVar) {
        TransferWifiConnectDialog transferWifiConnectDialog = new TransferWifiConnectDialog();
        transferWifiConnectDialog.p0(new f());
        transferWifiConnectDialog.q0(aVar);
        this.f68051n = transferWifiConnectDialog;
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
        transferWifiConnectDialog.show(supportFragmentManager, "TransferWifiConnectDialog");
    }

    /* access modifiers changed from: private */
    public static final Unit q1() {
        WifiConnectionManager.f67967a.b(2001);
        return Unit.f74408a;
    }

    private final void r1() {
        finish();
        TransferStatusActivity.f67769l.b(this);
    }

    public final void Y0() {
        Unit unit;
        try {
            Result.Companion companion = Result.Companion;
            TransferWifiConnectDialog transferWifiConnectDialog = this.f68051n;
            if (transferWifiConnectDialog != null) {
                transferWifiConnectDialog.dismissAllowingStateLoss();
                unit = Unit.f74408a;
            } else {
                unit = null;
            }
            Result.m1constructorimpl(unit);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.Companion;
            Result.m1constructorimpl(ResultKt.a(th2));
        }
        this.f68051n = null;
    }

    /* renamed from: f1 */
    public gv.c getViewBinding() {
        gv.c c11 = gv.c.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public hj.b getLogViewConfig() {
        return this.f68054q;
    }

    public String i0() {
        return "";
    }

    public void n0() {
        ((gv.c) getMViewBinding()).f73705b.setOnClickListener(new d(this));
    }

    public void o0() {
        d1();
        e1().o().j(this, new c(new i(this)));
        int statusBarHeight = ImmersionBar.getStatusBarHeight((Activity) this);
        AppCompatImageView appCompatImageView = ((gv.c) getMViewBinding()).f73705b;
        Intrinsics.g(appCompatImageView, "ivClose");
        o1(appCompatImageView, statusBarHeight);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        TransferClient.f67800t.e(new j(this));
        h.f74115s.a();
        super.onCreate(bundle);
        getWindow().addFlags(128);
        ImmersionBar.with((Activity) this).transparentBar().init();
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
    }

    public void onPause() {
        super.onPause();
        ((gv.c) getMViewBinding()).f73707d.pause();
    }

    public void onResume() {
        super.onResume();
        ((gv.c) getMViewBinding()).f73707d.resume();
    }

    public boolean q0() {
        return false;
    }

    public boolean setImmersionStatusBar() {
        return false;
    }

    public void t0() {
        super.t0();
        d dVar = d.f68041a;
        if (!dVar.g(dVar.c())) {
            Intent intent = new Intent(this, PermissionsActivity.class);
            intent.setAction("com.transsion.transfer.wifi.util.receive");
            this.f68053p.a(intent);
        }
    }

    public void p0() {
    }

    public void retryLoadData() {
    }

    public void s0() {
    }
}
