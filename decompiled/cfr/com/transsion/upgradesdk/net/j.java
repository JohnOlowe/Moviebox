/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.net;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import yv.f;

public final class j
extends Lambda
implements Function0 {
    public static final j a;

    static {
        j j8;
        a = j8 = new j();
    }

    public j() {
        super(0);
    }

    public final Object invoke() {
        Object object = f.o.a();
        boolean bl = ((f)object).d;
        object = bl ? "https://test-upgrade-api.palmplaystore.com/" : "https://app-manage-api.shalltry.com/";
        return object;
    }
}

