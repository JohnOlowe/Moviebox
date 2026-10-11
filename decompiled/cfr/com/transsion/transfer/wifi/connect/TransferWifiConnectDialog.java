/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.connect;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.R$mipmap;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.transfer.R$layout;
import com.transsion.transfer.R$string;
import com.transsion.transfer.wifi.connect.a;
import com.transsion.transfer.wifi.util.g;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

public final class TransferWifiConnectDialog
extends BaseDialog {
    private gv.g c;
    private lv.a d;
    private Function0 e;

    public TransferWifiConnectDialog() {
        int n8 = R$layout.dialog_transfer_wifi_connect_layout;
        super(n8);
    }

    public static /* synthetic */ void n0(TransferWifiConnectDialog transferWifiConnectDialog, View view) {
        TransferWifiConnectDialog.o0(transferWifiConnectDialog, view);
    }

    private static final void o0(TransferWifiConnectDialog transferWifiConnectDialog, View object) {
        object = transferWifiConnectDialog.e;
        if (object != null) {
            object = (Unit)object.invoke();
        }
        transferWifiConnectDialog.dismissAllowingStateLoss();
    }

    public void onCreate(Bundle object) {
        super.onCreate((Bundle)object);
        int n8 = R$style.center_DialogStyle;
        this.setStyle(0, n8);
        object = g.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onCreate() --> \u8fde\u63a5\u5f39\u7a97");
        string2 = stringBuilder.toString();
        g.b((g)object, string2, false, 2, null);
    }

    public void onDismiss(DialogInterface object) {
        Intrinsics.h(object, "dialog");
        super.onDismiss((DialogInterface)object);
        object = g.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onDismiss() --> \u5f39\u7a97\u5173\u95ed");
        string2 = stringBuilder.toString();
        g.b((g)object, string2, false, 2, null);
    }

    public void onViewCreated(View object, Bundle object2) {
        int n8;
        Object object3 = "view";
        Intrinsics.h(object, (String)object3);
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = this.getDialog();
        if (object2 != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            n8 = -1;
            int n9 = -2;
            ((Window)object2).setLayout(n8, n9);
        }
        if ((object2 = this.getDialog()) != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            n8 = 17;
            ((Window)object2).setGravity(n8);
        }
        if ((object2 = this.getDialog()) != null) {
            n8 = 0;
            object3 = null;
            ((Dialog)object2).setCancelable(false);
        }
        this.c = object = gv.g.a((View)object);
        if (object != null && (object = ((gv.g)object).b) != null) {
            object2 = new a(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.c) != null && (object = ((gv.g)object).c) != null && (object2 = this.getContext()) != null) {
            object2 = Glide.with((Context)object2);
            n8 = R$mipmap.ic_loading_transfer;
            object3 = n8;
            object2 = ((RequestManager)object2).load((Integer)object3);
            ((RequestBuilder)object2).into((ImageView)object);
        }
        object = this.c;
        object2 = null;
        if (object != null && (object = ((gv.g)object).e) != null) {
            object3 = this.d;
            if (object3 != null) {
                object3 = ((lv.a)object3).p();
            } else {
                n8 = 0;
                object3 = null;
            }
            ((TextView)object).setText((CharSequence)object3);
        }
        object = this.getResources();
        n8 = R$string.transfer_wifi_connect_dialog_tip;
        object = ((Resources)object).getString(n8);
        object3 = this.d;
        if (object3 != null) {
            object2 = ((lv.a)object3).e();
        }
        object3 = new StringBuilder();
        ((StringBuilder)object3).append((String)object);
        ((StringBuilder)object3).append(" ");
        ((StringBuilder)object3).append((String)object2);
        object = ((StringBuilder)object3).toString();
        object2 = this.c;
        if (object2 != null && (object2 = ((gv.g)object2).d) != null) {
            ((TextView)object2).setText((CharSequence)object);
        }
    }

    public final void p0(Function0 function0) {
        Intrinsics.h(function0, "callback");
        this.e = function0;
    }

    public final void q0(lv.a a9) {
        this.d = a9;
    }
}

