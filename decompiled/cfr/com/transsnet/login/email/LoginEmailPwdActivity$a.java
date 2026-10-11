/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.email;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.KeyEvent;
import android.view.View;
import com.transsnet.login.email.LoginEmailPwdActivity;
import zy.c;

public final class LoginEmailPwdActivity$a
implements TextWatcher {
    final /* synthetic */ LoginEmailPwdActivity a;
    final /* synthetic */ c b;

    public LoginEmailPwdActivity$a(LoginEmailPwdActivity loginEmailPwdActivity, c c9) {
        this.a = loginEmailPwdActivity;
        this.b = c9;
    }

    public void afterTextChanged(Editable editable) {
        int n8;
        KeyEvent.Callback callback = this.a;
        boolean bl = LoginEmailPwdActivity.w0((LoginEmailPwdActivity)callback);
        if (bl) {
            callback = this.a;
            LoginEmailPwdActivity.x0((LoginEmailPwdActivity)callback);
        }
        callback = this.b.c;
        if (editable != null && (n8 = editable.length()) != 0) {
            n8 = 0;
            editable = null;
        } else {
            n8 = 8;
        }
        ((View)callback).setVisibility(n8);
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

