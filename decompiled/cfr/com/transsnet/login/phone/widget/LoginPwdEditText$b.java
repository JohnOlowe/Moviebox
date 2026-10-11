/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone.widget;

import android.text.InputFilter;
import android.text.Spanned;
import com.transsnet.login.phone.widget.LoginPwdEditText;
import kotlin.jvm.internal.Ref$IntRef;

public final class LoginPwdEditText$b
extends InputFilter.LengthFilter {
    final /* synthetic */ LoginPwdEditText a;

    LoginPwdEditText$b(Ref$IntRef ref$IntRef, LoginPwdEditText loginPwdEditText) {
        this.a = loginPwdEditText;
        int n8 = ref$IntRef.element;
        super(n8);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public CharSequence filter(CharSequence charSequence, int n8, int n9, Spanned spanned, int n10, int n11) {
        block10: {
            n8 = 0;
            LoginPwdEditText loginPwdEditText = null;
            if (charSequence != null) {
                n9 = charSequence.length();
            } else {
                n9 = 0;
            }
            if (spanned != null) {
                n8 = spanned.length();
            }
            n9 += n8;
            try {
                n8 = this.getMax();
                if (n9 <= n8) break block10;
            }
            catch (Exception exception) {
                return charSequence;
            }
            loginPwdEditText = this.a;
            LoginPwdEditText.access$outOfLengthLimit(loginPwdEditText);
        }
        return charSequence;
    }
}

