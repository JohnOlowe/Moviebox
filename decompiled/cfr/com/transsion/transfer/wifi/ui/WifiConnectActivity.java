/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.ui;

import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintLayout$b;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.u;
import androidx.lifecycle.v;
import androidx.lifecycle.v0;
import av.c;
import com.google.zxing.BarcodeFormat;
import com.gyf.immersionbar.ImmersionBar;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;
import com.transsion.baseui.activity.BaseCommonActivity;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.transfer.R$string;
import com.transsion.transfer.impl.ClientViewModel;
import com.transsion.transfer.impl.TransferStatusActivity;
import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.impl.client.TransferClient$a;
import com.transsion.transfer.wifi.connect.TransferWifiConnectDialog;
import com.transsion.transfer.wifi.connect.WifiConnectionManager;
import com.transsion.transfer.wifi.permission.PermissionsActivity;
import com.transsion.transfer.wifi.qrcode.QrCodeUtil;
import com.transsion.transfer.wifi.ui.WifiConnectActivity$a;
import com.transsion.transfer.wifi.ui.WifiConnectActivity$b;
import com.transsion.transfer.wifi.ui.WifiConnectActivity$c;
import com.transsion.transfer.wifi.ui.WifiConnectActivity$doConnect$1$1$1$1;
import com.transsion.transfer.wifi.ui.d;
import com.transsion.transfer.wifi.ui.e;
import com.transsion.transfer.wifi.ui.f;
import com.transsion.transfer.wifi.ui.g;
import com.transsion.transfer.wifi.ui.h;
import com.transsion.transfer.wifi.ui.i;
import com.transsion.transfer.wifi.ui.j;
import com.transsion.transfer.wifi.ui.k;
import com.transsion.transfer.wifi.ui.l;
import com.transsion.transfer.wifi.ui.m;
import com.transsion.transfer.wifi.ui.n;
import com.transsion.transfer.wifi.ui.o;
import com.transsion.transfer.wifi.util.WifiUtils;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.y0;
import kv.b;
import uh.b$a;
import xe.a;

public final class WifiConnectActivity
extends BaseNewActivity {
    private final Lazy i;
    private String j;
    private boolean k;
    private long l;
    private boolean m;
    private TransferWifiConnectDialog n;
    private final a o;
    private androidx.activity.result.b p;
    private final hj.b q;

    public WifiConnectActivity() {
        long l8;
        Object object = new g(this);
        this.i = object = LazyKt.b((Function0)object);
        this.l = l8 = System.currentTimeMillis();
        this.o = object = new WifiConnectActivity$a(this);
        object = new f.j();
        h h9 = new h(this);
        this.p = object = this.registerForActivityResult((f.a)object, h9);
        this.q = object = new hj.b("wifi_connect_page", false, 2, null);
    }

    public static /* synthetic */ Unit F0(WifiConnectActivity wifiConnectActivity, lv.a a9) {
        return WifiConnectActivity.k1(wifiConnectActivity, a9);
    }

    public static /* synthetic */ ClientViewModel G0(WifiConnectActivity wifiConnectActivity) {
        return WifiConnectActivity.W0(wifiConnectActivity);
    }

    public static /* synthetic */ void H0(WifiConnectActivity wifiConnectActivity, ActivityResult activityResult) {
        WifiConnectActivity.n1(wifiConnectActivity, activityResult);
    }

    public static /* synthetic */ Unit I0(WifiConnectActivity wifiConnectActivity) {
        return WifiConnectActivity.a1(wifiConnectActivity);
    }

    public static /* synthetic */ Unit J0(WifiConnectActivity wifiConnectActivity) {
        return WifiConnectActivity.i1(wifiConnectActivity);
    }

    public static /* synthetic */ Unit K0(WifiConnectActivity wifiConnectActivity, lv.a a9) {
        return WifiConnectActivity.l1(wifiConnectActivity, a9);
    }

    public static /* synthetic */ void L0(WifiConnectActivity wifiConnectActivity, lv.a a9) {
        WifiConnectActivity.m1(wifiConnectActivity, a9);
    }

    public static /* synthetic */ Unit M0(WifiConnectActivity wifiConnectActivity, boolean bl, String string2) {
        return WifiConnectActivity.c1(wifiConnectActivity, bl, string2);
    }

    public static /* synthetic */ Unit N0(WifiConnectActivity wifiConnectActivity, Boolean bl) {
        return WifiConnectActivity.h1(wifiConnectActivity, bl);
    }

    public static /* synthetic */ void O0(WifiConnectActivity wifiConnectActivity, View view) {
        WifiConnectActivity.g1(wifiConnectActivity, view);
    }

    public static /* synthetic */ Unit P0() {
        return WifiConnectActivity.q1();
    }

    public static /* synthetic */ Unit Q0(WifiConnectActivity wifiConnectActivity, boolean bl, String string2) {
        return WifiConnectActivity.b1(wifiConnectActivity, bl, string2);
    }

    public static final /* synthetic */ void R0(WifiConnectActivity wifiConnectActivity, String string2) {
        wifiConnectActivity.Z0(string2);
    }

    public static final /* synthetic */ boolean S0(WifiConnectActivity wifiConnectActivity) {
        return wifiConnectActivity.k;
    }

    public static final /* synthetic */ void T0(WifiConnectActivity wifiConnectActivity, String string2) {
        wifiConnectActivity.j1(string2);
    }

    public static final /* synthetic */ void U0(WifiConnectActivity wifiConnectActivity, String string2) {
        wifiConnectActivity.j = string2;
    }

    public static final /* synthetic */ void V0(WifiConnectActivity wifiConnectActivity, lv.a a9) {
        wifiConnectActivity.p1(a9);
    }

    private static final ClientViewModel W0(WifiConnectActivity wifiConnectActivity) {
        v0 v02 = new v0(wifiConnectActivity);
        return (ClientViewModel)v02.a(ClientViewModel.class);
    }

    private final void X0(lv.a a9) {
        WifiConnectionManager wifiConnectionManager = WifiConnectionManager.a;
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(this);
        WifiConnectActivity$b wifiConnectActivity$b = new WifiConnectActivity$b(this, a9);
        wifiConnectionManager.n(this, a9, lifecycleCoroutineScope, wifiConnectActivity$b);
    }

    private final void Z0(String object) {
        TransferClient$a transferClient$a = TransferClient.t;
        String string2 = WifiUtils.a.l();
        k k8 = new k(this);
        Object object2 = transferClient$a;
        TransferClient$a.m(transferClient$a, (String)object, string2, null, k8, 4, null);
        object = b.a;
        object2 = transferClient$a.k();
        ((b)object).n((String)object2);
    }

    private static final Unit a1(WifiConnectActivity wifiConnectActivity) {
        ClientViewModel clientViewModel = wifiConnectActivity.e1();
        n n8 = new n(wifiConnectActivity);
        clientViewModel.k(n8);
        return Unit.a;
    }

    private static final Unit b1(WifiConnectActivity object, boolean bl, String object2) {
        Intrinsics.h(object2, "error");
        object2 = new StringBuilder();
        String string2 = "connectWifi connect res:";
        ((StringBuilder)object2).append(string2);
        ((StringBuilder)object2).append(bl);
        if (!bl) {
            ClientViewModel clientViewModel = ((WifiConnectActivity)object).e1();
            object2 = new e((WifiConnectActivity)object);
            clientViewModel.k((Function2)object2);
        } else {
            object = b.a;
            String string3 = TransferClient.t.k();
            ((b)object).e(string3);
        }
        return Unit.a;
    }

    private static final Unit c1(WifiConnectActivity object, boolean bl, String string2) {
        Intrinsics.h(string2, "autoError");
        Object object2 = new StringBuilder();
        ((StringBuilder)object2).append("connectWifi auto retry connect res:");
        ((StringBuilder)object2).append(bl);
        Object object3 = ", autoError:";
        ((StringBuilder)object2).append((String)object3);
        ((StringBuilder)object2).append(string2);
        if (!bl) {
            b b9 = b.a;
            object2 = TransferClient.t.k();
            b9.d(string2, (String)object2);
            ((WifiConnectActivity)object).Y0();
            WifiConnectionManager.a.s();
            object2 = v.a((u)object);
            object3 = y0.c();
            bl = false;
            b9 = null;
            WifiConnectActivity$doConnect$1$1$1$1 wifiConnectActivity$doConnect$1$1$1$1 = new WifiConnectActivity$doConnect$1$1$1$1((WifiConnectActivity)object, null);
            int n8 = 2;
            kotlinx.coroutines.i.d((n0)object2, (CoroutineContext)object3, null, wifiConnectActivity$doConnect$1$1$1$1, n8, null);
        } else {
            object = b.a;
            String string3 = TransferClient.t.k();
            ((b)object).e(string3);
        }
        return Unit.a;
    }

    private final void d1() {
        Object object = new BarcodeFormat[2];
        Object object2 = BarcodeFormat.QR_CODE;
        object[0] = object2;
        object2 = BarcodeFormat.CODE_39;
        object[1] = object2;
        object = CollectionsKt.o((Object[])object);
        object2 = ((gv.c)this.getMViewBinding()).d;
        xe.k k8 = new xe.k((Collection)object);
        ((DecoratedBarcodeView)object2).setDecoderFactory(k8);
        object = ((gv.c)this.getMViewBinding()).d;
        object2 = this.getIntent();
        ((DecoratedBarcodeView)object).initializeFromIntent((Intent)object2);
        object = ((gv.c)this.getMViewBinding()).d;
        object2 = this.o;
        ((DecoratedBarcodeView)object).decodeContinuous((a)object2);
    }

    private final ClientViewModel e1() {
        return (ClientViewModel)this.i.getValue();
    }

    private static final void g1(WifiConnectActivity wifiConnectActivity, View view) {
        wifiConnectActivity.finish();
    }

    private static final Unit h1(WifiConnectActivity wifiConnectActivity, Boolean object) {
        boolean bl = (Boolean)object;
        if (bl && !(bl = wifiConnectActivity.m)) {
            object = b.a;
            String string2 = TransferClient.t.k();
            ((b)object).e(string2);
            wifiConnectActivity.m = bl = true;
            wifiConnectActivity.r1();
        }
        return Unit.a;
    }

    private static final Unit i1(WifiConnectActivity wifiConnectActivity) {
        boolean bl;
        wifiConnectActivity.k = bl = true;
        String string2 = wifiConnectActivity.j;
        if (string2 != null) {
            wifiConnectActivity.Z0(string2);
        }
        return Unit.a;
    }

    private final void j1(String string2) {
        Object object = com.transsion.transfer.wifi.util.g.a;
        Object object2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((String)object2);
        stringBuilder.append(" --> onScanSuccess() --> scannedText = ");
        stringBuilder.append(string2);
        stringBuilder.append(" --> \u626b\u7801\u6210\u529f \u5f00\u59cb\u89e3\u6790 \u5efa\u7acb\u8fde\u63a5");
        object2 = stringBuilder.toString();
        com.transsion.transfer.wifi.util.g.b((com.transsion.transfer.wifi.util.g)object, (String)object2, false, 2, null);
        object = QrCodeUtil.a;
        object2 = new l(this);
        ((QrCodeUtil)object).e(string2, (Function1)object2);
    }

    private static final Unit k1(WifiConnectActivity callback, lv.a object) {
        Object object2 = null;
        if (object == null) {
            object = uh.b.a;
            Resources resources = ((AppCompatActivity)callback).getResources();
            int n8 = R$string.transfer_wifi_connect_error_tip_no_mb_qr_code;
            String string2 = com.blankj.utilcode.util.c.c();
            int n9 = 1;
            Object[] objectArray = new Object[n9];
            objectArray[0] = string2;
            object2 = resources.getString(n8, objectArray);
            ((b$a)object).e((CharSequence)object2);
            callback = ((gv.c)((BaseCommonActivity)callback).getMViewBinding()).d;
            ((DecoratedBarcodeView)callback).resume();
        } else {
            Object object3 = "5G";
            String string3 = ((lv.a)object).m();
            boolean bl = TextUtils.equals((CharSequence)object3, string3);
            boolean bl2 = false;
            string3 = null;
            int n10 = 2;
            if (bl && !(bl = ((WifiUtils)(object3 = WifiUtils.a)).n())) {
                long l8;
                long l9 = System.currentTimeMillis();
                long l10 = ((WifiConnectActivity)callback).l;
                long l11 = (l9 -= l10) - (l10 = 1000L);
                long l12 = l11 == 0L ? 0 : (l11 < 0L ? -1 : 1);
                if (l12 > 0) {
                    object = uh.b.a;
                    object3 = ((AppCompatActivity)callback).getResources();
                    int n11 = R$string.transfer_wifi_connect_error_tip_no_support;
                    object3 = ((Resources)object3).getString(n11);
                    ((b$a)object).e((CharSequence)object3);
                }
                ((gv.c)((BaseCommonActivity)callback).getMViewBinding()).d.resume();
                object = com.transsion.transfer.wifi.util.g.a;
                object3 = ((BaseCommonActivity)callback).getClassTag();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append((String)object3);
                stringBuilder.append(" --> onScanSuccess() --> \u9884\u671f\u4f7f\u75285G\u901a\u9053\uff0c\u4f46\u662f\u8bbe\u5907\u4e0d\u652f\u6301");
                object3 = stringBuilder.toString();
                com.transsion.transfer.wifi.util.g.d((com.transsion.transfer.wifi.util.g)object, (String)object3, false, n10, null);
                ((WifiConnectActivity)callback).l = l8 = System.currentTimeMillis();
            } else {
                object3 = com.transsion.transfer.wifi.util.g.a;
                String string4 = ((BaseCommonActivity)callback).getClassTag();
                String string5 = ((lv.a)object).m();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append(string4);
                stringBuilder.append(" --> onScanSuccess() --> \u9884\u671f\u4f7f\u7528");
                stringBuilder.append(string5);
                stringBuilder.append("\u901a\u9053\uff0c\u4e14\u8bbe\u5907\u652f\u6301 -- \u5f00\u59cb\u8fde\u63a5....");
                string4 = stringBuilder.toString();
                com.transsion.transfer.wifi.util.g.b((com.transsion.transfer.wifi.util.g)object3, string4, false, n10, null);
                object2 = c.a;
                bl = ((c)object2).c();
                if (bl && (bl = ((c)object2).a())) {
                    object3 = new m((WifiConnectActivity)callback, (lv.a)object);
                    ((c)object2).g((Function0)object3);
                } else {
                    super.X0((lv.a)object);
                }
            }
        }
        return Unit.a;
    }

    private static final Unit l1(WifiConnectActivity wifiConnectActivity, lv.a a9) {
        ConstraintLayout constraintLayout = ((gv.c)wifiConnectActivity.getMViewBinding()).b();
        o o8 = new o(wifiConnectActivity, a9);
        constraintLayout.post(o8);
        return Unit.a;
    }

    private static final void m1(WifiConnectActivity wifiConnectActivity, lv.a a9) {
        wifiConnectActivity.X0(a9);
    }

    private static final void n1(WifiConnectActivity wifiConnectActivity, ActivityResult activityResult) {
        String string2 = "result";
        Intrinsics.h(activityResult, string2);
        int n8 = activityResult.getResultCode();
        int n9 = -1;
        if (n8 != n9) {
            wifiConnectActivity.finish();
        }
    }

    private final void o1(View view, int n8) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        Intrinsics.f(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        layoutParams = (ConstraintLayout$b)layoutParams;
        ((ViewGroup.MarginLayoutParams)layoutParams).topMargin = n8;
        view.setLayoutParams(layoutParams);
    }

    private final void p1(lv.a object) {
        TransferWifiConnectDialog transferWifiConnectDialog = new TransferWifiConnectDialog();
        f f9 = new f();
        transferWifiConnectDialog.p0(f9);
        transferWifiConnectDialog.q0((lv.a)object);
        this.n = transferWifiConnectDialog;
        object = this.getSupportFragmentManager();
        Intrinsics.g(object, "getSupportFragmentManager(...)");
        transferWifiConnectDialog.show((FragmentManager)object, "TransferWifiConnectDialog");
    }

    private static final Unit q1() {
        WifiConnectionManager.a.b(2001);
        return Unit.a;
    }

    private final void r1() {
        this.finish();
        TransferStatusActivity.l.b(this);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void Y0() {
        block5: {
            Throwable throwable2;
            block4: {
                Object object;
                block3: {
                    block2: {
                        try {
                            object = Result.Companion;
                            object = this.n;
                            if (object == null) break block2;
                            ((DialogFragment)object).dismissAllowingStateLoss();
                            object = Unit.a;
                            break block3;
                        }
                        catch (Throwable throwable2) {
                            break block4;
                        }
                    }
                    object = null;
                }
                Result.constructor-impl(object);
                break block5;
            }
            Object object = ResultKt.a(throwable2);
            Result.constructor-impl(object);
        }
        this.n = null;
    }

    public gv.c f1() {
        gv.c c9 = gv.c.c(this.getLayoutInflater());
        Intrinsics.g(c9, "inflate(...)");
        return c9;
    }

    public hj.b getLogViewConfig() {
        return this.q;
    }

    public String i0() {
        return "";
    }

    public void n0() {
        AppCompatImageView appCompatImageView = ((gv.c)this.getMViewBinding()).b;
        d d9 = new d(this);
        appCompatImageView.setOnClickListener(d9);
    }

    public void o0() {
        this.d1();
        LiveData liveData = this.e1().o();
        Object object = new i(this);
        WifiConnectActivity$c wifiConnectActivity$c = new WifiConnectActivity$c((Function1)object);
        liveData.j(this, wifiConnectActivity$c);
        int n8 = ImmersionBar.getStatusBarHeight(this);
        object = ((gv.c)this.getMViewBinding()).b;
        Intrinsics.g(object, "ivClose");
        this.o1((View)object, n8);
    }

    protected void onCreate(Bundle bundle) {
        TransferClient$a transferClient$a = TransferClient.t;
        j j8 = new j(this);
        transferClient$a.e(j8);
        iv.h.s.a();
        super.onCreate(bundle);
        this.getWindow().addFlags(128);
        ImmersionBar.with(this).transparentBar().init();
    }

    protected void onDestroy() {
        super.onDestroy();
    }

    public void onPause() {
        super.onPause();
        ((gv.c)this.getMViewBinding()).d.pause();
    }

    public void onResume() {
        super.onResume();
        ((gv.c)this.getMViewBinding()).d.resume();
    }

    public void p0() {
    }

    public boolean q0() {
        return false;
    }

    public void retryLoadData() {
    }

    public void s0() {
    }

    public boolean setImmersionStatusBar() {
        return false;
    }

    public void t0() {
        super.t0();
        Object object = com.transsion.transfer.wifi.permission.d.a;
        Object object2 = ((com.transsion.transfer.wifi.permission.d)object).c();
        boolean bl = ((com.transsion.transfer.wifi.permission.d)object).g((List)object2);
        if (!bl) {
            object = new Intent(this, PermissionsActivity.class);
            ((Intent)object).setAction("com.transsion.transfer.wifi.util.receive");
            object2 = this.p;
            ((androidx.activity.result.b)object2).a(object);
        }
    }
}

