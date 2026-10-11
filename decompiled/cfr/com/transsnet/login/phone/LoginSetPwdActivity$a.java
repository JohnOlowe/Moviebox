/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.appcompat.widget.AppCompatEditText;
import com.transsnet.login.phone.LoginSetPwdActivity;
import jg.c;
import kotlin.text.StringsKt;
import zy.k;

public final class LoginSetPwdActivity$a
implements TextWatcher {
    final /* synthetic */ LoginSetPwdActivity a;

    public LoginSetPwdActivity$a(LoginSetPwdActivity loginSetPwdActivity) {
        this.a = loginSetPwdActivity;
    }

    public void afterTextChanged(Editable object) {
        int n8;
        int n9;
        object = LoginSetPwdActivity.p0(this.a);
        if (object == null || (object = ((k)object).b) == null || (object = ((AppCompatEditText)object).getText()) == null || (object = object.toString()) == null || (object = ((Object)StringsKt.n1((CharSequence)object)).toString()) == null) {
            object = "";
        }
        if (((n9 = object.length()) == 0 || (n8 = ((String)object).length()) == (n9 = 8)) && (object = LoginSetPwdActivity.p0(this.a)) != null && (object = ((k)object).f) != null) {
            c.g((View)object);
        }
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

