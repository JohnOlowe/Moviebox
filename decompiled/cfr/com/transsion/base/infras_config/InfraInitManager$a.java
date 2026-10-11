/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.base.infras_config;

import kotlin.jvm.internal.Intrinsics;
import lz.d;

final class InfraInitManager$a
implements d {
    public static final InfraInitManager$a a;

    static {
        InfraInitManager$a infraInitManager$a;
        a = infraInitManager$a = new InfraInitManager$a();
    }

    InfraInitManager$a() {
    }

    public final boolean b(Integer n8, Throwable throwable) {
        Intrinsics.h(n8, "count");
        String string2 = "<unused var>";
        Intrinsics.h(throwable, string2);
        boolean bl = n8.intValue();
        boolean bl2 = true;
        if (bl > bl2) {
            bl2 = false;
            throwable = null;
        }
        return bl2;
    }
}

