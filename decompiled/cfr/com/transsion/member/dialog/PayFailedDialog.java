/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.dialog;

import android.app.Dialog;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import com.tn.lib.widget.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.member.R$layout;
import com.transsion.member.dialog.PayFailedDialog$a;
import com.transsion.member.dialog.b0;
import com.transsion.member.dialog.c0;
import com.transsion.member.dialog.d0;
import gk.b;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import wm.m;

public final class PayFailedDialog
extends BaseDialog {
    public static final PayFailedDialog$a k;
    public static final int l;
    private m c;
    private boolean d;
    private String e;
    private String f;
    private String g;
    private String h;
    private Function0 i;
    private Function0 j;

    static {
        PayFailedDialog$a payFailedDialog$a;
        k = payFailedDialog$a = new PayFailedDialog$a(null);
        l = 8;
    }

    public PayFailedDialog() {
        int n8 = R$layout.dialog_pay_failed_dialog;
        super(n8);
        this.d = true;
    }

    public static /* synthetic */ void n0(PayFailedDialog payFailedDialog, View view) {
        PayFailedDialog.r0(payFailedDialog, view);
    }

    public static /* synthetic */ void o0(PayFailedDialog payFailedDialog, View view) {
        PayFailedDialog.s0(payFailedDialog, view);
    }

    public static /* synthetic */ void p0(PayFailedDialog payFailedDialog, View view) {
        PayFailedDialog.q0(payFailedDialog, view);
    }

    private static final void q0(PayFailedDialog payFailedDialog, View view) {
        payFailedDialog.dismissAllowingStateLoss();
    }

    private static final void r0(PayFailedDialog object, View view) {
        ((DialogFragment)object).dismissAllowingStateLoss();
        object = ((PayFailedDialog)object).i;
        if (object != null) {
            object.invoke();
        }
    }

    private static final void s0(PayFailedDialog object, View view) {
        ((DialogFragment)object).dismissAllowingStateLoss();
        object = ((PayFailedDialog)object).j;
        if (object != null) {
            object.invoke();
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.center_DialogStyle;
        this.setStyle(0, n8);
        if (bundle != null) {
            this.dismissAllowingStateLoss();
        }
    }

    public void onDestroyView() {
        super.onDestroyView();
        this.c = null;
    }

    public void onViewCreated(View object, Bundle object2) {
        int n8;
        int n9;
        Object object3 = "view";
        Intrinsics.h(object, (String)object3);
        super.onViewCreated((View)object, (Bundle)object2);
        object2 = this.getDialog();
        if (object2 != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            n9 = b.a(280);
            n8 = b.a(234);
            ((Window)object2).setLayout(n9, n8);
        }
        if ((object2 = this.getDialog()) != null && (object2 = ((Dialog)object2).getWindow()) != null) {
            n9 = 17;
            ((Window)object2).setGravity(n9);
        }
        if ((object2 = this.getDialog()) != null) {
            n9 = 1;
            ((Dialog)object2).setCancelable(n9 != 0);
        }
        object2 = this.getDialog();
        n9 = 0;
        object3 = null;
        if (object2 != null) {
            ((Dialog)object2).setCanceledOnTouchOutside(false);
        }
        this.c = object = m.a((View)object);
        if (object != null) {
            object2 = ((m)object).b;
            String string2 = "ivClose";
            Intrinsics.g(object2, string2);
            n8 = this.d ? 1 : 0;
            if (n8 == 0) {
                n9 = 8;
            }
            ((View)object2).setVisibility(n9);
            object2 = ((m)object).b;
            object3 = new b0(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
            object2 = this.e;
            if (object2 != null) {
                object3 = ((m)object).f;
                ((TextView)object3).setText((CharSequence)object2);
            }
            if ((object2 = this.f) != null) {
                object3 = ((m)object).e;
                ((TextView)object3).setText((CharSequence)object2);
            }
            if ((object2 = this.g) != null) {
                object3 = ((m)object).c;
                ((TextView)object3).setText((CharSequence)object2);
            }
            if ((object2 = this.h) != null) {
                object3 = ((m)object).d;
                ((TextView)object3).setText((CharSequence)object2);
            }
            object2 = ((m)object).c;
            object3 = new c0(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object3);
            object = ((m)object).d;
            object2 = new d0(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public final PayFailedDialog t0(String string2) {
        this.h = string2;
        Object object = this.c;
        if (object != null && (object = ((m)object).d) != null) {
            ((TextView)object).setText(string2);
        }
        return this;
    }

    public final PayFailedDialog u0(String string2) {
        this.f = string2;
        Object object = this.c;
        if (object != null && (object = ((m)object).e) != null) {
            ((TextView)object).setText(string2);
        }
        return this;
    }

    public final PayFailedDialog v0(Function0 function0) {
        Intrinsics.h(function0, "listener");
        this.j = function0;
        return this;
    }

    public final PayFailedDialog w0(Function0 function0) {
        Intrinsics.h(function0, "listener");
        this.i = function0;
        return this;
    }

    public final PayFailedDialog x0(String string2) {
        this.g = string2;
        Object object = this.c;
        if (object != null && (object = ((m)object).c) != null) {
            ((TextView)object).setText(string2);
        }
        return this;
    }

    public final PayFailedDialog y0(String string2) {
        this.e = string2;
        Object object = this.c;
        if (object != null && (object = ((m)object).f) != null) {
            ((TextView)object).setText(string2);
        }
        return this;
    }
}

