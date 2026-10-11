package com.transsion.transfer.wifi.ui;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.lifecycle.v;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.transfer.R$layout;
import com.transsion.transfer.wifi.util.g;
import gv.e;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.t1;
import kv.c;
import lv.a;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0017\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016¨\u0006\u0018"}, d2 = {"Lcom/transsion/transfer/wifi/ui/ShareMbApkDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Llv/a;", "wifiInfoModel", "r0", "(Llv/a;)V", "Lgv/e;", "c", "Lgv/e;", "bind", "d", "Llv/a;", "mWifiInfoModel", "Transfer_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class ShareMbApkDialog extends BaseDialog {
    /* access modifiers changed from: private */

    /* renamed from: c  reason: collision with root package name */
    public e f68043c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public a f68044d;

    public ShareMbApkDialog() {
        super(R$layout.dialog_share_mb_apk_layout);
    }

    /* access modifiers changed from: private */
    public static final void q0(ShareMbApkDialog shareMbApkDialog, View view) {
        shareMbApkDialog.dismissAllowingStateLoss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.center_DialogStyle);
        g gVar = g.f68105a;
        String classTag = getClassTag();
        g.b(gVar, classTag + " --> onCreate() --> 分享弹窗", false, 2, (Object) null);
    }

    public void onViewCreated(View view, Bundle bundle) {
        AppCompatImageView appCompatImageView;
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
        this.f68043c = e.a(view);
        t1 unused = k.d(v.a(this), (CoroutineContext) null, (CoroutineStart) null, new ShareMbApkDialog$onViewCreated$1(this, (Continuation<? super ShareMbApkDialog$onViewCreated$1>) null), 3, (Object) null);
        c.f75614a.n();
        e eVar = this.f68043c;
        if (eVar != null && (appCompatImageView = eVar.f73726b) != null) {
            appCompatImageView.setOnClickListener(new a(this));
        }
    }

    public final void r0(a aVar) {
        this.f68044d = aVar;
    }
}
