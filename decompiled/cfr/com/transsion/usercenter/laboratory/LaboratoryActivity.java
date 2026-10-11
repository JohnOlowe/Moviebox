/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Process;
import android.view.View;
import android.webkit.WebView;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.v;
import com.tn.lib.widget.toast.core.h;
import com.transsion.ad.test.TestAdActivity;
import com.transsion.baselib.report.l;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.mbwidget.data.SportWidgetDataManager;
import com.transsion.mbwidget.data.WidgetRefreshWorker;
import com.transsion.push.PushTestActivity;
import com.transsion.usercenter.laboratory.LabChannelDialog;
import com.transsion.usercenter.laboratory.LabContentModeDialog;
import com.transsion.usercenter.laboratory.LabFpsDialog;
import com.transsion.usercenter.laboratory.LabHttpHostDialog;
import com.transsion.usercenter.laboratory.LabInfoDialog;
import com.transsion.usercenter.laboratory.LabLaneDialog;
import com.transsion.usercenter.laboratory.LabLocationDialog;
import com.transsion.usercenter.laboratory.LabMiniAppSDKTestActivity;
import com.transsion.usercenter.laboratory.LabPhoneBrandDialog;
import com.transsion.usercenter.laboratory.LabStreamingDialog;
import com.transsion.usercenter.laboratory.LabWebTestDialog;
import com.transsion.usercenter.laboratory.LaboratoryActivity$a;
import com.transsion.usercenter.laboratory.LaboratoryActivity$onCreate$9$1;
import com.transsion.usercenter.laboratory.LaboratoryActivity$restartApp$1;
import com.transsion.usercenter.laboratory.MccActivity;
import com.transsion.usercenter.laboratory.a1;
import com.transsion.usercenter.laboratory.b1;
import com.transsion.usercenter.laboratory.k0;
import com.transsion.usercenter.laboratory.l0;
import com.transsion.usercenter.laboratory.m0;
import com.transsion.usercenter.laboratory.n0;
import com.transsion.usercenter.laboratory.o0;
import com.transsion.usercenter.laboratory.p0;
import com.transsion.usercenter.laboratory.q0;
import com.transsion.usercenter.laboratory.r0;
import com.transsion.usercenter.laboratory.s0;
import com.transsion.usercenter.laboratory.t0;
import com.transsion.usercenter.laboratory.u0;
import com.transsion.usercenter.laboratory.v0;
import com.transsion.usercenter.laboratory.w0;
import com.transsion.usercenter.laboratory.x0;
import com.transsion.usercenter.laboratory.y0;
import com.transsion.usercenter.laboratory.z0;
import fw.f;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;

public final class LaboratoryActivity
extends BaseActivity {
    public static final LaboratoryActivity$a a;

    static {
        LaboratoryActivity$a laboratoryActivity$a;
        a = laboratoryActivity$a = new LaboratoryActivity$a(null);
    }

    private static final void A0(LaboratoryActivity laboratoryActivity, View object) {
        object = new Intent(laboratoryActivity, PushTestActivity.class);
        ((Context)laboratoryActivity).startActivity((Intent)object);
    }

    private static final void B0(View view) {
        h.a.l("Refresh Widget + \u4f53\u80b2Widget\u5f3a\u5236\u5237\u65b0");
        WidgetRefreshWorker.g.a();
        SportWidgetDataManager.a.h();
    }

    private static final void C0(LaboratoryActivity laboratoryActivity, View object) {
        object = new LabLocationDialog();
        ((BaseDialog)object).k0(laboratoryActivity, "location");
    }

    private static final void D0(LaboratoryActivity laboratoryActivity, View object) {
        object = new Intent(laboratoryActivity, LabMiniAppSDKTestActivity.class);
        ((Context)laboratoryActivity).startActivity((Intent)object);
    }

    private static final void E0(LaboratoryActivity laboratoryActivity, View object) {
        object = new LabFpsDialog();
        ((BaseDialog)object).k0(laboratoryActivity, "fps");
    }

    private static final void F0(LaboratoryActivity laboratoryActivity, View view) {
        TestAdActivity.b.a(laboratoryActivity);
    }

    private static final void G0(LaboratoryActivity laboratoryActivity, View object) {
        object = new LabContentModeDialog();
        ((BaseDialog)object).k0(laboratoryActivity, "LabContentModeDialog");
    }

    private static final void H0(LaboratoryActivity laboratoryActivity, View object) {
        object = new LabPhoneBrandDialog();
        ((BaseDialog)object).k0(laboratoryActivity, "brand");
    }

    private static final void I0(LaboratoryActivity laboratoryActivity, View object) {
        object = new LabInfoDialog();
        ((BaseDialog)object).k0(laboratoryActivity, "info");
    }

    private static final void J0(LaboratoryActivity laboratoryActivity, View object) {
        object = new Intent(laboratoryActivity, MccActivity.class);
        ((Context)laboratoryActivity).startActivity((Intent)object);
    }

    private static final void K0(LaboratoryActivity laboratoryActivity, View object) {
        object = new LabChannelDialog();
        ((BaseDialog)object).k0(laboratoryActivity, "channel");
    }

    private static final void L0(LaboratoryActivity laboratoryActivity, View object) {
        object = new LabStreamingDialog();
        ((BaseDialog)object).k0(laboratoryActivity, "stream");
    }

    private static final void M0(LaboratoryActivity laboratoryActivity, View object) {
        object = new LabHttpHostDialog();
        ((BaseDialog)object).k0(laboratoryActivity, "host");
    }

    private static final void N0(LaboratoryActivity laboratoryActivity, View view) {
        h.a.l("Cold start coming");
        LifecycleCoroutineScope lifecycleCoroutineScope = v.a(laboratoryActivity);
        LaboratoryActivity$onCreate$9$1 laboratoryActivity$onCreate$9$1 = new LaboratoryActivity$onCreate$9$1(laboratoryActivity, null);
        i.d(lifecycleCoroutineScope, null, null, laboratoryActivity$onCreate$9$1, 3, null);
    }

    private static final void O0(View view) {
        h.a.l("js\u8c03\u8bd5ON \u5f53\u6b21\u8fdb\u7a0b\u6709\u6548");
        WebView.setWebContentsDebuggingEnabled(true);
    }

    public static /* synthetic */ void e0(LaboratoryActivity laboratoryActivity, View view) {
        LaboratoryActivity.x0(laboratoryActivity, view);
    }

    public static /* synthetic */ void f0(LaboratoryActivity laboratoryActivity, View view) {
        LaboratoryActivity.E0(laboratoryActivity, view);
    }

    public static /* synthetic */ void g0(LaboratoryActivity laboratoryActivity, View view) {
        LaboratoryActivity.H0(laboratoryActivity, view);
    }

    public static /* synthetic */ void h0(View view) {
        LaboratoryActivity.B0(view);
    }

    public static /* synthetic */ void i0(LaboratoryActivity laboratoryActivity, View view) {
        LaboratoryActivity.y0(laboratoryActivity, view);
    }

    public static /* synthetic */ void j0(View view) {
        LaboratoryActivity.O0(view);
    }

    public static /* synthetic */ void k0(LaboratoryActivity laboratoryActivity, View view) {
        LaboratoryActivity.M0(laboratoryActivity, view);
    }

    public static /* synthetic */ void l0(LaboratoryActivity laboratoryActivity, View view) {
        LaboratoryActivity.F0(laboratoryActivity, view);
    }

    public static /* synthetic */ void m0(LaboratoryActivity laboratoryActivity, View view) {
        LaboratoryActivity.C0(laboratoryActivity, view);
    }

    public static /* synthetic */ void n0(LaboratoryActivity laboratoryActivity, View view) {
        LaboratoryActivity.D0(laboratoryActivity, view);
    }

    public static /* synthetic */ void o0(LaboratoryActivity laboratoryActivity, View view) {
        LaboratoryActivity.z0(laboratoryActivity, view);
    }

    public static /* synthetic */ void p0(LaboratoryActivity laboratoryActivity, View view) {
        LaboratoryActivity.I0(laboratoryActivity, view);
    }

    public static /* synthetic */ void q0(LaboratoryActivity laboratoryActivity, View view) {
        LaboratoryActivity.J0(laboratoryActivity, view);
    }

    public static /* synthetic */ void r0(LaboratoryActivity laboratoryActivity, View view) {
        LaboratoryActivity.K0(laboratoryActivity, view);
    }

    public static /* synthetic */ void s0(LaboratoryActivity laboratoryActivity, View view) {
        LaboratoryActivity.G0(laboratoryActivity, view);
    }

    public static /* synthetic */ void t0(LaboratoryActivity laboratoryActivity, View view) {
        LaboratoryActivity.A0(laboratoryActivity, view);
    }

    public static /* synthetic */ void u0(LaboratoryActivity laboratoryActivity, View view) {
        LaboratoryActivity.N0(laboratoryActivity, view);
    }

    public static /* synthetic */ void v0(LaboratoryActivity laboratoryActivity, View view) {
        LaboratoryActivity.L0(laboratoryActivity, view);
    }

    private static final void x0(LaboratoryActivity laboratoryActivity, View view) {
        laboratoryActivity.finish();
    }

    private static final void y0(LaboratoryActivity laboratoryActivity, View object) {
        object = new LabLaneDialog();
        ((BaseDialog)object).k0(laboratoryActivity, "lane");
    }

    private static final void z0(LaboratoryActivity laboratoryActivity, View object) {
        object = new LabWebTestDialog();
        ((BaseDialog)object).k0(laboratoryActivity, "webTest");
    }

    /*
     * Unable to fully structure code
     */
    public final Object P0(Context var1_1, Continuation var2_2) {
        var3_3 = var2_2 instanceof LaboratoryActivity$restartApp$1;
        if (!var3_3) ** GOTO lbl-1000
        var4_4 = var2_2;
        var4_4 = (LaboratoryActivity$restartApp$1)var2_2;
        var5_5 = var4_4.label;
        var6_6 = -1 << -1;
        var7_7 = var5_5 & var6_6;
        if (var7_7 != 0) {
            var4_4.label = var5_5 -= var6_6;
        } else lbl-1000:
        // 2 sources

        {
            var4_4 = new LaboratoryActivity$restartApp$1(this, (Continuation)var2_2);
        }
        var2_2 = var4_4.result;
        var8_8 = IntrinsicsKt.f();
        var6_6 = var4_4.label;
        var7_7 = 1;
        if (var6_6 == 0) ** GOTO lbl23
        if (var6_6 == var7_7) {
            var1_1 = (Context)var4_4.L$0;
            ResultKt.b(var2_2);
        } else {
            var1_1 = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw var1_1;
lbl23:
            // 1 sources

            ResultKt.b(var2_2);
            var4_4.L$0 = var1_1;
            var4_4.label = var7_7;
            var9_9 = 2000L;
            var2_2 = kotlinx.coroutines.u0.a(var9_9, (Continuation)var4_4);
            if (var2_2 == var8_8) {
                return var8_8;
            }
        }
        l.a.l();
        var2_2 = var1_1.getPackageManager();
        var4_4 = var1_1.getPackageName();
        var2_2 = var2_2.getLaunchIntentForPackage((String)var4_4);
        Intrinsics.e(var2_2);
        var2_2.addFlags(0x10000000);
        var1_1.startActivity((Intent)var2_2);
        Process.killProcess(Process.myPid());
        System.exit(0);
        return Unit.a;
    }

    public boolean isStatusDark() {
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }

    protected void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        object = ((f)this.getMViewBinding()).b;
        View.OnClickListener onClickListener = new k0(this);
        ((View)object).setOnClickListener(onClickListener);
        object = ((f)this.getMViewBinding()).k;
        onClickListener = new b1(this);
        ((View)object).setOnClickListener(onClickListener);
        object = ((f)this.getMViewBinding()).o;
        onClickListener = new l0(this);
        ((View)object).setOnClickListener(onClickListener);
        object = ((f)this.getMViewBinding()).c;
        onClickListener = new m0(this);
        ((View)object).setOnClickListener(onClickListener);
        object = ((f)this.getMViewBinding()).i;
        onClickListener = new n0(this);
        ((View)object).setOnClickListener(onClickListener);
        object = ((f)this.getMViewBinding()).d;
        onClickListener = new o0(this);
        ((View)object).setOnClickListener(onClickListener);
        object = ((f)this.getMViewBinding()).p;
        onClickListener = new p0(this);
        ((View)object).setOnClickListener(onClickListener);
        object = ((f)this.getMViewBinding()).h;
        onClickListener = new q0(this);
        ((View)object).setOnClickListener(onClickListener);
        object = ((f)this.getMViewBinding()).j;
        onClickListener = new r0(this);
        ((View)object).setOnClickListener(onClickListener);
        object = ((f)this.getMViewBinding()).f;
        onClickListener = new s0();
        ((View)object).setOnClickListener(onClickListener);
        object = ((f)this.getMViewBinding()).r;
        onClickListener = new t0(this);
        ((View)object).setOnClickListener(onClickListener);
        object = ((f)this.getMViewBinding()).n;
        onClickListener = new u0(this);
        ((View)object).setOnClickListener(onClickListener);
        object = ((f)this.getMViewBinding()).s;
        onClickListener = new v0();
        ((View)object).setOnClickListener(onClickListener);
        object = ((f)this.getMViewBinding()).l;
        onClickListener = new w0(this);
        ((View)object).setOnClickListener(onClickListener);
        object = ((f)this.getMViewBinding()).m;
        onClickListener = new x0(this);
        ((View)object).setOnClickListener(onClickListener);
        object = ((f)this.getMViewBinding()).g;
        onClickListener = new y0(this);
        ((View)object).setOnClickListener(onClickListener);
        object = ((f)this.getMViewBinding()).q;
        onClickListener = new z0(this);
        ((View)object).setOnClickListener(onClickListener);
        object = ((f)this.getMViewBinding()).e;
        onClickListener = new a1(this);
        ((View)object).setOnClickListener(onClickListener);
    }

    public f w0() {
        f f9 = f.c(this.getLayoutInflater());
        Intrinsics.g(f9, "inflate(...)");
        return f9;
    }
}

