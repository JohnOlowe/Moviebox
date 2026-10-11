/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.phone;

import android.view.View;
import com.transsnet.login.phone.LoginPhoneFragment;
import zy.j;

public final class u
implements View.OnClickListener {
    public final /* synthetic */ j a;
    public final /* synthetic */ LoginPhoneFragment b;

    public /* synthetic */ u(j j8, LoginPhoneFragment loginPhoneFragment) {
        this.a = j8;
        this.b = loginPhoneFragment;
    }

    public final void onClick(View view) {
        j j8 = this.a;
        LoginPhoneFragment loginPhoneFragment = this.b;
        LoginPhoneFragment.g0(j8, loginPhoneFragment, view);
    }
}

