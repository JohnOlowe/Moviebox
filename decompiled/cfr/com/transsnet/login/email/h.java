/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.email;

import android.view.View;
import com.transsnet.login.email.LoginEmailFragment;
import zy.b;

public final class h
implements View.OnClickListener {
    public final /* synthetic */ b a;
    public final /* synthetic */ LoginEmailFragment b;

    public /* synthetic */ h(b b9, LoginEmailFragment loginEmailFragment) {
        this.a = b9;
        this.b = loginEmailFragment;
    }

    public final void onClick(View view) {
        b b9 = this.a;
        LoginEmailFragment loginEmailFragment = this.b;
        LoginEmailFragment.b0(b9, loginEmailFragment, view);
    }
}

