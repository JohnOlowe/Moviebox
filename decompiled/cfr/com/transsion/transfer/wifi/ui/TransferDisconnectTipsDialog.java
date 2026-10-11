/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.ui;

import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.DialogFragment;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.transfer.R$layout;
import com.transsion.transfer.R$style;
import com.transsion.transfer.wifi.ui.b;
import com.transsion.transfer.wifi.ui.c;
import gv.f;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class TransferDisconnectTipsDialog
extends BaseDialog {
    private Function1 c;

    public TransferDisconnectTipsDialog() {
        int n8 = R$layout.dialog_transfer_disconnect;
        super(n8);
    }

    public static /* synthetic */ void n0(TransferDisconnectTipsDialog transferDisconnectTipsDialog, View view) {
        TransferDisconnectTipsDialog.p0(transferDisconnectTipsDialog, view);
    }

    public static /* synthetic */ void o0(TransferDisconnectTipsDialog transferDisconnectTipsDialog, View view) {
        TransferDisconnectTipsDialog.q0(transferDisconnectTipsDialog, view);
    }

    private static final void p0(TransferDisconnectTipsDialog object, View object2) {
        ((DialogFragment)object).dismissAllowingStateLoss();
        object = ((TransferDisconnectTipsDialog)object).c;
        if (object != null) {
            object2 = Boolean.FALSE;
            object.invoke(object2);
        }
    }

    private static final void q0(TransferDisconnectTipsDialog object, View object2) {
        ((DialogFragment)object).dismissAllowingStateLoss();
        object = ((TransferDisconnectTipsDialog)object).c;
        if (object != null) {
            object2 = Boolean.TRUE;
            object.invoke(object2);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BaseDialogStyle;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, (Bundle)object2);
        object = f.a((View)object);
        Intrinsics.g(object, "bind(...)");
        object2 = ((f)object).b;
        b b9 = new b(this);
        ((View)object2).setOnClickListener(b9);
        object = ((f)object).c;
        object2 = new c(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    public final void r0(Function1 function1) {
        Intrinsics.h(function1, "call");
        this.c = function1;
    }
}

