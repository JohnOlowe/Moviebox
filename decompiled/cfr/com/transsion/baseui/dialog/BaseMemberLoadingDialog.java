/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.R$id;
import com.transsion.baseui.R$layout;
import com.transsion.baseui.dialog.BaseDialog;
import kotlin.jvm.internal.Intrinsics;

public class BaseMemberLoadingDialog
extends BaseDialog {
    public BaseMemberLoadingDialog() {
        int n8 = R$layout.member_dialog_loading;
        super(n8);
    }

    public void n0() {
        Object object = this.getDialog();
        int n8 = 0;
        if (object != null) {
            ((Dialog)object).setCancelable(false);
        }
        if ((object = this.getDialog()) != null) {
            ((Dialog)object).setCanceledOnTouchOutside(false);
        }
        if ((object = this.getDialog()) != null && (object = ((Dialog)object).getWindow()) != null) {
            n8 = 17;
            ((Window)object).setGravity(n8);
        }
    }

    public void o0(View view, ProgressBar progressBar, TextView textView) {
        Intrinsics.h(progressBar, "viewLoad");
        Intrinsics.h(textView, "tvLoading");
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.center_DialogStyle;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.n0();
        int n8 = R$id.viewBg;
        bundle = view.findViewById(n8);
        int n9 = R$id.viewLoad;
        Object object = view.findViewById(n9);
        String string2 = "findViewById(...)";
        Intrinsics.g(object, string2);
        object = (ProgressBar)object;
        int n10 = R$id.tvLoading;
        view = view.findViewById(n10);
        Intrinsics.g(view, string2);
        view = (TextView)view;
        this.o0((View)((Object)bundle), (ProgressBar)object, (TextView)view);
    }
}

