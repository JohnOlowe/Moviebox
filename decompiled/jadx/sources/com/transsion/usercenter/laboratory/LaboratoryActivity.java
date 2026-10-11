package com.transsion.usercenter.laboratory;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.webkit.WebView;
import androidx.lifecycle.v;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.cloud.tmc.launcherlib.LauncherMiniAppConfigHelper;
import com.meituan.android.walle.ChannelReader;
import com.tn.lib.widget.toast.core.h;
import com.transsion.ad.test.TestAdActivity;
import com.transsion.baseui.activity.BaseActivity;
import com.transsion.mbwidget.data.SportWidgetDataManager;
import com.transsion.mbwidget.data.WidgetRefreshWorker;
import com.transsion.push.PushTestActivity;
import fw.f;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00142\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\tJ\u0019\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0012\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\u0010H@¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, d2 = {"Lcom/transsion/usercenter/laboratory/LaboratoryActivity;", "Lcom/transsion/baseui/activity/BaseActivity;", "Lfw/f;", "<init>", "()V", "w0", "()Lfw/f;", "", "isStatusDark", "()Z", "isTranslucent", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/content/Context;", "context", "P0", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "a", "UserCenter_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LaboratoryActivity extends BaseActivity<f> {

    /* renamed from: a  reason: collision with root package name */
    public static final a f68943a = new a((DefaultConstructorMarker) null);

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* access modifiers changed from: private */
    public static final void A0(LaboratoryActivity laboratoryActivity, View view) {
        laboratoryActivity.startActivity(new Intent(laboratoryActivity, PushTestActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void B0(View view) {
        h.f33286a.l("Refresh Widget + 体育Widget强制刷新");
        WidgetRefreshWorker.f55222g.a();
        SportWidgetDataManager.f55203a.h();
    }

    /* access modifiers changed from: private */
    public static final void C0(LaboratoryActivity laboratoryActivity, View view) {
        new LabLocationDialog().k0(laboratoryActivity, RequestParameters.SUBRESOURCE_LOCATION);
    }

    /* access modifiers changed from: private */
    public static final void D0(LaboratoryActivity laboratoryActivity, View view) {
        laboratoryActivity.startActivity(new Intent(laboratoryActivity, LabMiniAppSDKTestActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void E0(LaboratoryActivity laboratoryActivity, View view) {
        new LabFpsDialog().k0(laboratoryActivity, LauncherMiniAppConfigHelper.KEY_FPS);
    }

    /* access modifiers changed from: private */
    public static final void F0(LaboratoryActivity laboratoryActivity, View view) {
        TestAdActivity.f51608b.a(laboratoryActivity);
    }

    /* access modifiers changed from: private */
    public static final void G0(LaboratoryActivity laboratoryActivity, View view) {
        new LabContentModeDialog().k0(laboratoryActivity, "LabContentModeDialog");
    }

    /* access modifiers changed from: private */
    public static final void H0(LaboratoryActivity laboratoryActivity, View view) {
        new LabPhoneBrandDialog().k0(laboratoryActivity, "brand");
    }

    /* access modifiers changed from: private */
    public static final void I0(LaboratoryActivity laboratoryActivity, View view) {
        new LabInfoDialog().k0(laboratoryActivity, "info");
    }

    /* access modifiers changed from: private */
    public static final void J0(LaboratoryActivity laboratoryActivity, View view) {
        laboratoryActivity.startActivity(new Intent(laboratoryActivity, MccActivity.class));
    }

    /* access modifiers changed from: private */
    public static final void K0(LaboratoryActivity laboratoryActivity, View view) {
        new LabChannelDialog().k0(laboratoryActivity, ChannelReader.CHANNEL_KEY);
    }

    /* access modifiers changed from: private */
    public static final void L0(LaboratoryActivity laboratoryActivity, View view) {
        new LabStreamingDialog().k0(laboratoryActivity, "stream");
    }

    /* access modifiers changed from: private */
    public static final void M0(LaboratoryActivity laboratoryActivity, View view) {
        new LabHttpHostDialog().k0(laboratoryActivity, "host");
    }

    /* access modifiers changed from: private */
    public static final void N0(LaboratoryActivity laboratoryActivity, View view) {
        h.f33286a.l("Cold start coming");
        t1 unused = k.d(v.a(laboratoryActivity), (CoroutineContext) null, (CoroutineStart) null, new LaboratoryActivity$onCreate$9$1(laboratoryActivity, (Continuation<? super LaboratoryActivity$onCreate$9$1>) null), 3, (Object) null);
    }

    /* access modifiers changed from: private */
    public static final void O0(View view) {
        h.f33286a.l("js调试ON 当次进程有效");
        WebView.setWebContentsDebuggingEnabled(true);
    }

    /* access modifiers changed from: private */
    public static final void x0(LaboratoryActivity laboratoryActivity, View view) {
        laboratoryActivity.finish();
    }

    /* access modifiers changed from: private */
    public static final void y0(LaboratoryActivity laboratoryActivity, View view) {
        new LabLaneDialog().k0(laboratoryActivity, "lane");
    }

    /* access modifiers changed from: private */
    public static final void z0(LaboratoryActivity laboratoryActivity, View view) {
        new LabWebTestDialog().k0(laboratoryActivity, "webTest");
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0023  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object P0(android.content.Context r5, kotlin.coroutines.Continuation r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof com.transsion.usercenter.laboratory.LaboratoryActivity$restartApp$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            com.transsion.usercenter.laboratory.LaboratoryActivity$restartApp$1 r0 = (com.transsion.usercenter.laboratory.LaboratoryActivity$restartApp$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            com.transsion.usercenter.laboratory.LaboratoryActivity$restartApp$1 r0 = new com.transsion.usercenter.laboratory.LaboratoryActivity$restartApp$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.f()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0035
            if (r2 != r3) goto L_0x002d
            java.lang.Object r5 = r0.L$0
            android.content.Context r5 = (android.content.Context) r5
            kotlin.ResultKt.b(r6)
            goto L_0x0045
        L_0x002d:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x0035:
            kotlin.ResultKt.b(r6)
            r0.L$0 = r5
            r0.label = r3
            r2 = 2000(0x7d0, double:9.88E-321)
            java.lang.Object r6 = kotlinx.coroutines.u0.a(r2, r0)
            if (r6 != r1) goto L_0x0045
            return r1
        L_0x0045:
            com.transsion.baselib.report.l r6 = com.transsion.baselib.report.l.f1671a
            r6.l()
            android.content.pm.PackageManager r6 = r5.getPackageManager()
            java.lang.String r0 = r5.getPackageName()
            android.content.Intent r6 = r6.getLaunchIntentForPackage(r0)
            kotlin.jvm.internal.Intrinsics.e(r6)
            r0 = 268435456(0x10000000, float:2.524355E-29)
            r6.addFlags(r0)
            r5.startActivity(r6)
            int r5 = android.os.Process.myPid()
            android.os.Process.killProcess(r5)
            r5 = 0
            java.lang.System.exit(r5)
            kotlin.Unit r5 = kotlin.Unit.f74408a
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.usercenter.laboratory.LaboratoryActivity.P0(android.content.Context, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public boolean isStatusDark() {
        return true;
    }

    public boolean isTranslucent() {
        return true;
    }

    /* access modifiers changed from: protected */
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ((f) getMViewBinding()).f73250b.setOnClickListener(new k0(this));
        ((f) getMViewBinding()).f73259k.setOnClickListener(new b1(this));
        ((f) getMViewBinding()).f73263o.setOnClickListener(new l0(this));
        ((f) getMViewBinding()).f73251c.setOnClickListener(new m0(this));
        ((f) getMViewBinding()).f73257i.setOnClickListener(new n0(this));
        ((f) getMViewBinding()).f73252d.setOnClickListener(new o0(this));
        ((f) getMViewBinding()).f73264p.setOnClickListener(new p0(this));
        ((f) getMViewBinding()).f73256h.setOnClickListener(new q0(this));
        ((f) getMViewBinding()).f73258j.setOnClickListener(new r0(this));
        ((f) getMViewBinding()).f73254f.setOnClickListener(new s0());
        ((f) getMViewBinding()).f73266r.setOnClickListener(new t0(this));
        ((f) getMViewBinding()).f73262n.setOnClickListener(new u0(this));
        ((f) getMViewBinding()).f73267s.setOnClickListener(new v0());
        ((f) getMViewBinding()).f73260l.setOnClickListener(new w0(this));
        ((f) getMViewBinding()).f73261m.setOnClickListener(new x0(this));
        ((f) getMViewBinding()).f73255g.setOnClickListener(new y0(this));
        ((f) getMViewBinding()).f73265q.setOnClickListener(new z0(this));
        ((f) getMViewBinding()).f73253e.setOnClickListener(new a1(this));
    }

    /* renamed from: w0 */
    public f getViewBinding() {
        f c11 = f.c(getLayoutInflater());
        Intrinsics.g(c11, "inflate(...)");
        return c11;
    }
}
