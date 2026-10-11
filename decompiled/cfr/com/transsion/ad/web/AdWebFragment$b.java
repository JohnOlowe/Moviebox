/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.web;

import com.transsion.ad.MBAd;
import com.transsion.ad.MBAd$a;
import gm.f;
import kotlin.jvm.internal.Intrinsics;

public final class AdWebFragment$b
implements f {
    AdWebFragment$b() {
    }

    public void a(String string2) {
        Intrinsics.h(string2, "url");
        Object object = MBAd.a.c();
        if (object != null && (object = ((MBAd$a)object).e()) != null) {
            object.a(string2, null);
        }
    }
}

