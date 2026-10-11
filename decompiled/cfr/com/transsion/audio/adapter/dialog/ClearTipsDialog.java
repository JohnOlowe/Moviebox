/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.audio.adapter.dialog;

import aj.a;
import aj.b;
import aj.c;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.transsion.audio.R$id;
import com.transsion.audio.R$layout;
import com.transsion.audio.R$style;
import com.transsion.audio.adapter.dialog.ClearTipsDialog$a;
import com.transsion.baseui.dialog.BaseDialog;
import kotlin.jvm.internal.Intrinsics;

public final class ClearTipsDialog
extends BaseDialog {
    public static final ClearTipsDialog$a g;
    private a c;
    private String d;
    private String e;
    private String f;

    static {
        ClearTipsDialog$a clearTipsDialog$a;
        g = clearTipsDialog$a = new ClearTipsDialog$a(null);
    }

    public ClearTipsDialog() {
        String string2;
        int n8 = R$layout.clear_dialog_check;
        super(n8);
        this.d = string2 = "";
        this.e = string2;
        this.f = string2;
    }

    public static /* synthetic */ void n0(ClearTipsDialog clearTipsDialog, View view) {
        ClearTipsDialog.r0(clearTipsDialog, view);
    }

    public static /* synthetic */ void o0(ClearTipsDialog clearTipsDialog, View view) {
        ClearTipsDialog.q0(clearTipsDialog, view);
    }

    private final void p0(View view) {
        Object object;
        int n8 = R$id.btn_left;
        Object object2 = view.findViewById(n8);
        if (object2 != null) {
            object = new b(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((object2 = view.findViewById(n8 = R$id.btn_yes)) != null) {
            object = new c(this);
            ((View)object2).setOnClickListener((View.OnClickListener)object);
        }
        if ((n8 = (int)(TextUtils.isEmpty(object2 = this.d) ? 1 : 0)) == 0 && (object2 = (TextView)view.findViewById(n8 = R$id.tv_tips)) != null) {
            object = this.d;
            ((TextView)object2).setText((CharSequence)object);
        }
        if ((n8 = (int)(TextUtils.isEmpty((CharSequence)(object2 = this.e)) ? 1 : 0)) == 0 && (object2 = (TextView)view.findViewById(n8 = R$id.btn_yes)) != null) {
            object = this.e;
            ((TextView)object2).setText((CharSequence)object);
        }
        if ((n8 = (int)(TextUtils.isEmpty((CharSequence)(object2 = this.f)) ? 1 : 0)) == 0 && (view = (TextView)view.findViewById(n8 = R$id.btn_left)) != null) {
            object2 = this.f;
            ((TextView)view).setText((CharSequence)object2);
        }
    }

    private static final void q0(ClearTipsDialog clearTipsDialog, View object) {
        object = clearTipsDialog.c;
        if (object != null) {
            object.a();
        }
        clearTipsDialog.dismissAllowingStateLoss();
    }

    private static final void r0(ClearTipsDialog clearTipsDialog, View object) {
        object = clearTipsDialog.c;
        if (object != null) {
            object.b();
        }
        clearTipsDialog.dismissAllowingStateLoss();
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

    public final void s0(a a9) {
        Intrinsics.h(a9, "listener");
        this.c = a9;
    }
}

