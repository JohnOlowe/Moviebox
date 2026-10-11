/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory.developer;

import android.text.Editable;
import android.text.TextWatcher;
import com.google.android.material.textfield.TextInputLayout;
import fw.q;

public final class AdDeveloperDialog$a
implements TextWatcher {
    final /* synthetic */ q a;

    public AdDeveloperDialog$a(q q8) {
        this.a = q8;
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

