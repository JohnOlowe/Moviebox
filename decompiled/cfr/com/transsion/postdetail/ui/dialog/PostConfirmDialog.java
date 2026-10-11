/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.dialog;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.google.android.material.bottomsheet.c;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.baseui.util.a;
import com.transsion.postdetail.R$layout;
import com.transsion.postdetail.R$style;
import com.transsion.postdetail.ui.dialog.PostConfirmDialog$a;
import com.transsion.postdetail.ui.dialog.l;
import com.transsion.postdetail.ui.dialog.m;
import kotlin.jvm.internal.Intrinsics;
import so.i;

public final class PostConfirmDialog
extends BaseDialog {
    private PostConfirmDialog$a c;

    public PostConfirmDialog() {
        int n8 = R$layout.dialog_post_confirm;
        super(n8);
    }

    public static /* synthetic */ void n0(PostConfirmDialog postConfirmDialog, View view) {
        PostConfirmDialog.q0(postConfirmDialog, view);
    }

    public static /* synthetic */ void o0(PostConfirmDialog postConfirmDialog, View view) {
        PostConfirmDialog.p0(postConfirmDialog, view);
    }

    private static final void p0(PostConfirmDialog postConfirmDialog, View object) {
        object = postConfirmDialog.c;
        if (object != null) {
            object.a();
        }
        postConfirmDialog.dismiss();
    }

    private static final void q0(PostConfirmDialog postConfirmDialog, View view) {
        postConfirmDialog.dismiss();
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
            n8 = com.transsion.baseui.R$style.bottom_dialog_animations;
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
            a a9 = a.a;
            layoutParams.width = n10 = a9.b((Context)object);
            layoutParams.height = -2;
            n10 = 0;
            object = null;
            window.setBackgroundDrawable(null);
            window.setAttributes(layoutParams);
        }
        return c9;
    }

    public void onViewCreated(View object, Bundle object2) {
        Intrinsics.h(object, "view");
        super.onViewCreated((View)object, (Bundle)object2);
        object = i.a((View)object);
        Intrinsics.g(object, "bind(...)");
        object2 = ((i)object).c;
        l l8 = new l(this);
        ((View)object2).setOnClickListener(l8);
        object = ((i)object).b;
        object2 = new m(this);
        ((View)object).setOnClickListener((View.OnClickListener)object2);
    }

    public final void r0(PostConfirmDialog$a postConfirmDialog$a) {
        this.c = postConfirmDialog$a;
    }
}

