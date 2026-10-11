package com.transsnet.downloader.dialog;

import android.app.Application;
import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.Utils;
import com.mbridge.msdk.MBridgeConstans;
import com.therouter.TheRouter;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.commercializationapi.IInterceptReportApi;
import com.transsion.commercializationapi.ITaskCenterApi;
import com.transsion.memberapi.IMemberApi;
import com.transsion.memberapi.MemberSceneType;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.manager.p;
import com.transsnet.downloader.util.d;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ok.b;
import ok.c;
import py.l;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B\t\b\u0016¢\u0006\u0004\b\u0005\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\u0007J\u000f\u0010\n\u001a\u00020\bH\u0002¢\u0006\u0004\b\n\u0010\u0007J\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\u0007J!\u0010\u0010\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001b\u0010\u0014\u001a\u00020\b2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0012¢\u0006\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010\u0017\u001a\u0004\b\u0004\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001e\u0010\"\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00128\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/transsnet/downloader/dialog/DownloadTaskControlManagerDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "", "haveBatteryPermission", "isEnableMember", "<init>", "(ZZ)V", "()V", "", "initView", "t0", "r0", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lkotlin/Function0;", "callback", "s0", "(Lkotlin/jvm/functions/Function0;)V", "c", "Z", "d", "()Z", "setEnableMember", "(Z)V", "Lpy/l;", "e", "Lpy/l;", "bind", "f", "Lkotlin/jvm/functions/Function0;", "batteryPermissionCallback", "Downloader_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@SourceDebugExtension
/* compiled from: source */
public final class DownloadTaskControlManagerDialog extends BaseDialog {

    /* renamed from: c  reason: collision with root package name */
    private boolean f70777c;

    /* renamed from: d  reason: collision with root package name */
    private boolean f70778d;

    /* renamed from: e  reason: collision with root package name */
    private l f70779e;

    /* renamed from: f  reason: collision with root package name */
    private Function0 f70780f;

    /* compiled from: source */
    public static final class a implements b {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ DownloadTaskControlManagerDialog f70781a;

        a(DownloadTaskControlManagerDialog downloadTaskControlManagerDialog) {
            this.f70781a = downloadTaskControlManagerDialog;
        }

        public void a(boolean z10) {
            b.a.a(this, z10);
        }

        public void onFail() {
            c cVar = c.f62876a;
            String classTag = this.f70781a.getClassTag();
            cVar.a(classTag + " --> interception() --> onFail() --> 失败了");
        }

        public void onSuccess() {
            int i11;
            c.f62876a.a(this.f70781a.getClassTag() + " --> checkRights --> onSuccess() --> 成功了");
            oy.c cVar = new oy.c();
            IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
            if (iMemberApi != null) {
                i11 = iMemberApi.D();
            } else {
                i11 = 1;
            }
            cVar.m(i11);
            p.a aVar = p.f71502a;
            p.a.b(aVar, (Context) null, 1, (Object) null).r(cVar);
            p.a.b(aVar, (Context) null, 1, (Object) null).w();
            uh.b.f35468a.d(R$string.download_task_control_manager_start_mul);
            this.f70781a.dismissAllowingStateLoss();
        }
    }

    public DownloadTaskControlManagerDialog(boolean z10, boolean z11) {
        super(R$layout.dialog_download_task_control_manager_layout);
        this.f70777c = z10;
        this.f70778d = z11;
    }

    private final void initView() {
        Group group;
        Group group2;
        int i11;
        l lVar = this.f70779e;
        int i12 = 8;
        if (!(lVar == null || (group2 = lVar.f76533c) == null)) {
            if (this.f70778d) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            group2.setVisibility(i11);
        }
        l lVar2 = this.f70779e;
        if (lVar2 != null && (group = lVar2.f76532b) != null) {
            if (!this.f70777c) {
                i12 = 0;
            }
            group.setVisibility(i12);
        }
    }

    private final void r0() {
        ITaskCenterApi iTaskCenterApi = (ITaskCenterApi) TheRouter.d(ITaskCenterApi.class, new Object[0]);
        if (iTaskCenterApi != null) {
            iTaskCenterApi.f(0, "", new a(this), MemberSceneType.SCENE_MULTIDL);
        }
    }

    private final void t0() {
        TextView textView;
        TextView textView2;
        TextView textView3;
        String str;
        TextView textView4;
        l lVar = this.f70779e;
        if (!(lVar == null || (textView4 = lVar.f76536f) == null)) {
            textView4.setOnClickListener(new z(this));
        }
        l lVar2 = this.f70779e;
        Integer num = null;
        if (!(lVar2 == null || (textView3 = lVar2.f76539i) == null)) {
            textView3.setOnClickListener(new a0(this));
            if (p.a.b(p.f71502a, (Context) null, 1, (Object) null).i()) {
                str = getString(R$string.download_pause_all);
            } else {
                str = getString(R$string.download_resume_all);
            }
            textView3.setText(str);
        }
        l lVar3 = this.f70779e;
        if (!(lVar3 == null || (textView2 = lVar3.f76537g) == null)) {
            Application a11 = Utils.a();
            int i11 = R$string.download_xx_size_at_once;
            IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
            if (iMemberApi != null) {
                num = Integer.valueOf(iMemberApi.D());
            }
            String string = a11.getString(i11, new Object[]{String.valueOf(num)});
            Intrinsics.g(string, "getString(...)");
            textView2.setText(string);
            textView2.setOnClickListener(new b0(this));
        }
        l lVar4 = this.f70779e;
        if (lVar4 != null && (textView = lVar4.f76535e) != null) {
            textView.setOnClickListener(new c0(this));
        }
    }

    /* access modifiers changed from: private */
    public static final void u0(DownloadTaskControlManagerDialog downloadTaskControlManagerDialog, View view) {
        downloadTaskControlManagerDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void v0(DownloadTaskControlManagerDialog downloadTaskControlManagerDialog, View view) {
        p.a aVar = p.f71502a;
        Class<IInterceptReportApi> cls = IInterceptReportApi.class;
        boolean z10 = false;
        if (p.a.b(aVar, (Context) null, 1, (Object) null).i()) {
            p.a.b(aVar, (Context) null, 1, (Object) null).m();
            IInterceptReportApi iInterceptReportApi = (IInterceptReportApi) TheRouter.d(cls, new Object[0]);
            if (iInterceptReportApi != null) {
                iInterceptReportApi.f();
            }
        } else {
            p.a.b(aVar, (Context) null, 1, (Object) null).w();
            IInterceptReportApi iInterceptReportApi2 = (IInterceptReportApi) TheRouter.d(cls, new Object[0]);
            if (iInterceptReportApi2 != null) {
                iInterceptReportApi2.e();
            }
            IMemberApi iMemberApi = (IMemberApi) TheRouter.d(IMemberApi.class, new Object[0]);
            if (iMemberApi != null) {
                z10 = iMemberApi.g();
            }
            if (z10) {
                uh.b.f35468a.d(R$string.download_task_control_manager_start_mul);
            } else {
                uh.b.f35468a.d(R$string.download_task_control_manager_start);
            }
        }
        downloadTaskControlManagerDialog.dismissAllowingStateLoss();
    }

    /* access modifiers changed from: private */
    public static final void w0(DownloadTaskControlManagerDialog downloadTaskControlManagerDialog, View view) {
        IInterceptReportApi iInterceptReportApi = (IInterceptReportApi) TheRouter.d(IInterceptReportApi.class, new Object[0]);
        if (iInterceptReportApi != null) {
            iInterceptReportApi.g();
        }
        downloadTaskControlManagerDialog.r0();
    }

    /* access modifiers changed from: private */
    public static final void x0(DownloadTaskControlManagerDialog downloadTaskControlManagerDialog, View view) {
        FragmentActivity activity = downloadTaskControlManagerDialog.getActivity();
        if (activity != null && !activity.isFinishing() && !activity.isDestroyed()) {
            d.f71896a.l(activity, "download_manager_dialog", downloadTaskControlManagerDialog.f70780f);
        }
        downloadTaskControlManagerDialog.dismissAllowingStateLoss();
    }

    public void onViewCreated(View view, Bundle bundle) {
        Window window;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        Dialog dialog = getDialog();
        if (!(dialog == null || (window = dialog.getWindow()) == null)) {
            window.setGravity(80);
            window.setDimAmount(0.5f);
            window.setBackgroundDrawable((Drawable) null);
            window.setWindowAnimations(R$style.BaseBottomDialogAnimation);
            window.setLayout(-1, -2);
        }
        this.f70779e = l.a(view);
        initView();
        t0();
    }

    public final void s0(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.f70780f = function0;
    }

    public DownloadTaskControlManagerDialog() {
        this(false, false);
    }
}
