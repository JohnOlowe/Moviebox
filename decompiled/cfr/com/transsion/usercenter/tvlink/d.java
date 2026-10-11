/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.tvlink;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.b0;
import androidx.lifecycle.t0;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.usercenter.tvlink.d$a;
import com.transsion.usercenter.tvlink.d$b;
import sm.f;
import sm.f$a;

public final class d
extends t0 {
    public static final d$a c;
    private final b0 a;
    private final LiveData b;

    static {
        d$a d$a;
        c = d$a = new d$a(null);
    }

    public d() {
        b0 b02;
        this.a = b02 = new b0();
        this.b = b02;
    }

    public final LiveData b() {
        return this.b;
    }

    public final void c() {
        b0 b02 = this.a;
        Object object = f.c;
        Object object2 = ((f$a)object).a();
        boolean bl = true;
        object2 = ((f)object2).c("sa_me_tv_download_url", bl);
        String string2 = null;
        object2 = object2 != null ? ((ConfigBean)object2).getValue() : null;
        String string3 = "";
        if (object2 == null) {
            object2 = string3;
        }
        object = ((f$a)object).a();
        String string4 = "sa_me_web_link_url";
        if ((object = ((f)object).c(string4, bl)) != null) {
            string2 = ((ConfigBean)object).getValue();
        }
        if (string2 != null) {
            string3 = string2;
        }
        d$b d$b = new d$b((String)object2, string3);
        b02.q(d$b);
    }
}

