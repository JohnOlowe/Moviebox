/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import com.transsion.transfer.impl.ClientViewModel;
import kotlin.jvm.functions.Function1;

public final class d
implements Function1 {
    public final /* synthetic */ Function1 a;

    public /* synthetic */ d(Function1 function1) {
        this.a = function1;
    }

    public final Object invoke(Object object) {
        Function1 function1 = this.a;
        object = (Exception)object;
        return ClientViewModel.f(function1, (Exception)object);
    }
}

