package com.transsion.transfer.wifi.connect;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.appcompat.widget.AppCompatTextView;
import com.bumptech.glide.Glide;
import com.mbridge.msdk.MBridgeConstans;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.transfer.R$layout;
import com.transsion.transfer.R$string;
import gv.g;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import lv.a;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0013\u001a\u00020\u00062\u000e\u0010\u0012\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015¢\u0006\u0004\b\u0017\u0010\u0018R\u0018\u0010\u001c\u001a\u0004\u0018\u00010\u00198\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0018\u0010\u001f\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR \u0010\"\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0018\u00010\u00118\u0002@\u0002X\u000e¢\u0006\u0006\n\u0004\b \u0010!¨\u0006#"}, d2 = {"Lcom/transsion/transfer/wifi/connect/TransferWifiConnectDialog;", "Lcom/transsion/baseui/dialog/BaseDialog;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "Lkotlin/Function0;", "callback", "p0", "(Lkotlin/jvm/functions/Function0;)V", "Llv/a;", "wifiInfoModel", "q0", "(Llv/a;)V", "Lgv/g;", "c", "Lgv/g;", "bind", "d", "Llv/a;", "mWifiInfoModel", "e", "Lkotlin/jvm/functions/Function0;", "mOnCloseClick", "Transfer_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class TransferWifiConnectDialog extends BaseDialog {

    /* renamed from: c  reason: collision with root package name */
    private g f67964c;

    /* renamed from: d  reason: collision with root package name */
    private a f67965d;

    /* renamed from: e  reason: collision with root package name */
    private Function0 f67966e;

    public TransferWifiConnectDialog() {
        super(R$layout.dialog_transfer_wifi_connect_layout);
    }

    /* access modifiers changed from: private */
    public static final void o0(TransferWifiConnectDialog transferWifiConnectDialog, View view) {
        Function0 function0 = transferWifiConnectDialog.f67966e;
        if (function0 != null) {
            Unit unit = (Unit) function0.invoke();
        }
        transferWifiConnectDialog.dismissAllowingStateLoss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(0, R$style.center_DialogStyle);
        com.transsion.transfer.wifi.util.g gVar = com.transsion.transfer.wifi.util.g.f68105a;
        String classTag = getClassTag();
        com.transsion.transfer.wifi.util.g.b(gVar, classTag + " --> onCreate() --> 连接弹窗", false, 2, (Object) null);
    }

    public void onDismiss(DialogInterface dialogInterface) {
        Intrinsics.h(dialogInterface, "dialog");
        super.onDismiss(dialogInterface);
        com.transsion.transfer.wifi.util.g gVar = com.transsion.transfer.wifi.util.g.f68105a;
        String classTag = getClassTag();
        com.transsion.transfer.wifi.util.g.b(gVar, classTag + " --> onDismiss() --> 弹窗关闭", false, 2, (Object) null);
    }

    public void onViewCreated(View view, Bundle bundle) {
        AppCompatTextView appCompatTextView;
        AppCompatTextView appCompatTextView2;
        String str;
        AppCompatImageView appCompatImageView;
        Context context;
        AppCompatImageView appCompatImageView2;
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
        g a11 = g.a(view);
        this.f67964c = a11;
        if (!(a11 == null || (appCompatImageView2 = a11.f73735b) == null)) {
            appCompatImageView2.setOnClickListener(new a(this));
        }
        g gVar = this.f67964c;
        if (!(gVar == null || (appCompatImageView = gVar.f73736c) == null || (context = getContext()) == null)) {
            Glide.with(context).load(Integer.valueOf(R$mipmap.ic_loading_transfer)).into((ImageView) appCompatImageView);
        }
        g gVar2 = this.f67964c;
        String str2 = null;
        if (!(gVar2 == null || (appCompatTextView2 = gVar2.f73738e) == null)) {
            a aVar = this.f67965d;
            if (aVar != null) {
                str = aVar.p();
            } else {
                str = null;
            }
            appCompatTextView2.setText(str);
        }
        String string = getResources().getString(R$string.transfer_wifi_connect_dialog_tip);
        a aVar2 = this.f67965d;
        if (aVar2 != null) {
            str2 = aVar2.e();
        }
        String str3 = string + " " + str2;
        g gVar3 = this.f67964c;
        if (gVar3 != null && (appCompatTextView = gVar3.f73737d) != null) {
            appCompatTextView.setText(str3);
        }
    }

    public final void p0(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.f67966e = function0;
    }

    public final void q0(a aVar) {
        this.f67965d = aVar;
    }
}
