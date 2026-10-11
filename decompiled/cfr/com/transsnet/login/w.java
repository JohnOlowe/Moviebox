/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login;

import android.content.Context;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import androidx.appcompat.widget.AppCompatTextView;
import com.transsnet.login.R$string;
import com.transsnet.login.w$a;
import com.transsnet.login.w$b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class w {
    public static final w a;

    static {
        w w8;
        a = w8 = new w();
    }

    private w() {
    }

    public final void a(Context object, AppCompatTextView appCompatTextView) {
        Intrinsics.h(object, "context");
        Intrinsics.h(appCompatTextView, "tvPrivacy");
        int n8 = R$string.login_sign_up_privacy;
        String string2 = ((Context)object).getString(n8);
        CharSequence charSequence = "getString(...)";
        Intrinsics.g(string2, (String)charSequence);
        int n9 = R$string.login_privacy;
        String string3 = ((Context)object).getString(n9);
        Intrinsics.g(string3, (String)charSequence);
        int n10 = R$string.login_user_agreement;
        String string4 = ((Context)object).getString(n10);
        Intrinsics.g(string4, (String)charSequence);
        charSequence = new SpannableString(string2);
        w$a w$a = new w$a((Context)object);
        w$b w$b = new w$b((Context)object);
        int n11 = 0;
        object = null;
        boolean bl = true;
        int n12 = StringsKt.k0(string2, string3, 0, bl);
        n8 = StringsKt.k0(string2, string4, 0, bl);
        if (n12 < 0) {
            n12 = 0;
        }
        if (n8 >= 0) {
            n11 = n8;
        }
        n8 = string3.length() + n12;
        n9 = 33;
        ((SpannableString)charSequence).setSpan(w$a, n12, n8, n9);
        n8 = string4.length() + n11;
        ((SpannableString)charSequence).setSpan(w$b, n11, n8, n9);
        appCompatTextView.setText(charSequence);
        object = LinkMovementMethod.getInstance();
        appCompatTextView.setMovementMethod((MovementMethod)object);
    }
}

