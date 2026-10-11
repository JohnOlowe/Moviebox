/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.email;

import android.os.SystemClock;
import androidx.lifecycle.b0;
import com.tencent.mmkv.MMKV;
import com.transsnet.login.email.c0;
import sg.a;
import uh.b;
import uh.b$a;
import vy.f;

public final class c0$f
extends a {
    final /* synthetic */ c0 d;
    final /* synthetic */ String e;

    c0$f(c0 c02, String string2) {
        this.d = c02;
        this.e = string2;
    }

    public void a(String object, String string2) {
        if (string2 != null) {
            object = uh.b.a;
            ((b$a)object).e(string2);
        }
        c0.d(this.d).q(null);
    }

    public void e(String object) {
        super.c(object);
        object = f.a.b();
        String string2 = this.e;
        long l8 = SystemClock.elapsedRealtime();
        ((MMKV)object).putLong(string2, l8);
        object = c0.d(this.d);
        string2 = this.e;
        ((b0)object).q(string2);
    }
}

