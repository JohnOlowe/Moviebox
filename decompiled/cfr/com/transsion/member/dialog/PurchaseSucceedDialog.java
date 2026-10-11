/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.google.android.material.bottomsheet.c;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.R$layout;
import com.transsion.member.a;
import com.transsion.member.dialog.PurchaseSucceedDialog$a;
import com.transsion.member.dialog.e0;
import com.transsion.member.dialog.f0;
import kotlin.jvm.internal.Intrinsics;
import wm.d;
import zm.k;

public final class PurchaseSucceedDialog
extends BaseDialog {
    public static final PurchaseSucceedDialog$a g;
    public static final int h;
    private d c;
    private String d;
    private String e;
    private k f;

    static {
        PurchaseSucceedDialog$a purchaseSucceedDialog$a;
        g = purchaseSucceedDialog$a = new PurchaseSucceedDialog$a(null);
        h = 8;
    }

    public PurchaseSucceedDialog() {
        int n8 = R$layout.dialog_fragment_purchase_succeed;
        super(n8);
    }

    public PurchaseSucceedDialog(String string2, String string3, k k8) {
        this();
        this.d = string2;
        this.e = string3;
        this.f = k8;
    }

    public static /* synthetic */ void n0(PurchaseSucceedDialog purchaseSucceedDialog, View view) {
        PurchaseSucceedDialog.q0(purchaseSucceedDialog, view);
    }

    public static /* synthetic */ void o0(PurchaseSucceedDialog purchaseSucceedDialog, View view) {
        PurchaseSucceedDialog.p0(purchaseSucceedDialog, view);
    }

    private static final void p0(PurchaseSucceedDialog purchaseSucceedDialog, View view) {
        purchaseSucceedDialog.dismissAllowingStateLoss();
    }

    private static final void q0(PurchaseSucceedDialog object, View view) {
        ((DialogFragment)object).dismissAllowingStateLoss();
        object = ((PurchaseSucceedDialog)object).f;
        if (object != null) {
            object.b();
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
        a a9 = a.a;
        String string2 = this.getClassTag();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(string2);
        stringBuilder.append(" --> onCreate()");
        string2 = stringBuilder.toString();
        a9.a(string2);
        if (bundle != null) {
            this.dismissAllowingStateLoss();
        }
    }

    public Dialog onCreateDialog(Bundle object) {
        int n8;
        object = this.requireContext();
        Intrinsics.g(object, "requireContext(...)");
        int n9 = this.getTheme();
        c c9 = new c((Context)object, n9);
        Window window = c9.getWindow();
        if (window != null) {
            n8 = R$style.BaseBottomDialogAnimation;
            window.setWindowAnimations(n8);
        }
        if ((window = c9.getWindow()) != null) {
            int n10;
            window.setGravity(80);
            n8 = 0x3F000000;
            float f9 = 0.5f;
            window.setDimAmount(f9);
            WindowManager.LayoutParams layoutParams = window.getAttributes();
            if (layoutParams == null) {
                layoutParams = new WindowManager.LayoutParams();
            }
            com.transsion.baseui.util.a a9 = com.transsion.baseui.util.a.a;
            layoutParams.width = n10 = a9.b((Context)object);
            n10 = 0;
            object = null;
            window.setBackgroundDrawable(null);
            window.setAttributes(layoutParams);
        }
        return c9;
    }

    public void onSaveInstanceState(Bundle bundle) {
        Intrinsics.h(bundle, "outState");
        super.onSaveInstanceState(bundle);
        String string2 = this.d;
        bundle.putString("title", string2);
        string2 = this.e;
        bundle.putString("buttonTitle", string2);
    }

    public void onViewCreated(View object, Bundle object2) {
        boolean bl;
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = this.getDialog();
        if (object2 != null) {
            bl = true;
            ((Dialog)object2).setCancelable(bl);
        }
        if ((object2 = this.getDialog()) != null) {
            bl = false;
            string2 = null;
            ((Dialog)object2).setCanceledOnTouchOutside(false);
        }
        this.c = object = wm.d.a((View)object);
        if (object != null && (object = ((d)object).e) != null) {
            object2 = new e0(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.c) != null && (object = ((d)object).h) != null) {
            object2 = this.d;
            ((TextView)object).setText((CharSequence)object2);
        }
        if ((object = this.c) != null && (object = ((d)object).d) != null) {
            object2 = this.e;
            ((TextView)object).setText((CharSequence)object2);
        }
        if ((object = this.c) != null && (object = ((d)object).c) != null) {
            object2 = new f0(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public final void r0(String string2) {
        this.e = string2;
    }

    public final void s0(k k8) {
        this.f = k8;
    }

    public final void t0(String string2) {
        this.d = string2;
    }
}

