/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone.widget;

import android.text.Editable;
import android.text.TextWatcher;
import com.transsnet.login.phone.widget.LoginPwdEditText;

public final class LoginPwdEditText$a
implements TextWatcher {
    final /* synthetic */ LoginPwdEditText a;

    public LoginPwdEditText$a(LoginPwdEditText loginPwdEditText) {
        this.a = loginPwdEditText;
    }

    public void afterTextChanged(Editable charSequence) {
        LoginPwdEditText loginPwdEditText = this.a;
        charSequence = charSequence != null ? charSequence.toString() : null;
        LoginPwdEditText.access$autoCheckStatus(loginPwdEditText, (String)charSequence);
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

