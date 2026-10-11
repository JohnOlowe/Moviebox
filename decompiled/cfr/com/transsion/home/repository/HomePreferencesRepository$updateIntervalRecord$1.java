/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.repository;

import com.transsion.home.repository.HomePreferencesRepository;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class HomePreferencesRepository$updateIntervalRecord$1
extends ContinuationImpl {
    long J$0;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HomePreferencesRepository this$0;

    HomePreferencesRepository$updateIntervalRecord$1(HomePreferencesRepository homePreferencesRepository, Continuation continuation) {
        this.this$0 = homePreferencesRepository;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return HomePreferencesRepository.d(this.this$0, null, null, this);
    }
}

