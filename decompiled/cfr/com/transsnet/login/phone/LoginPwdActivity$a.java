/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageButton;
import com.transsnet.login.phone.LoginPwdActivity;
import zy.g;

public final class LoginPwdActivity$a
implements TextWatcher {
    final /* synthetic */ LoginPwdActivity a;
    final /* synthetic */ g b;

    public LoginPwdActivity$a(LoginPwdActivity loginPwdActivity, g g9) {
        this.a = loginPwdActivity;
        this.b = g9;
    }

    public void afterTextChanged(Editable editable) {
        int n8;
        LoginPwdActivity.A0(this.a);
        LoginPwdActivity.B0(this.a);
        AppCompatImageButton appCompatImageButton = this.b.c;
        if (editable != null && (n8 = editable.length()) != 0) {
            n8 = 0;
            editable = null;
        } else {
            n8 = 8;
        }
        ((View)appCompatImageButton).setVisibility(n8);
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

