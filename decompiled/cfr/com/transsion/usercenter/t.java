/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter;

import android.text.InputFilter;
import android.text.Spanned;
import com.transsion.usercenter.t$a;
import kotlin.jvm.internal.Intrinsics;

public final class t
implements InputFilter {
    private final int a;
    private t$a b;

    public t(int n8) {
        this.a = n8;
    }

    public final void a(t$a t$a) {
        this.b = t$a;
    }

    public CharSequence filter(CharSequence object, int n8, int n9, Spanned charSequence, int n10, int n11) {
        Intrinsics.h(object, "source");
        String string2 = "dest";
        Intrinsics.h(charSequence, string2);
        int n12 = this.a;
        int n13 = charSequence.length();
        charSequence = "";
        if ((n12 -= (n13 -= (n11 -= n10))) <= 0) {
            object = this.b;
            if (object != null) {
                object.a();
            }
        } else if (n12 >= (n9 -= n8)) {
            n13 = 0;
            charSequence = null;
        } else {
            n9 = (n12 += n8) + -1;
            if ((n9 = (int)(Character.isHighSurrogate(object.charAt(n9)) ? 1 : 0)) != 0 && (n12 += -1) == n8) {
                return charSequence;
            }
            charSequence = object.subSequence(n8, n12);
        }
        return charSequence;
    }
}

