/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.text.Editable;
import android.text.TextWatcher;
import com.google.android.material.textfield.TextInputLayout;
import fw.a0;

public final class LabPwdDialog$b
implements TextWatcher {
    final /* synthetic */ a0 a;

    public LabPwdDialog$b(a0 a02) {
        this.a = a02;
    }

    public void afterTextChanged(Editable object) {
        int n8;
        object = this.a.d.getText();
        if (object == null || (n8 = object.length()) == 0) {
            object = this.a.e;
            ((TextInputLayout)object).setErrorEnabled(false);
        }
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

