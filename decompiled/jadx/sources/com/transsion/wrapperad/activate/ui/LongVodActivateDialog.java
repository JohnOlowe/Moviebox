package com.transsion.wrapperad.activate.ui;

import android.app.Dialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.transsion.ad.ps.activate.PSActivateManager;
import com.transsion.ad.ps.activate.PsActivateBean;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberSource;
import com.transsion.wrapperad.R$layout;
import com.transsion.wrapperad.R$style;
import hj.i;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import lg.a;
import zx.c;
import zx.d;
import zx.e;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u000f\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0006\u0010\u0003J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ!\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u0017\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u00182\b\u0010\u001b\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010 \u001a\u00020\u00042\u0006\u0010\u001e\u001a\u00020\u001a2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001a¢\u0006\u0004\b \u0010!R\u0018\u0010\u001b\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0018\u0010\u0019\u001a\u0004\u0018\u00010\u00188\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00148\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0018\u0010+\u001a\u0004\u0018\u00010(8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0016\u0010/\u001a\u00020,8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b-\u0010.¨\u00060"}, d2 = {"Lcom/transsion/wrapperad/activate/ui/LongVodActivateDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "", "s0", "w0", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lzx/e;", "listener", "v0", "(Lzx/e;)V", "Lcom/transsion/memberapi/MemberSource;", "from", "", "pageName", "r0", "(Lcom/transsion/memberapi/MemberSource;Ljava/lang/String;)V", "moduleName", "packageName", "q0", "(Ljava/lang/String;Ljava/lang/String;)V", "c", "Ljava/lang/String;", "d", "Lcom/transsion/memberapi/MemberSource;", "e", "Lzx/e;", "Ley/a;", "f", "Ley/a;", "bind", "", "g", "Z", "isReward", "wrapperad_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class LongVodActivateDialog extends BaseDialog {

    /* renamed from: c  reason: collision with root package name */
    private String f70250c;

    /* renamed from: d  reason: collision with root package name */
    private MemberSource f70251d = MemberSource.SOURCE_STREAM_RESOLUTION_START_PLAY_ERROR;

    /* renamed from: e  reason: collision with root package name */
    private e f70252e;

    /* renamed from: f  reason: collision with root package name */
    private ey.a f70253f;
    /* access modifiers changed from: private */

    /* renamed from: g  reason: collision with root package name */
    public boolean f70254g;

    /* compiled from: source */
    public static final class a implements zm.b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LongVodActivateDialog f70255a;

        a(LongVodActivateDialog longVodActivateDialog) {
            this.f70255a = longVodActivateDialog;
        }

        public void a() {
            a.C0299a aVar = lg.a.f27369a;
            String classTag = this.f70255a.getClassTag();
            a.C0299a.g(aVar, classTag + " --> onResolutionTipFailed() --> onFailed() --> 开通会员失败", false, 2, (Object) null);
        }

        public void onSuccess() {
            this.f70255a.f70254g = true;
            this.f70255a.dismissAllowingStateLoss();
        }
    }

    /* compiled from: source */
    public static final class b implements e {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ LongVodActivateDialog f70256a;

        b(LongVodActivateDialog longVodActivateDialog) {
            this.f70256a = longVodActivateDialog;
        }

        public void a(boolean z10) {
            a.C0299a aVar = lg.a.f27369a;
            String classTag = this.f70256a.getClassTag();
            a.C0299a.g(aVar, classTag + " --> showAd() --> onActivate{open App 状态回调} --> isActivate = " + z10, false, 2, (Object) null);
            this.f70256a.f70254g = z10;
            this.f70256a.dismissAllowingStateLoss();
        }
    }

    public LongVodActivateDialog() {
        super(R$layout.long_vod_dialog_ad_intercept_layout);
    }

    private final void s0() {
        AppCompatImageView appCompatImageView;
        ConstraintLayout constraintLayout;
        ey.a aVar = this.f70253f;
        if (!(aVar == null || (constraintLayout = aVar.f73024d) == null)) {
            constraintLayout.setOnClickListener(new c(this));
        }
        ey.a aVar2 = this.f70253f;
        if (aVar2 != null && (appCompatImageView = aVar2.f73025e) != null) {
            appCompatImageView.setOnClickListener(new d(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void t0(LongVodActivateDialog longVodActivateDialog, View view) {
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            IMemberApi.a.c(iMemberApi, longVodActivateDialog.getActivity(), MemberSource.SOURCE_STREAM_RESOLUTION_ACTIVATE_DIALOG, new a(longVodActivateDialog), false, (String) null, 24, (Object) null);
        }
        longVodActivateDialog.q0("vip", "vip");
    }

    /* access modifiers changed from: private */
    public static final void u0(LongVodActivateDialog longVodActivateDialog, View view) {
        longVodActivateDialog.dismissAllowingStateLoss();
        longVodActivateDialog.q0("close", "close");
    }

    private final void w0() {
        LongVodActivateAdView longVodActivateAdView;
        PsActivateBean b11 = PSActivateManager.f51529a.b();
        if (b11 == null) {
            dismissAllowingStateLoss();
            return;
        }
        ey.a aVar = this.f70253f;
        if (aVar != null && (longVodActivateAdView = aVar.f73022b) != null) {
            longVodActivateAdView.showAd(b11, this, new b(this));
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.center_DialogStyle_ad);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        LongVodActivateAdView longVodActivateAdView;
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        ey.a aVar = this.f70253f;
        if (!(aVar == null || (longVodActivateAdView = aVar.f73022b) == null)) {
            longVodActivateAdView.destroy();
        }
        e eVar = this.f70252e;
        if (eVar != null) {
            eVar.a(this.f70254g);
        }
    }

    public void onResume() {
        super.onResume();
        if (this.f70254g) {
            dismissAllowingStateLoss();
        }
    }

    public void onViewCreated(View view, Bundle bundle) {
        boolean z10;
        ConstraintLayout constraintLayout;
        ConstraintLayout constraintLayout2;
        Window window;
        Window window2;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (!(dialog == null || (window2 = dialog.getWindow()) == null)) {
            window2.setLayout(-1, -2);
        }
        Dialog dialog2 = getDialog();
        if (!(dialog2 == null || (window = dialog2.getWindow()) == null)) {
            window.setGravity(17);
        }
        Dialog dialog3 = getDialog();
        if (dialog3 != null) {
            dialog3.setCancelable(false);
        }
        this.f70253f = ey.a.a(view);
        IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
        if (iMemberApi != null) {
            z10 = iMemberApi.B();
        } else {
            z10 = false;
        }
        if (!z10) {
            ey.a aVar = this.f70253f;
            if (!(aVar == null || (constraintLayout2 = aVar.f73024d) == null)) {
                constraintLayout2.setVisibility(8);
            }
        } else {
            ey.a aVar2 = this.f70253f;
            if (!(aVar2 == null || (constraintLayout = aVar2.f73024d) == null)) {
                constraintLayout.setVisibility(0);
            }
        }
        s0();
        w0();
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_name", "ad_active_hd");
        i iVar = i.f61672a;
        String str = this.f70250c;
        if (str == null) {
            str = "LongVodActivateDialog";
        }
        iVar.s(str, "dialog_show", hashMap);
    }

    public final void q0(String str, String str2) {
        Intrinsics.h(str, "moduleName");
        HashMap hashMap = new HashMap();
        hashMap.put("dialog_name", "ad_active_hd");
        hashMap.put("module_name", str);
        if (str2 == null) {
            str2 = "";
        }
        hashMap.put("package_name", str2);
        i iVar = i.f61672a;
        String str3 = this.f70250c;
        if (str3 == null) {
            str3 = "LongVodActivateDialog";
        }
        iVar.s(str3, "click", hashMap);
    }

    public final void r0(MemberSource memberSource, String str) {
        Intrinsics.h(memberSource, "from");
        this.f70251d = memberSource;
        this.f70250c = str;
    }

    public final void v0(e eVar) {
        this.f70252e = eVar;
    }
}
