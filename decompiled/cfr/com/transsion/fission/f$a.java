/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.fission;

import androidx.lifecycle.b0;
import com.tn.lib.net.bean.BaseDto;
import com.transsion.fission.f;
import kotlin.jvm.internal.Intrinsics;
import sg.a;

public final class f$a
extends a {
    final /* synthetic */ f d;

    f$a(f f9) {
        this.d = f9;
    }

    public void a(String string2, String string3) {
        b0 b02 = f.c(this.d);
        String string4 = "";
        if (string3 == null) {
            string3 = string4;
        }
        if (string2 == null) {
            string2 = string4;
        }
        BaseDto baseDto = new BaseDto(string3, string2, null, string4);
        b02.q(baseDto);
    }

    public void d(BaseDto baseDto) {
        Intrinsics.h(baseDto, "baseDto");
        super.d(baseDto);
        f.c(this.d).q(baseDto);
    }
}

