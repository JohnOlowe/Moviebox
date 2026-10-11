/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.strategy;

import com.transsion.payment.lib.strategy.GoogleStrategy;
import kotlin.jvm.functions.Function0;

public final class c
implements Function0 {
    public final /* synthetic */ GoogleStrategy a;

    public /* synthetic */ c(GoogleStrategy googleStrategy) {
        this.a = googleStrategy;
    }

    public final Object invoke() {
        return GoogleStrategy.g(this.a);
    }
}

