/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.viewmodel;

import com.transsion.publish.viewmodel.LocationPlaceViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;

final class LocationPlaceViewModel$clearCache$1
extends SuspendLambda
implements Function2 {
    int label;
    final /* synthetic */ LocationPlaceViewModel this$0;

    LocationPlaceViewModel$clearCache$1(LocationPlaceViewModel locationPlaceViewModel, Continuation continuation) {
        this.this$0 = locationPlaceViewModel;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        LocationPlaceViewModel locationPlaceViewModel = this.this$0;
        object = new LocationPlaceViewModel$clearCache$1(locationPlaceViewModel, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocationPlaceViewModel$clearCache$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocationPlaceViewModel$clearCache$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 == 0) {
            ResultKt.b(object);
            object = LocationPlaceViewModel.f(this.this$0);
            this.label = n9;
            object = object.a(this);
            if (object != object2) return Unit.a;
            return object2;
        }
        if (n8 == n9) {
            ResultKt.b(object);
            return Unit.a;
        }
        object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        throw object;
    }
}

