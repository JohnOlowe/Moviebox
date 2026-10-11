/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.ui;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.appcompat.widget.LinearLayoutCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.c0;
import com.tn.lib.view.SwitchButton;
import com.tn.lib.view.SwitchButton$d;
import com.tn.lib.view.TitleLayout;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.transfer.R$string;
import com.transsion.transfer.impl.TransferStatusActivity;
import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.impl.client.TransferClient$a;
import com.transsion.transfer.impl.k;
import com.transsion.transfer.impl.l;
import com.transsion.transfer.wifi.create.WifiCreateManager;
import com.transsion.transfer.wifi.permission.PermissionsActivity;
import com.transsion.transfer.wifi.permission.d;
import com.transsion.transfer.wifi.ui.ShareMbApkDialog;
import com.transsion.transfer.wifi.ui.WifiCreateActivity$a;
import com.transsion.transfer.wifi.ui.WifiCreateActivity$b;
import com.transsion.transfer.wifi.ui.WifiCreateActivity$createSuccess$1;
import com.transsion.transfer.wifi.ui.WifiCreateActivity$special$$inlined$viewModels$default$1;
import com.transsion.transfer.wifi.ui.WifiCreateActivity$special$$inlined$viewModels$default$2;
import com.transsion.transfer.wifi.ui.WifiCreateActivity$special$$inlined$viewModels$default$3;
import com.transsion.transfer.wifi.ui.p;
import com.transsion.transfer.wifi.ui.q;
import com.transsion.transfer.wifi.ui.r;
import com.transsion.transfer.wifi.ui.s;
import com.transsion.transfer.wifi.ui.t;
import com.transsion.transfer.wifi.ui.u;
import com.transsion.transfer.wifi.ui.v;
import com.transsion.transfer.wifi.ui.w;
import com.transsion.transfer.wifi.ui.x;
import com.transsion.transfer.wifi.util.WifiUtils;
import com.transsion.transfer.wifi.util.g;
import f.j;
import iv.h;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.i;
import kv.b;
import kv.c;
import lv.a;
import lv.a$a;

public final class WifiCreateActivity
extends BaseNewActivity {
    private a i;
    private final Lazy j;
    private boolean k;
    private androidx.activity.result.b l;
    private boolean m;
    private final nv.c n;
    private boolean o;
    private final hj.b p;

    public WifiCreateActivity() {
        Object object = new WifiCreateActivity$special$$inlined$viewModels$default$1(this);
        KClass kClass = Reflection.b(k.class);
        WifiCreateActivity$special$$inlined$viewModels$default$2 wifiCreateActivity$special$$inlined$viewModels$default$2 = new WifiCreateActivity$special$$inlined$viewModels$default$2(this);
        WifiCreateActivity$special$$inlined$viewModels$default$3 wifiCreateActivity$special$$inlined$viewModels$default$3 = new WifiCreateActivity$special$$inlined$viewModels$default$3(null, this);
        Object object2 = new ViewModelLazy(kClass, wifiCreateActivity$special$$inlined$viewModels$default$2, (Function0)object, wifiCreateActivity$special$$inlined$viewModels$default$3);
        this.j = object2;
        object = new j();
        object2 = new w(this);
        this.l = object = this.registerForActivityResult((f.a)object, (androidx.activity.result.a)object2);
        this.m = true;
        this.n = object = new nv.c();
        this.p = object = new hj.b("wifi_create_page", false, 2, null);
    }

    public static /* synthetic */ void F0(WifiCreateActivity wifiCreateActivity, View view) {
        WifiCreateActivity.Y0(wifiCreateActivity, view);
    }

    public static /* synthetic */ void G0(WifiCreateActivity wifiCreateActivity) {
        WifiCreateActivity.b1(wifiCreateActivity);
    }

    public static /* synthetic */ Unit H0() {
        return WifiCreateActivity.c1();
    }

    public static /* synthetic */ void I0(WifiCreateActivity wifiCreateActivity, View view) {
        WifiCreateActivity.X0(wifiCreateActivity, view);
    }

    public static /* synthetic */ void J0(WifiCreateActivity wifiCreateActivity, View view) {
        WifiCreateActivity.W0(wifiCreateActivity, view);
    }

    public static /* synthetic */ Unit K0(WifiCreateActivity wifiCreateActivity, Pair pair) {
        return WifiCreateActivity.d1(wifiCreateActivity, pair);
    }

    public static /* synthetic */ void L0(WifiCreateActivity wifiCreateActivity, SwitchButton switchButton, boolean bl) {
        WifiCreateActivity.Z0(wifiCreateActivity, switchButton, bl);
    }

    public static /* synthetic */ Unit M0(WifiCreateActivity wifiCreateActivity) {
        return WifiCreateActivity.a1(wifiCreateActivity);
    }

    public static /* synthetic */ void N0(WifiCreateActivity wifiCreateActivity, ActivityResult activityResult) {
        WifiCreateActivity.e1(wifiCreateActivity, activityResult);
    }

    public static final /* synthetic */ void O0(WifiCreateActivity wifiCreateActivity, int n8, long l8) {
        wifiCreateActivity.R0(n8, l8);
    }

    public static final /* synthetic */ void P0(WifiCreateActivity wifiCreateActivity, a a9, long l8) {
        wifiCreateActivity.S0(a9, l8);
    }

    public static final /* synthetic */ void Q0(WifiCreateActivity wifiCreateActivity, boolean bl) {
        wifiCreateActivity.m = bl;
    }

    private final void R0(int n8, long l8) {
        Object object = g.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> createWifi() --> \u70ed\u70b9\u521b\u5efa \u5931\u8d25 --> code = ");
        stringBuilder.append(n8);
        string2 = stringBuilder.toString();
        g.h((g)object, string2, false, 2, null);
        object = ((gv.d)this.getMViewBinding()).h;
        int n9 = 8;
        ((View)object).setVisibility(n9);
        ((gv.d)this.getMViewBinding()).c.setVisibility(n9);
        ((gv.d)this.getMViewBinding()).b.setVisibility(0);
        this.m = false;
        c.a.i(n8);
    }

    private final void S0(a a9, long l8) {
        Object object = g.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> createWifi() --> successFun() --> Wi-Fi\u521b\u5efa\u6210\u529f -- \u5237\u65b0UI --> \u5c55\u793a\u4e8c\u7ef4\u7801\u7b49\u4fe1\u606f");
        string2 = stringBuilder.toString();
        stringBuilder = null;
        int n8 = 2;
        String string3 = null;
        g.b((g)object, string2, false, n8, null);
        this.i = a9;
        this.U0().A();
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        object = new WifiCreateActivity$createSuccess$1(a9, this, l8, null);
        int n9 = 3;
        kotlinx.coroutines.i.d(lifecycleCoroutineScope, null, null, (Function2)object, n9, null);
        AppCompatTextView appCompatTextView = ((gv.d)this.getMViewBinding()).q;
        if (a9 != null) {
            string3 = a9.p();
        }
        appCompatTextView.setText(string3);
    }

    private final void T0() {
        Object object = com.transsion.transfer.impl.l.a;
        boolean bl = this.o;
        Object object2 = bl ? "5g" : "2.4g";
        ((l)object).b((String)object2);
        object = WifiCreateManager.a;
        object2 = a.r;
        boolean bl2 = this.o;
        object2 = ((a$a)object2).c(bl2);
        LifecycleCoroutineScope lifecycleCoroutineScope = androidx.lifecycle.v.a(this);
        WifiCreateActivity$a wifiCreateActivity$a = new WifiCreateActivity$a(this);
        ((WifiCreateManager)object).g((a)object2, lifecycleCoroutineScope, wifiCreateActivity$a);
    }

    private final k U0() {
        return (k)this.j.getValue();
    }

    private static final void W0(WifiCreateActivity object, View object2) {
        object2 = new ShareMbApkDialog();
        a a9 = ((WifiCreateActivity)object).i;
        ((ShareMbApkDialog)object2).r0(a9);
        object = ((FragmentActivity)object).getSupportFragmentManager();
        Intrinsics.g(object, "getSupportFragmentManager(...)");
        ((BaseDialog)object2).show((FragmentManager)object, "ShareMbApkDialog");
    }

    private static final void X0(WifiCreateActivity wifiCreateActivity, View view) {
        wifiCreateActivity.n.i(wifiCreateActivity);
    }

    private static final void Y0(WifiCreateActivity wifiCreateActivity, View object) {
        object = ((Context)wifiCreateActivity).getSystemService("location");
        Intrinsics.f(object, "null cannot be cast to non-null type android.location.LocationManager");
        object = (LocationManager)object;
        String string2 = "gps";
        boolean bl = ((LocationManager)object).isProviderEnabled(string2);
        if (!bl) {
            object = wifiCreateActivity.getResources();
            int n8 = R$string.transfer_wifi_positioning_tip;
            object = ((Resources)object).getString(n8);
            Toast.makeText((Context)wifiCreateActivity, (CharSequence)object, 0).show();
            return;
        }
        wifiCreateActivity.t0();
    }

    private static final void Z0(WifiCreateActivity wifiCreateActivity, SwitchButton switchButton, boolean bl) {
        wifiCreateActivity.o = bl;
        wifiCreateActivity.t0();
    }

    private static final Unit a1(WifiCreateActivity wifiCreateActivity) {
        LinearLayoutCompat linearLayoutCompat = ((gv.d)wifiCreateActivity.getMViewBinding()).b();
        x x8 = new x(wifiCreateActivity);
        linearLayoutCompat.post(x8);
        return Unit.a;
    }

    private static final void b1(WifiCreateActivity wifiCreateActivity) {
        wifiCreateActivity.T0();
    }

    private static final Unit c1() {
        return Unit.a;
    }

    private static final Unit d1(WifiCreateActivity wifiCreateActivity, Pair object) {
        boolean bl = (Boolean)(object = (Boolean)((Pair)object).getSecond());
        if (bl) {
            object = b.a;
            String string2 = wifiCreateActivity.U0().t();
            ((b)object).o(string2);
            wifiCreateActivity.f1();
        }
        return Unit.a;
    }

    private static final void e1(WifiCreateActivity wifiCreateActivity, ActivityResult activityResult) {
        String string2 = "result";
        Intrinsics.h(activityResult, string2);
        int n8 = activityResult.getResultCode();
        int n9 = -1;
        if (n8 == n9) {
            wifiCreateActivity.t0();
        } else {
            wifiCreateActivity.finish();
        }
    }

    private final void f1() {
        Object object = mv.b.a;
        boolean bl = ((mv.b)object).i();
        int n8 = 2;
        if (bl) {
            object = g.a;
            String string2 = this.getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string2);
            stringBuilder.append(" -->startServerSendData  \u6ca1\u6709\u6570\u636e\uff0c\u8fde\u63a5\u6210\u529f\u5173\u95ed\u9875\u9762");
            string2 = stringBuilder.toString();
            g.h((g)object, string2, false, n8, null);
        } else {
            object = g.a;
            String string3 = this.getClassTag();
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append(string3);
            stringBuilder.append(" -->startServerSendData  \u6709\u6570\u636e\uff0c\u53d1\u9001\u6570\u636e");
            string3 = stringBuilder.toString();
            g.h((g)object, string3, false, n8, null);
        }
        this.k = true;
        TransferStatusActivity.l.c(this);
        this.finish();
    }

    public gv.d V0() {
        gv.d d9 = gv.d.c(this.getLayoutInflater());
        Intrinsics.g(d9, "inflate(...)");
        return d9;
    }

    public void finish() {
        super.finish();
        boolean bl = this.k;
        if (!bl) {
            WifiCreateManager wifiCreateManager = WifiCreateManager.a;
            wifiCreateManager.j();
        }
    }

    public hj.b getLogViewConfig() {
        return this.p;
    }

    public String i0() {
        return "";
    }

    public boolean isStatusDark() {
        return ak.x.a.a() ^ true;
    }

    public boolean isTranslucent() {
        return true;
    }

    public void n0() {
        Object object = ((gv.d)this.getMViewBinding()).o;
        Object object2 = new q(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = ((gv.d)this.getMViewBinding()).n;
        object2 = new r(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = ((gv.d)this.getMViewBinding()).l;
        object2 = new s(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
        object = ((gv.d)this.getMViewBinding()).i;
        int n8 = this.o;
        ((SwitchButton)object).setChecked(n8 != 0);
        object = ((gv.d)this.getMViewBinding()).i;
        object2 = new t(this);
        ((SwitchButton)object).setOnCheckedChangeListener((SwitchButton$d)object2);
        object = WifiUtils.a;
        boolean bl = ((WifiUtils)object).n();
        if (!bl) {
            object = ((gv.d)this.getMViewBinding()).i;
            n8 = 8;
            ((View)object).setVisibility(n8);
        }
    }

    public void o0() {
        TitleLayout titleLayout = ((gv.d)this.getMViewBinding()).j;
        Object object = this.getResources();
        int n8 = R$string.transfer_wifi_create_connect_device;
        object = ((Resources)object).getString(n8);
        Intrinsics.g(object, "getString(...)");
        titleLayout.setTitleText((String)object);
        this.n.g(this);
    }

    protected void onCreate(Bundle object) {
        Object object2 = TransferClient.t;
        Object object3 = new u();
        ((TransferClient$a)object2).e((Function0)object3);
        iv.h.s.a();
        super.onCreate((Bundle)object);
        this.getWindow().addFlags(128);
        object = this.U0();
        object2 = this.U0().r();
        object3 = new StringBuilder();
        ((StringBuilder)object3).append("loadDefaultData: serverViewModel.getConnectEventSource().observe:");
        ((StringBuilder)object3).append(object);
        ((StringBuilder)object3).append(",");
        ((StringBuilder)object3).append(object2);
        this.U0().x();
        object = this.U0().o();
        object2 = new v(this);
        object3 = new WifiCreateActivity$b((Function1)object2);
        ((LiveData)object).j(this, (c0)object3);
    }

    protected void onDestroy() {
        List list2;
        Object object;
        super.onDestroy();
        boolean bl = this.m;
        if (bl && (bl = ((d)(object = d.a)).g(list2 = ((d)object).e()))) {
            object = c.a;
            ((c)object).h();
        }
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

    public void t0() {
        super.t0();
        Object object = d.a;
        Object object2 = ((d)object).e();
        boolean bl = ((d)object).g((List)object2);
        if (bl) {
            object = this.U0();
            bl = ((k)object).y();
            if (bl && (bl = ((k)(object = this.U0())).j())) {
                this.f1();
            } else {
                object = av.c.a;
                boolean bl2 = ((av.c)object).d();
                if (bl2 && (bl2 = ((av.c)object).b())) {
                    object2 = new p(this);
                    ((av.c)object).h((Function0)object2);
                } else {
                    this.T0();
                }
            }
        } else {
            object = new Intent(this, PermissionsActivity.class);
            ((Intent)object).setAction("com.transsion.transfer.wifi.util.send");
            object2 = this.l;
            ((androidx.activity.result.b)object2).a(object);
        }
    }
}

