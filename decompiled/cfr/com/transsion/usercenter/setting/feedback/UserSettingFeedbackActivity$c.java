/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.feedback;

import android.text.InputFilter;
import android.text.Spanned;
import com.transsion.usercenter.R$string;
import uh.b;
import uh.b$a;

public final class UserSettingFeedbackActivity$c
extends InputFilter.LengthFilter {
    UserSettingFeedbackActivity$c() {
        super(500);
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public CharSequence filter(CharSequence charSequence, int n8, int n9, Spanned spanned, int n10, int n11) {
        block11: {
            n8 = 0;
            b$a b$a = null;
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
                if (n9 <= n8) break block11;
            }
            catch (Exception exception) {
                return charSequence;
            }
            b$a = b.a;
            n9 = R$string.user_setting_feedback_max_len_tips;
            b$a.d(n9);
        }
        return charSequence;
    }
}

