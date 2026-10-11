/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.repository;

import com.transsion.home.repository.HomePreferencesRepository;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;

final class HomePreferencesRepository$submitPreferences$1
extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ HomePreferencesRepository this$0;

    HomePreferencesRepository$submitPreferences$1(HomePreferencesRepository homePreferencesRepository, Continuation continuation) {
        this.this$0 = homePreferencesRepository;
        super(continuation);
    }

    public final Object invokeSuspend(Object object) {
        int n8;
        this.result = object;
        this.label = n8 = this.label | -1 << -1;
        return this.this$0.m(null, null, this);
    }
}

