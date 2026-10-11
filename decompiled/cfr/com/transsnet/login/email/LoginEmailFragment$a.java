/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.email;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import com.blankj.utilcode.util.u;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import zy.b;

public final class LoginEmailFragment$a
implements TextWatcher {
    final /* synthetic */ b a;

    public LoginEmailFragment$a(b b9) {
        this.a = b9;
    }

    public void afterTextChanged(Editable object) {
        int n8;
        boolean bl;
        Object object2;
        if (object == null || (object2 = object.toString()) == null) {
            object2 = "";
        }
        if (bl = u.b((CharSequence)object2)) {
            object2 = this.a.i;
            String string2 = "tvTips";
            Intrinsics.g(object2, string2);
            c.g((View)object2);
        }
        object2 = "btnClear";
        if (object != null && (n8 = object.length()) != 0) {
            object = this.a.b;
            Intrinsics.g(object, (String)object2);
            c.k((View)object);
        } else {
            object = this.a.b;
            Intrinsics.g(object, (String)object2);
            c.g((View)object);
        }
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

