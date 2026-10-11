/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.login.country;

import com.transsnet.login.country.SelectCountryViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class SelectCountryViewModel$initData$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ SelectCountryViewModel this$0;

    SelectCountryViewModel$initData$1(SelectCountryViewModel selectCountryViewModel, Continuation continuation) {
        this.this$0 = selectCountryViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        SelectCountryViewModel selectCountryViewModel = this.this$0;
        object = new SelectCountryViewModel$initData$1(selectCountryViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (SelectCountryViewModel$initData$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((SelectCountryViewModel$initData$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            SelectCountryViewModel.e(this.this$0);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

