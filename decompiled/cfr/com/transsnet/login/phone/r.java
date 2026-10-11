/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import android.view.View;
import com.transsnet.login.phone.LoginPhoneFragment;
import zy.j;

public final class r
implements View.OnClickListener {
    public final /* synthetic */ LoginPhoneFragment a;
    public final /* synthetic */ j b;

    public /* synthetic */ r(LoginPhoneFragment loginPhoneFragment, j j8) {
        this.a = loginPhoneFragment;
        this.b = j8;
    }

    public final void onClick(View view) {
        LoginPhoneFragment loginPhoneFragment = this.a;
        j j8 = this.b;
        LoginPhoneFragment.b0(loginPhoneFragment, j8, view);
    }
}

