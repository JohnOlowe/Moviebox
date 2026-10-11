/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import androidx.fragment.app.FragmentManager;
import com.google.android.material.bottomsheet.c;
import com.transsion.baseui.R$style;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsnet.downloader.R$layout;
import com.transsnet.downloader.R$string;
import com.transsnet.downloader.dialog.ClearHistoryDialog$a;
import com.transsnet.downloader.dialog.a;
import com.transsnet.downloader.dialog.b;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import py.p;

public final class ClearHistoryDialog
extends BaseDialog {
    public static final ClearHistoryDialog$a f;
    private Function0 c;
    private String d;
    private p e;

    static {
        ClearHistoryDialog$a clearHistoryDialog$a;
        f = clearHistoryDialog$a = new ClearHistoryDialog$a(null);
    }

    public ClearHistoryDialog() {
        int n8 = R$layout.download_clear_history_dialog_layout;
        super(n8);
        this.d = "clear";
    }

    public static /* synthetic */ void n0(ClearHistoryDialog clearHistoryDialog, View view) {
        ClearHistoryDialog.p0(clearHistoryDialog, view);
    }

    public static /* synthetic */ void o0(ClearHistoryDialog clearHistoryDialog, View view) {
        ClearHistoryDialog.q0(clearHistoryDialog, view);
    }

    private static final void p0(ClearHistoryDialog clearHistoryDialog, View view) {
        clearHistoryDialog.dismissAllowingStateLoss();
    }

    private static final void q0(ClearHistoryDialog clearHistoryDialog, View object) {
        object = clearHistoryDialog.c;
        if (object != null) {
            object = (Unit)object.invoke();
        }
        clearHistoryDialog.dismissAllowingStateLoss();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BottomDialogTheme;
        this.setStyle(0, n8);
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

    public void onViewCreated(View object, Bundle object2) {
        String string2 = "view";
        Intrinsics.h(object, string2);
        super.onViewCreated((View)object, (Bundle)object2);
        this.e = object = p.a((View)object);
        if (object != null && (object = ((p)object).b) != null) {
            object2 = new a(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
        if ((object = this.e) != null && (object = ((p)object).c) != null) {
            object2 = this.d;
            string2 = "clear_all";
            boolean bl = Intrinsics.c(object2, string2);
            if (bl) {
                int n8 = R$string.clear_all_history;
                object2 = this.getString(n8);
            } else {
                string2 = "delete";
                int n9 = Intrinsics.c(object2, string2);
                if (n9 != 0) {
                    n9 = R$string.delete;
                    object2 = this.getString(n9);
                } else {
                    n9 = R$string.clear;
                    object2 = this.getString(n9);
                }
            }
            ((TextView)object).setText((CharSequence)object2);
        }
        if ((object = this.e) != null && (object = ((p)object).c) != null) {
            object2 = new b(this);
            ((View)object).setOnClickListener((View.OnClickListener)object2);
        }
    }

    public final void r0(FragmentManager fragmentManager, String string2, String string3, Function0 function0) {
        Intrinsics.h(fragmentManager, "manager");
        Intrinsics.h(string3, "btnType");
        Intrinsics.h(function0, "callback");
        this.d = string3;
        this.c = function0;
        this.show(fragmentManager, string2);
    }
}

