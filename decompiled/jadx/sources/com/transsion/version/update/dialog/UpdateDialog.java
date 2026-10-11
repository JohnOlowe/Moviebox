package com.transsion.version.update.dialog;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.blankj.utilcode.util.i;
import com.google.android.material.bottomsheet.c;
import com.mbridge.msdk.MBridgeConstans;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.version.update.NoticeConfig;
import com.transsion.version.update.R$layout;
import com.transsion.version.update.R$string;
import com.transsion.version.update.R$style;
import com.transsion.version.update.RemoteVersionInfo;
import com.transsion.version.update.UpdateManager;
import fx.b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import lg.a;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 62\u00020\u0001:\u00017B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00020\u00062\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\t¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0003J!\u0010\u0017\u001a\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u001a\u001a\u00020\u00192\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001f\u001a\u00020\u00062\b\u0010\u001d\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001e\u001a\u00020\n¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010!\u001a\u00020\nH\u0016¢\u0006\u0004\b!\u0010\"R\u0018\u0010&\u001a\u0004\u0018\u00010#8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010\u001e\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b'\u0010(R$\u0010+\u001a\u0010\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\t8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b)\u0010*R\u0018\u0010.\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b,\u0010-R\"\u00105\u001a\u00020\u00158\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00068"}, d2 = {"Lcom/transsion/version/update/dialog/UpdateDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lkotlin/Function1;", "", "callback", "t0", "(Lkotlin/jvm/functions/Function1;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Landroidx/fragment/app/FragmentManager;", "manager", "", "tag", "show", "(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V", "Landroid/app/Dialog;", "onCreateDialog", "(Landroid/os/Bundle;)Landroid/app/Dialog;", "Lcom/transsion/version/update/RemoteVersionInfo;", "versionInfo", "manual", "u0", "(Lcom/transsion/version/update/RemoteVersionInfo;Z)V", "b0", "()Z", "Lex/a;", "c", "Lex/a;", "viewBinding", "d", "Ljava/lang/Boolean;", "e", "Lkotlin/jvm/functions/Function1;", "onUpdateClick", "f", "Lcom/transsion/version/update/RemoteVersionInfo;", "remoteVersionInfo", "g", "Ljava/lang/String;", "getUpdateVersionName", "()Ljava/lang/String;", "setUpdateVersionName", "(Ljava/lang/String;)V", "updateVersionName", "h", "a", "Update_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class UpdateDialog extends BaseDialog {

    /* renamed from: h  reason: collision with root package name */
    public static final a f69639h = new a((DefaultConstructorMarker) null);

    /* renamed from: c  reason: collision with root package name */
    private ex.a f69640c;

    /* renamed from: d  reason: collision with root package name */
    private Boolean f69641d = Boolean.FALSE;

    /* renamed from: e  reason: collision with root package name */
    private Function1 f69642e;

    /* renamed from: f  reason: collision with root package name */
    private RemoteVersionInfo f69643f;

    /* renamed from: g  reason: collision with root package name */
    private String f69644g = "";

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final UpdateDialog a(RemoteVersionInfo remoteVersionInfo, boolean z10, Function1 function1) {
            Intrinsics.h(remoteVersionInfo, "remoteVersionInfo");
            Intrinsics.h(function1, "callback");
            UpdateDialog updateDialog = new UpdateDialog();
            Bundle bundle = new Bundle();
            bundle.putParcelable("remoteVersionInfo", remoteVersionInfo);
            bundle.putBoolean("key_manual", z10);
            updateDialog.setArguments(bundle);
            updateDialog.u0(remoteVersionInfo, z10);
            updateDialog.t0(function1);
            return updateDialog;
        }

        private a() {
        }
    }

    public UpdateDialog() {
        super(R$layout.dialog_update_layout_white_theme);
    }

    /* access modifiers changed from: private */
    public static final void q0(UpdateDialog updateDialog, DialogInterface dialogInterface) {
        a.C0299a aVar = lg.a.f27369a;
        Boolean bool = updateDialog.f69641d;
        a.C0299a.f(aVar, "update", "manual=" + bool + " onShow Listener  " + updateDialog, false, 4, (Object) null);
        if (!Intrinsics.c(updateDialog.f69641d, Boolean.TRUE)) {
            UpdateManager.f69625f.a().h(updateDialog.f69644g);
        }
    }

    /* access modifiers changed from: private */
    public static final void r0(UpdateDialog updateDialog, View view) {
        updateDialog.dismissAllowingStateLoss();
        Function1 function1 = updateDialog.f69642e;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
    }

    /* access modifiers changed from: private */
    public static final void s0(boolean z10, UpdateDialog updateDialog, View view) {
        if (!z10) {
            updateDialog.dismissAllowingStateLoss();
        }
        Function1 function1 = updateDialog.f69642e;
        if (function1 != null) {
            function1.invoke(Boolean.TRUE);
        }
    }

    public boolean b0() {
        if (Intrinsics.c(this.f69641d, Boolean.TRUE)) {
            return true;
        }
        a.C0299a aVar = lg.a.f27369a;
        a.C0299a.f(aVar, "update", "被弹窗拦截策略拦截 " + this, false, 4, (Object) null);
        return false;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.BottomDialogTheme);
        if (bundle != null) {
            dismissAllowingStateLoss();
        }
    }

    public Dialog onCreateDialog(Bundle bundle) {
        Context requireContext = requireContext();
        Intrinsics.g(requireContext, "requireContext(...)");
        c cVar = new c(requireContext, getTheme());
        cVar.setCanceledOnTouchOutside(false);
        Window window = cVar.getWindow();
        if (window != null) {
            window.setGravity(17);
            window.setDimAmount(0.5f);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes == null) {
                attributes = new WindowManager.LayoutParams();
            }
            attributes.width = gk.a.f61324a.a(requireContext);
            window.setBackgroundDrawable((Drawable) null);
            window.setAttributes(attributes);
        }
        cVar.setOnShowListener(new fx.c(this));
        return cVar;
    }

    public void onResume() {
        super.onResume();
    }

    public void onViewCreated(View view, Bundle bundle) {
        boolean z10;
        String str;
        String str2;
        long j11;
        Boolean bool;
        TextView textView;
        TextView textView2;
        TextView textView3;
        ex.a aVar;
        TextView textView4;
        ex.a aVar2;
        TextView textView5;
        TextView textView6;
        ImageView imageView;
        ImageView imageView2;
        NoticeConfig noticeConfig;
        NoticeConfig noticeConfig2;
        NoticeConfig noticeConfig3;
        Intrinsics.h(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        super.onViewCreated(view, bundle);
        this.f69640c = ex.a.a(view);
        RemoteVersionInfo remoteVersionInfo = this.f69643f;
        int i11 = 0;
        if (remoteVersionInfo == null || !remoteVersionInfo.getForceUpdate()) {
            z10 = false;
        } else {
            z10 = true;
        }
        RemoteVersionInfo remoteVersionInfo2 = this.f69643f;
        String str3 = null;
        if (remoteVersionInfo2 == null || (noticeConfig3 = remoteVersionInfo2.getNoticeConfig()) == null) {
            str = null;
        } else {
            str = noticeConfig3.getUpdateTitle();
        }
        RemoteVersionInfo remoteVersionInfo3 = this.f69643f;
        if (remoteVersionInfo3 == null || (noticeConfig2 = remoteVersionInfo3.getNoticeConfig()) == null) {
            str2 = null;
        } else {
            str2 = noticeConfig2.getUpdateDesc();
        }
        RemoteVersionInfo remoteVersionInfo4 = this.f69643f;
        if (remoteVersionInfo4 != null) {
            j11 = remoteVersionInfo4.getInstallPkgSize();
        } else {
            j11 = 0;
        }
        i.f(j11, 1048576);
        RemoteVersionInfo remoteVersionInfo5 = this.f69643f;
        if (!(remoteVersionInfo5 == null || (noticeConfig = remoteVersionInfo5.getNoticeConfig()) == null)) {
            noticeConfig.getUpdateVersionCode();
        }
        Bundle arguments = getArguments();
        if (arguments != null) {
            bool = Boolean.valueOf(arguments.getBoolean("key_manual"));
        } else {
            bool = null;
        }
        this.f69641d = bool;
        a.C0299a.f(lg.a.f27369a, "update", "manual=" + bool + " onViewCreated  " + this, false, 4, (Object) null);
        Context context = getContext();
        if (context != null) {
            try {
                Drawable applicationIcon = context.getPackageManager().getApplicationIcon(context.getPackageName());
                Intrinsics.g(applicationIcon, "getApplicationIcon(...)");
                ex.a aVar3 = this.f69640c;
                if (!(aVar3 == null || (imageView2 = aVar3.f73002d) == null)) {
                    imageView2.setImageDrawable(applicationIcon);
                    Unit unit = Unit.f74408a;
                }
            } catch (Exception unused) {
                ex.a aVar4 = this.f69640c;
                if (!(aVar4 == null || (imageView = aVar4.f73002d) == null)) {
                    imageView.setVisibility(8);
                    Unit unit2 = Unit.f74408a;
                }
            }
        }
        ex.a aVar5 = this.f69640c;
        if (!(aVar5 == null || (textView6 = aVar5.f73009k) == null)) {
            Context context2 = getContext();
            if (context2 != null) {
                str3 = context2.getString(R$string.version, new Object[]{this.f69644g});
            }
            textView6.setText(str3);
        }
        if (!(str == null || str.length() == 0 || (aVar2 = this.f69640c) == null || (textView5 = aVar2.f73008j) == null)) {
            textView5.setText(str);
        }
        if (!(str2 == null || str2.length() == 0 || (aVar = this.f69640c) == null || (textView4 = aVar.f73005g) == null)) {
            textView4.setText(str2);
        }
        Dialog dialog = getDialog();
        if (dialog != null) {
            dialog.setCancelable(!z10);
        }
        Dialog dialog2 = getDialog();
        if (dialog2 != null) {
            dialog2.setCanceledOnTouchOutside(true ^ z10);
        }
        ex.a aVar6 = this.f69640c;
        if (!(aVar6 == null || (textView3 = aVar6.f73000b) == null)) {
            if (z10) {
                i11 = 8;
            }
            textView3.setVisibility(i11);
        }
        ex.a aVar7 = this.f69640c;
        if (!(aVar7 == null || (textView2 = aVar7.f73000b) == null)) {
            textView2.setOnClickListener(new fx.a(this));
        }
        ex.a aVar8 = this.f69640c;
        if (aVar8 != null && (textView = aVar8.f73001c) != null) {
            textView.setOnClickListener(new b(z10, this));
        }
    }

    public void show(FragmentManager fragmentManager, String str) {
        Intrinsics.h(fragmentManager, "manager");
        super.show(fragmentManager, str);
    }

    public final void t0(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.f69642e = function1;
    }

    public final void u0(RemoteVersionInfo remoteVersionInfo, boolean z10) {
        String str;
        NoticeConfig noticeConfig;
        this.f69643f = remoteVersionInfo;
        if (remoteVersionInfo == null || (noticeConfig = remoteVersionInfo.getNoticeConfig()) == null || (str = noticeConfig.getUpdateVersionName()) == null) {
            str = "";
        }
        this.f69644g = str;
        this.f69641d = Boolean.valueOf(z10);
    }
}
