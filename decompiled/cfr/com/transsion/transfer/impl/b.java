/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.impl;

import com.transsion.transfer.impl.ClientViewModel;
import java.util.List;
import kotlin.jvm.functions.Function2;

public final class b
implements Function2 {
    public final /* synthetic */ ClientViewModel a;

    public /* synthetic */ b(ClientViewModel clientViewModel) {
        this.a = clientViewModel;
    }

    public final Object invoke(Object object, Object object2) {
        ClientViewModel clientViewModel = this.a;
        object = (List)object;
        object2 = (Exception)object2;
        return ClientViewModel.c(clientViewModel, (List)object, (Exception)object2);
    }
}

