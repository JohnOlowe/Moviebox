package com.transsion.transfer.wifi.ui;

import ak.x;
import android.content.Intent;
import android.graphics.Bitmap;
import android.location.LocationManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;
import androidx.activity.result.ActivityResult;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.c0;
import androidx.lifecycle.v;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.tn.lib.view.SwitchButton;
import com.tn.lib.view.TitleLayout;
import com.transsion.baseui.activity.BaseNewActivity;
import com.transsion.transfer.R$string;
import com.transsion.transfer.impl.TransferStatusActivity;
import com.transsion.transfer.impl.client.TransferClient;
import com.transsion.transfer.impl.k;
import com.transsion.transfer.impl.l;
import com.transsion.transfer.wifi.create.WifiCreateManager;
import com.transsion.transfer.wifi.permission.PermissionsActivity;
import com.transsion.transfer.wifi.util.WifiUtils;
import com.transsion.transfer.wifi.util.g;
import f.j;
import gv.d;
import iv.h;
import kotlin.Function;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.FunctionAdapter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import nv.c;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J!\u0010\u000b\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004J\u0019\u0010\u0014\u001a\u00020\u00052\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001e\u0010\u001dJ\u000f\u0010\u001f\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001f\u0010\u001dJ\u000f\u0010 \u001a\u00020\u0005H\u0016¢\u0006\u0004\b \u0010\u0004J\u000f\u0010!\u001a\u00020\u0005H\u0016¢\u0006\u0004\b!\u0010\u0004J\u000f\u0010\"\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\"\u0010\u0004J\u000f\u0010#\u001a\u00020\u0005H\u0016¢\u0006\u0004\b#\u0010\u0004J\u000f\u0010$\u001a\u00020\u0005H\u0016¢\u0006\u0004\b$\u0010\u0004J\u000f\u0010%\u001a\u00020\u0005H\u0016¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\u0005H\u0014¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\u0005H\u0016¢\u0006\u0004\b'\u0010\u0004R\u0018\u0010*\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u001b\u00100\u001a\u00020+8BX\u0002¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0016\u00103\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u001c\u00108\u001a\b\u0012\u0004\u0012\u000205048\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0016\u0010:\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b9\u00102R\u0014\u0010>\u001a\u00020;8\u0002X\u0004¢\u0006\u0006\n\u0004\b<\u0010=R\u0016\u0010@\u001a\u00020\u001b8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b?\u00102R\u001a\u0010F\u001a\u00020A8\u0016X\u0004¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\bD\u0010E¨\u0006G"}, d2 = {"Lcom/transsion/transfer/wifi/ui/WifiCreateActivity;", "Lcom/transsion/baseui/activity/BaseNewActivity;", "Lgv/d;", "<init>", "()V", "", "T0", "Llv/a;", "wifiInfoModel", "", "duration", "S0", "(Llv/a;J)V", "", "code", "R0", "(IJ)V", "f1", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "V0", "()Lgv/d;", "", "i0", "()Ljava/lang/String;", "", "q0", "()Z", "isTranslucent", "isStatusDark", "o0", "p0", "n0", "s0", "t0", "retryLoadData", "onDestroy", "finish", "i", "Llv/a;", "mWifiInfoModel", "Lcom/transsion/transfer/impl/k;", "j", "Lkotlin/Lazy;", "U0", "()Lcom/transsion/transfer/impl/k;", "serverViewModel", "k", "Z", "p2pInUseTag", "Landroidx/activity/result/b;", "Landroid/content/Intent;", "l", "Landroidx/activity/result/b;", "permissionResult", "m", "isCanceled", "Lnv/c;", "n", "Lnv/c;", "shareManager", "o", "is5GChannel", "Lhj/b;", "p", "Lhj/b;", "getLogViewConfig", "()Lhj/b;", "logViewConfig", "Transfer_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class WifiCreateActivity extends BaseNewActivity<d> {

    /* renamed from: i  reason: collision with root package name */
    private lv.a f68059i;

    /* renamed from: j  reason: collision with root package name */
    private final Lazy f68060j = new ViewModelLazy(Reflection.b(k.class), new WifiCreateActivity$special$$inlined$viewModels$default$2(this), new WifiCreateActivity$special$$inlined$viewModels$default$1(this), new WifiCreateActivity$special$$inlined$viewModels$default$3((Function0) null, this));

    /* renamed from: k  reason: collision with root package name */
    private boolean f68061k;

    /* renamed from: l  reason: collision with root package name */
    private androidx.activity.result.b f68062l = registerForActivityResult(new j(), new w(this));
    /* access modifiers changed from: private */

    /* renamed from: m  reason: collision with root package name */
    public boolean f68063m = true;

    /* renamed from: n  reason: collision with root package name */
    private final c f68064n = new c();

    /* renamed from: o  reason: collision with root package name */
    private boolean f68065o;

    /* renamed from: p  reason: collision with root package name */
    private final hj.b f68066p = new hj.b("wifi_create_page", false, 2, (DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a implements com.transsion.transfer.wifi.create.a {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ WifiCreateActivity f68067a;

        a(WifiCreateActivity wifiCreateActivity) {
            this.f68067a = wifiCreateActivity;
        }

        public void a(lv.a aVar, long j11) {
            this.f68067a.S0(aVar, j11);
        }

        public void b(int i11, long j11) {
            this.f68067a.R0(i11, j11);
        }

        public void onStart() {
            g gVar = g.f68105a;
            String classTag = this.f68067a.getClassTag();
            int hashCode = this.f68067a.hashCode();
            g.b(gVar, classTag + " --> createWifi() --> start .... --> WifiCreateActivity.hashCode() = " + hashCode, false, 2, (Object) null);
            ((d) this.f68067a.getMViewBinding()).f73715h.setVisibility(0);
            ((d) this.f68067a.getMViewBinding()).f73712e.setImageBitmap((Bitmap) null);
            ((d) this.f68067a.getMViewBinding()).f73709b.setVisibility(8);
            ((d) this.f68067a.getMViewBinding()).f73710c.setVisibility(0);
        }
    }

    /* compiled from: source */
    static final class b implements c0, FunctionAdapter {

        /* renamed from: a  reason: collision with root package name */
        private final /* synthetic */ Function1 f68068a;

        b(Function1 function1) {
            Intrinsics.h(function1, "function");
            this.f68068a = function1;
        }

        public final Function a() {
            return this.f68068a;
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
            this.f68068a.invoke(obj);
        }
    }

    /* access modifiers changed from: private */
    public final void R0(int i11, long j11) {
        g gVar = g.f68105a;
        String classTag = getClassTag();
        g.h(gVar, classTag + " --> createWifi() --> 热点创建 失败 --> code = " + i11, false, 2, (Object) null);
        ((d) getMViewBinding()).f73715h.setVisibility(8);
        ((d) getMViewBinding()).f73710c.setVisibility(8);
        ((d) getMViewBinding()).f73709b.setVisibility(0);
        this.f68063m = false;
        kv.c.f75614a.i(i11);
    }

    /* access modifiers changed from: private */
    public final void S0(lv.a aVar, long j11) {
        g gVar = g.f68105a;
        String classTag = getClassTag();
        String str = null;
        g.b(gVar, classTag + " --> createWifi() --> successFun() --> Wi-Fi创建成功 -- 刷新UI --> 展示二维码等信息", false, 2, (Object) null);
        this.f68059i = aVar;
        U0().A();
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new WifiCreateActivity$createSuccess$1(aVar, this, j11, (Continuation<? super WifiCreateActivity$createSuccess$1>) null), 3, (Object) null);
        AppCompatTextView appCompatTextView = ((d) getMViewBinding()).f73724q;
        if (aVar != null) {
            str = aVar.p();
        }
        appCompatTextView.setText(str);
    }

    private final void T0() {
        String str;
        l lVar = l.f67904a;
        if (this.f68065o) {
            str = "5g";
        } else {
            str = "2.4g";
        }
        lVar.b(str);
        WifiCreateManager.f68017a.g(lv.a.f75645r.c(this.f68065o), v.a(this), new a(this));
    }

    private final k U0() {
        return (k) this.f68060j.getValue();
    }

    /* access modifiers changed from: private */
    public static final void W0(WifiCreateActivity wifiCreateActivity, View view) {
        ShareMbApkDialog shareMbApkDialog = new ShareMbApkDialog();
        shareMbApkDialog.r0(wifiCreateActivity.f68059i);
        FragmentManager supportFragmentManager = wifiCreateActivity.getSupportFragmentManager();
        Intrinsics.g(supportFragmentManager, "getSupportFragmentManager(...)");
        shareMbApkDialog.show(supportFragmentManager, "ShareMbApkDialog");
    }

    /* access modifiers changed from: private */
    public static final void X0(WifiCreateActivity wifiCreateActivity, View view) {
        wifiCreateActivity.f68064n.i(wifiCreateActivity);
    }

    /* access modifiers changed from: private */
    public static final void Y0(WifiCreateActivity wifiCreateActivity, View view) {
        Object systemService = wifiCreateActivity.getSystemService(RequestParameters.SUBRESOURCE_LOCATION);
        Intrinsics.f(systemService, "null cannot be cast to non-null type android.location.LocationManager");
        if (!((LocationManager) systemService).isProviderEnabled("gps")) {
            Toast.makeText(wifiCreateActivity, wifiCreateActivity.getResources().getString(R$string.transfer_wifi_positioning_tip), 0).show();
        } else {
            wifiCreateActivity.t0();
        }
    }

    /* access modifiers changed from: private */
    public static final void Z0(WifiCreateActivity wifiCreateActivity, SwitchButton switchButton, boolean z10) {
        wifiCreateActivity.f68065o = z10;
        wifiCreateActivity.t0();
    }

    /* access modifiers changed from: private */
    public static final Unit a1(WifiCreateActivity wifiCreateActivity) {
        ((d) wifiCreateActivity.getMViewBinding()).getRoot().post(new x(wifiCreateActivity));
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void b1(WifiCreateActivity wifiCreateActivity) {
        wifiCreateActivity.T0();
    }

    /* access modifiers changed from: private */
    public static final Unit c1() {
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final Unit d1(WifiCreateActivity wifiCreateActivity, Pair pair) {
        if (((Boolean) pair.getSecond()).booleanValue()) {
            kv.b.f75613a.o(wifiCreateActivity.U0().t());
            wifiCreateActivity.f1();
        }
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void e1(WifiCreateActivity wifiCreateActivity, ActivityResult activityResult) {
        Intrinsics.h(activityResult, "result");
        if (activityResult.getResultCode() == -1) {
            wifiCreateActivity.t0();
        } else {
            wifiCreateActivity.finish();
        }
    }

    private final void f1() {
        if (mv.b.f76017a.i()) {
            g gVar = g.f68105a;
            String classTag = getClassTag();
            g.h(gVar, classTag + " -->startServerSendData  没有数据，连接成功关闭页面", false, 2, (Object) null);
        } else {
            g gVar2 = g.f68105a;
            String classTag2 = getClassTag();
            g.h(gVar2, classTag2 + " -->startServerSendData  有数据，发送数据", false, 2, (Object) null);
        }
        this.f68061k = true;
        TransferStatusActivity.f67769l.c(this);
        finish();
    }

    /* renamed from: V0 */
    public d getViewBinding() {
        d c11 = d.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }

    public void finish() {
        super.finish();
        if (!this.f68061k) {
            WifiCreateManager.f68017a.j();
        }
    }

    public hj.b getLogViewConfig() {
        return this.f68066p;
    }

    public String i0() {
        return "";
    }

    public boolean isStatusDark() {
        return !x.f50116a.a();
    }

    public boolean isTranslucent() {
        return true;
    }

    public void n0() {
        ((d) getMViewBinding()).f73722o.setOnClickListener(new q(this));
        ((d) getMViewBinding()).f73721n.setOnClickListener(new r(this));
        ((d) getMViewBinding()).f73719l.setOnClickListener(new s(this));
        ((d) getMViewBinding()).f73716i.setChecked(this.f68065o);
        ((d) getMViewBinding()).f73716i.setOnCheckedChangeListener(new t(this));
        if (!WifiUtils.f68095a.n()) {
            ((d) getMViewBinding()).f73716i.setVisibility(8);
        }
    }

    public void o0() {
        TitleLayout titleLayout = ((d) getMViewBinding()).f73717j;
        String string = getResources().getString(R$string.transfer_wifi_create_connect_device);
        Intrinsics.g(string, "getString(...)");
        titleLayout.setTitleText(string);
        this.f68064n.g(this);
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        TransferClient.f67800t.e(new u());
        h.f74115s.a();
        super.onCreate(bundle);
        getWindow().addFlags(128);
        k U0 = U0();
        Function4 r11 = U0().r();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("loadDefaultData: serverViewModel.getConnectEventSource().observe:");
        sb2.append(U0);
        sb2.append(",");
        sb2.append(r11);
        U0().x();
        U0().o().j(this, new b(new v(this)));
    }

    /* access modifiers changed from: protected */
    public void onDestroy() {
        super.onDestroy();
        if (this.f68063m) {
            com.transsion.transfer.wifi.permission.d dVar = com.transsion.transfer.wifi.permission.d.f68041a;
            if (dVar.g(dVar.e())) {
                kv.c.f75614a.h();
            }
        }
    }

    public boolean q0() {
        return false;
    }

    public void t0() {
        super.t0();
        com.transsion.transfer.wifi.permission.d dVar = com.transsion.transfer.wifi.permission.d.f68041a;
        if (!dVar.g(dVar.e())) {
            Intent intent = new Intent(this, PermissionsActivity.class);
            intent.setAction("com.transsion.transfer.wifi.util.send");
            this.f68062l.a(intent);
        } else if (!U0().y() || !U0().j()) {
            av.c cVar = av.c.f64458a;
            if (!cVar.d() || !cVar.b()) {
                T0();
            } else {
                cVar.h(new p(this));
            }
        } else {
            f1();
        }
    }

    public void p0() {
    }

    public void retryLoadData() {
    }

    public void s0() {
    }
}
