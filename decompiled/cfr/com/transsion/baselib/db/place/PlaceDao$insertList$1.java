/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.place;

import com.transsion.baselib.db.place.PlaceDao$DefaultImpls;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class PlaceDao$insertList$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;

    PlaceDao$insertList$1(Continuation continuation) {
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return PlaceDao$DefaultImpls.a(null, null, this);
    }
}

