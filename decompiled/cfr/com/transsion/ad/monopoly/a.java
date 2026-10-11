/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly;

import com.transsion.ad.monopoly.MonopolyAdManager;
import kotlin.jvm.functions.Function1;

public final class a
implements Function1 {
    public final /* synthetic */ Function1 a;

    public /* synthetic */ a(Function1 function1) {
        this.a = function1;
    }

    public final Object invoke(Object object) {
        Function1 function1 = this.a;
        boolean bl = (Boolean)object;
        return MonopolyAdManager.a(function1, bl);
    }
}

