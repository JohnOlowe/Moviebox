/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.edit.dialog;

import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import com.transsion.usercenter.R$drawable;
import com.transsion.usercenter.R$string;
import com.transsion.usercenter.edit.dialog.EditNameDialog;
import kotlin.jvm.internal.Intrinsics;
import uh.b;
import uh.b$a;

public final class EditNameDialog$b
implements TextWatcher {
    private CharSequence a;
    private int b;
    private int c;
    final /* synthetic */ EditNameDialog d;

    EditNameDialog$b(EditNameDialog editNameDialog) {
        this.d = editNameDialog;
    }

    public void afterTextChanged(Editable object) {
        int n8;
        Object object2;
        int n9 = TextUtils.isEmpty((CharSequence)object);
        if (n9 == 0 && (object == null || (n9 = object.length()) != 0)) {
            object2 = EditNameDialog.i0(this.d);
            if (object2 != null) {
                n8 = R$drawable.bg_btn_right_selector;
                ((View)object2).setBackgroundResource(n8);
            }
        } else {
            object2 = EditNameDialog.i0(this.d);
            if (object2 != null) {
                n8 = R$drawable.bg_selector_edit_btn;
                ((View)object2).setBackgroundResource(n8);
            }
        }
        object2 = EditNameDialog.g0(this.d);
        n8 = 0;
        Object object3 = null;
        if (object2 != null) {
            n9 = ((TextView)object2).getSelectionStart();
            object2 = n9;
        } else {
            n9 = 0;
            object2 = null;
        }
        Intrinsics.e(object2);
        this.b = n9 = ((Integer)object2).intValue();
        object2 = EditNameDialog.g0(this.d);
        if (object2 != null) {
            n9 = ((TextView)object2).getSelectionEnd();
            object2 = n9;
        } else {
            n9 = 0;
            object2 = null;
        }
        Intrinsics.e(object2);
        this.c = n9 = ((Integer)object2).intValue();
        object2 = this.a;
        if (object2 != null) {
            n9 = object2.length();
            object2 = n9;
        } else {
            n9 = 0;
            object2 = null;
        }
        Intrinsics.e(object2);
        n9 = (Integer)object2;
        EditNameDialog editNameDialog = this.d;
        int n10 = EditNameDialog.h0(editNameDialog);
        if (n9 >= n10) {
            object2 = this.d;
            n9 = EditNameDialog.f0((EditNameDialog)object2) ? 1 : 0;
            if (n9 != 0) {
                EditNameDialog.j0(this.d, false);
                return;
            }
            object2 = uh.b.a;
            n10 = R$string.profile_entre_limit;
            ((b$a)object2).d(n10);
            object2 = this.a;
            if (object2 != null) {
                n9 = object2.length();
                object3 = n9;
            }
            Intrinsics.e(object3);
            n9 = (Integer)object3;
            object3 = this.d;
            n8 = EditNameDialog.h0((EditNameDialog)object3);
            if (n9 > n8) {
                if (object != null) {
                    n9 = this.b + -1;
                    n8 = this.c;
                    object.delete(n9, n8);
                }
                n9 = this.c;
                object3 = EditNameDialog.g0(this.d);
                if (object3 != null) {
                    ((TextView)object3).setText((CharSequence)object);
                }
                if ((object = EditNameDialog.g0(this.d)) != null) {
                    ((EditText)object).setSelection(n9);
                }
            }
        } else {
            object = this.d;
            EditNameDialog.j0((EditNameDialog)object, false);
        }
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
        this.a = charSequence;
    }
}

