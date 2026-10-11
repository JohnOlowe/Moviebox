/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.transsion.baseui.fragment.BaseFragment;
import com.transsnet.login.R$string;
import com.transsnet.login.phone.LoginPhoneFragment;
import jg.c;
import kotlin.jvm.internal.Intrinsics;
import zy.j;

public final class LoginPhoneFragment$a
implements TextWatcher {
    final /* synthetic */ j a;
    final /* synthetic */ LoginPhoneFragment b;

    public LoginPhoneFragment$a(j j8, LoginPhoneFragment loginPhoneFragment) {
        this.a = j8;
        this.b = loginPhoneFragment;
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public void afterTextChanged(Editable object) {
        Exception exception2;
        block6: {
            Object object2;
            int n8;
            block5: {
                block4: {
                    if (object != null && (n8 = object.length()) != 0) {
                        object = this.a.c;
                        boolean bl = false;
                        object2 = null;
                        ((View)object).setVisibility(0);
                    } else {
                        object = this.a.c;
                        int n9 = 8;
                        ((View)object).setVisibility(n9);
                    }
                    try {
                        object = this.b;
                        object = ((BaseFragment)object).getMViewBinding();
                        object = (j)object;
                        if (object == null || (object = ((j)object).j) == null) break block4;
                        object = ((AppCompatTextView)object).getText();
                        break block5;
                    }
                    catch (Exception exception2) {
                        break block6;
                    }
                }
                n8 = 0;
                object = null;
            }
            object2 = this.b;
            int n10 = R$string.login_phone_err;
            object2 = ((Fragment)object2).getString(n10);
            n8 = Intrinsics.c(object, object2) ? 1 : 0;
            if (n8 == 0) return;
            object = this.b;
            object = ((BaseFragment)object).getMViewBinding();
            if ((object = (j)object) == null) return;
            object = ((j)object).j;
            if (object == null) return;
            c.g((View)object);
            return;
        }
        exception2.printStackTrace();
    }

    public void beforeTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }

    public void onTextChanged(CharSequence charSequence, int n8, int n9, int n10) {
    }
}

