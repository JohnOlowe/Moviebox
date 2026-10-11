/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.infra.gateway.core.utils;

import com.transsion.infra.gateway.core.utils.ObjectLogUtils;
import com.transsion.infra.gateway.core.utils.ObjectLogUtils$a;

public class c {
    public static ObjectLogUtils a;

    static {
        ObjectLogUtils$a objectLogUtils$a = new ObjectLogUtils$a();
        a = objectLogUtils$a.o("gateway_core").q(false).p(false).n(false).m();
    }
}

