/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.upgradesdk.net;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import yv.f;

public final class k
extends Lambda
implements Function0 {
    public static final k a;

    static {
        k k8;
        a = k8 = new k();
    }

    public k() {
        super(0);
    }

    public final Object invoke() {
        Object object = f.o.a();
        boolean bl = ((f)object).d;
        object = bl ? "https://test-cdn.palmplaystore.com/" : "https://cdn2.palmplaystore.com/";
        return object;
    }
}

