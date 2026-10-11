/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.kids;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import com.transsion.usercenter.kids.ParentVerificationDialog;

public final class ParentVerificationDialog$b
implements TextWatcher {
    final /* synthetic */ ParentVerificationDialog a;

    ParentVerificationDialog$b(ParentVerificationDialog parentVerificationDialog) {
        this.a = parentVerificationDialog;
    }

    public void afterTextChanged(Editable editable) {
        View view = ParentVerificationDialog.d0(this.a);
        if (view != null) {
            float f9;
            int n8;
            if (editable != null && (n8 = editable.length()) != 0) {
                n8 = 1065353216;
                f9 = 1.0f;
            } else {
                n8 = 0x3F000000;
                f9 = 0.5f;
            }
            view.setAlpha(f9);
        }
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

