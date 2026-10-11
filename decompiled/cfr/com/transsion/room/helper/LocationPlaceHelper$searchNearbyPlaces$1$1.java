/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.helper;

import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class LocationPlaceHelper$searchNearbyPlaces$1$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ List $list;
    int label;

    LocationPlaceHelper$searchNearbyPlaces$1$1(Function1 function1, List list2, Continuation continuation) {
        this.$callback = function1;
        this.$list = list2;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function1 function1 = this.$callback;
        List list2 = this.$list;
        object = new LocationPlaceHelper$searchNearbyPlaces$1$1(function1, list2, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocationPlaceHelper$searchNearbyPlaces$1$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocationPlaceHelper$searchNearbyPlaces$1$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        IntrinsicsKt.f();
        int n8 = this.label;
        if (n8 == 0) {
            ResultKt.b(object);
            object = this.$callback;
            List list2 = this.$list;
            object.invoke(list2);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

