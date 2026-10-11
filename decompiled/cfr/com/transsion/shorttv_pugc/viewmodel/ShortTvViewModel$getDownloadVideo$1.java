/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.viewmodel;

import com.transsion.shorttv_pugc.viewmodel.ShortTvViewModel;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class ShortTvViewModel$getDownloadVideo$1
extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ShortTvViewModel this$0;

    ShortTvViewModel$getDownloadVideo$1(ShortTvViewModel shortTvViewModel, Continuation continuation) {
        this.this$0 = shortTvViewModel;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.w(null, this);
    }
}

