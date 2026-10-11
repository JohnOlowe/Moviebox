/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile;

import androidx.lifecycle.b0;
import com.transsion.usercenter.profile.bean.ProfileNewMessage;
import com.transsion.usercenter.profile.f;
import sg.a;

public final class f$b
extends a {
    final /* synthetic */ f d;

    f$b(f f9) {
        this.d = f9;
    }

    public void a(String object, String object2) {
        f.c(false);
        this.d.g().n(null);
        object2 = this.d.h();
        object = 0;
        ((b0)object2).q(object);
    }

    public void e(ProfileNewMessage object) {
        int n8 = 0;
        Integer n9 = null;
        f.c(false);
        b0 b02 = this.d.g();
        b02.n(object);
        if (object != null) {
            n8 = ((ProfileNewMessage)object).getSystemCnt();
            int n10 = ((ProfileNewMessage)object).getInteractiveCnt();
            n8 += n10;
        }
        object = this.d.h();
        n9 = n8;
        ((b0)object).q(n9);
    }
}

