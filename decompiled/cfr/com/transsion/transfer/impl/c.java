/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import com.transsion.transfer.impl.ClientViewModel;
import kotlin.jvm.functions.Function2;

public final class c
implements Function2 {
    public final /* synthetic */ ClientViewModel a;
    public final /* synthetic */ Function2 b;

    public /* synthetic */ c(ClientViewModel clientViewModel, Function2 function2) {
        this.a = clientViewModel;
        this.b = function2;
    }

    public final Object invoke(Object object, Object object2) {
        ClientViewModel clientViewModel = this.a;
        Function2 function2 = this.b;
        boolean bl = (Boolean)object;
        object2 = (String)object2;
        return ClientViewModel.d(clientViewModel, function2, bl, (String)object2);
    }
}

