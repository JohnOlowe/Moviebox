/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.edit.dialog;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.view.Window;
import android.widget.EditText;
import android.widget.TextView;
import com.blankj.utilcode.util.KeyboardUtils;
import com.tn.lib.widget.dialog.TRBaseDialog;
import com.transsion.usercenter.R$id;
import com.transsion.usercenter.R$layout;
import com.transsion.usercenter.edit.dialog.EditNameDialog$a;
import com.transsion.usercenter.edit.dialog.EditNameDialog$b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import nw.a;
import oh.h;

public final class EditNameDialog
extends TRBaseDialog
implements View.OnClickListener {
    private EditText f;
    private TextView g;
    private TextView h;
    private EditNameDialog$a i;
    private String j = "";
    private int k = 50;
    private boolean l;

    public static /* synthetic */ void e0(EditNameDialog editNameDialog) {
        EditNameDialog.l0(editNameDialog);
    }

    public static final /* synthetic */ boolean f0(EditNameDialog editNameDialog) {
        return editNameDialog.l;
    }

    public static final /* synthetic */ EditText g0(EditNameDialog editNameDialog) {
        return editNameDialog.f;
    }

    public static final /* synthetic */ int h0(EditNameDialog editNameDialog) {
        return editNameDialog.k;
    }

    public static final /* synthetic */ TextView i0(EditNameDialog editNameDialog) {
        return editNameDialog.h;
    }

    public static final /* synthetic */ void j0(EditNameDialog editNameDialog, boolean bl) {
        editNameDialog.l = bl;
    }

    private final void k0(View object) {
        boolean bl;
        object = this.f;
        if (object != null) {
            object = ((EditText)object).getText();
        } else {
            bl = false;
            object = null;
        }
        object = StringsKt.n1(String.valueOf(object));
        Object object2 = object.toString();
        bl = TextUtils.isEmpty((CharSequence)object2);
        if (bl) {
            return;
        }
        object = this.j;
        bl = TextUtils.equals((CharSequence)object, (CharSequence)object2);
        if (bl) {
            this.X();
            return;
        }
        int n8 = 4;
        String string2 = "\\n";
        String string3 = "";
        String string4 = StringsKt.Q((String)object2, string2, string3, false, n8, null);
        int n9 = 4;
        String string5 = "\\t";
        String string6 = "";
        this.j = object = StringsKt.Q(string4, string5, string6, false, n9, null);
        object2 = this.i;
        if (object2 != null) {
            object2.onDialogConfirm((String)object);
        }
        this.X();
    }

    private static final void l0(EditNameDialog object) {
        boolean bl;
        ((EditNameDialog)object).l = bl = true;
        EditText editText = ((EditNameDialog)object).f;
        if (editText != null) {
            String string2 = ((EditNameDialog)object).j;
            editText.setText(string2);
        }
        if ((editText = ((EditNameDialog)object).f) != null) {
            object = ((EditNameDialog)object).j;
            int n8 = ((String)object).length();
            editText.setSelection(n8);
        }
    }

    public int Y() {
        return R$layout.dialog_edit_nickname_layout;
    }

    public void Z(View object) {
        boolean bl;
        Intrinsics.h(object, "view");
        int n8 = R$id.ed_msg;
        Object object2 = (EditText)((View)object).findViewById(n8);
        this.f = object2;
        n8 = R$id.tv_left;
        object2 = (TextView)((View)object).findViewById(n8);
        this.g = object2;
        n8 = R$id.tv_right;
        object = (TextView)((View)object).findViewById(n8);
        this.h = object;
        object = this.g;
        if (object != null) {
            ((View)object).setOnClickListener(this);
        }
        if ((object = this.h) != null) {
            ((View)object).setOnClickListener(this);
        }
        if ((object = this.f) != null) {
            ((View)object).requestFocus();
        }
        if ((object = this.f) != null) {
            object2 = new EditNameDialog$b(this);
            ((TextView)object).addTextChangedListener((TextWatcher)object2);
        }
        if (!(bl = TextUtils.isEmpty((CharSequence)(object = this.j))) && (object = this.f) != null) {
            object2 = new a(this);
            long l8 = 200L;
            ((View)object).postDelayed((Runnable)object2, l8);
        }
        KeyboardUtils.h();
    }

    public boolean isCancelable() {
        return true;
    }

    public final void m0(Context context, EditNameDialog$a editNameDialog$a, String string2) {
        Intrinsics.h(context, "context");
        Intrinsics.h(editNameDialog$a, "listener");
        Intrinsics.h(string2, "text");
        this.i = editNameDialog$a;
        this.j = string2;
        this.c0(context, "");
    }

    public void onClick(View view) {
        int n8;
        Object object;
        int n9;
        if (view != null) {
            n9 = view.getId();
            object = n9;
        } else {
            n9 = 0;
            object = null;
        }
        int n10 = R$id.tv_left;
        if (object != null && (n8 = ((Integer)object).intValue()) == n10) {
            object = this.f;
            if (object != null && (object = ((EditText)object).getText()) != null) {
                object.clear();
            }
            KeyboardUtils.e(view);
            this.X();
        } else {
            n10 = R$id.tv_right;
            if (object != null && (n9 = ((Integer)object).intValue()) == n10) {
                this.k0(view);
            }
        }
    }

    public void onPause() {
        super.onPause();
    }

    public void onResume() {
        Object object;
        Context context = this.getContext();
        if (context != null && (object = this.getDialog()) != null && (object = ((Dialog)object).getWindow()) != null) {
            h h9 = oh.h.a;
            float f9 = 280.0f;
            int n8 = h9.a(context, f9);
            int n9 = -2;
            ((Window)object).setLayout(n8, n9);
        }
        super.onResume();
    }

    public void onStop() {
        super.onStop();
        Object object = this.g;
        Intrinsics.e(object);
        KeyboardUtils.e((View)object);
        object = this.getActivity();
        if (object != null) {
            KeyboardUtils.d((Activity)object);
        }
        if ((object = this.i) != null) {
            String string2 = "";
            object.onDialogConfirm(string2);
        }
    }
}

