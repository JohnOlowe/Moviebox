/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import android.text.Editable;
import android.text.TextWatcher;
import com.transsnet.login.phone.LoginPhoneCodeActivity;

public final class LoginPhoneCodeActivity$a
implements TextWatcher {
    final /* synthetic */ LoginPhoneCodeActivity a;

    public LoginPhoneCodeActivity$a(LoginPhoneCodeActivity loginPhoneCodeActivity) {
        this.a = loginPhoneCodeActivity;
    }

    public void afterTextChanged(Editable editable) {
        LoginPhoneCodeActivity.p0(this.a);
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

