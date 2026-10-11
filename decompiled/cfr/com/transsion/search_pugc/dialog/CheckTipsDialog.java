/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.dialog;

import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.search.R$id;
import com.transsion.search.R$layout;
import com.transsion.search.R$style;
import com.transsion.search_pugc.dialog.CheckTipsDialog$a;
import cr.a;
import cr.b;
import kotlin.jvm.internal.Intrinsics;

public final class CheckTipsDialog
extends BaseDialog {
    public static final CheckTipsDialog$a f;
    private String c;
    private String d;
    private String e;

    static {
        CheckTipsDialog$a checkTipsDialog$a;
        f = checkTipsDialog$a = new CheckTipsDialog$a(null);
    }

    public CheckTipsDialog() {
        String string2;
        int n8 = R$layout.dialog_check;
        super(n8);
        this.c = string2 = "";
        this.d = string2;
        this.e = string2;
    }

    public static /* synthetic */ void n0(CheckTipsDialog checkTipsDialog, View view) {
        CheckTipsDialog.r0(checkTipsDialog, view);
    }

    public static /* synthetic */ void o0(CheckTipsDialog checkTipsDialog, View view) {
        CheckTipsDialog.q0(checkTipsDialog, view);
    }

    private final void p0(View view) {
        Object object;
        int n8 = R$id.btn_left;
        Object object2 = view.findViewById(n8);
        if (object2 != null) {
            object = new a(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = view.findViewById(n8 = R$id.btn_yes)) != null) {
            object = new b(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((n8 = (int)(TextUtils.isEmpty(object2 = this.c) ? 1 : 0)) == 0 && (object2 = (TextView)view.findViewById(n8 = R$id.tv_tips)) != null) {
            object = this.c;
            ((TextView)object2).setText((CharSequence)object);
        }
        if ((n8 = (int)(TextUtils.isEmpty((CharSequence)(object2 = this.d)) ? 1 : 0)) == 0 && (object2 = (TextView)view.findViewById(n8 = R$id.btn_yes)) != null) {
            object = this.d;
            ((TextView)object2).setText((CharSequence)object);
        }
        if ((n8 = (int)(TextUtils.isEmpty((CharSequence)(object2 = this.e)) ? 1 : 0)) == 0 && (view = (TextView)view.findViewById(n8 = R$id.btn_left)) != null) {
            object2 = this.e;
            ((TextView)view).setText((CharSequence)object2);
        }
    }

    private static final void q0(CheckTipsDialog checkTipsDialog, View view) {
        checkTipsDialog.getClass();
        checkTipsDialog.dismissAllowingStateLoss();
    }

    private static final void r0(CheckTipsDialog checkTipsDialog, View view) {
        checkTipsDialog.getClass();
        checkTipsDialog.dismissAllowingStateLoss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BaseDialogStyle;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.p0(view);
    }
}

