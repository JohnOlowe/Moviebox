/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.helper;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.transsion.room.helper.LocationPlaceHelper$getNearbyPlacesWithDetailApi$1$result$1;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class LocationPlaceHelper$getNearbyPlacesWithDetailApi$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ Function1 $callback;
    final /* synthetic */ LatLng $currentLatLng;
    final /* synthetic */ FindCurrentPlaceRequest $request;
    int label;

    LocationPlaceHelper$getNearbyPlacesWithDetailApi$1(Function1 function1, FindCurrentPlaceRequest findCurrentPlaceRequest, LatLng latLng, Continuation continuation) {
        this.$callback = function1;
        this.$request = findCurrentPlaceRequest;
        this.$currentLatLng = latLng;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        Function1 function1 = this.$callback;
        FindCurrentPlaceRequest findCurrentPlaceRequest = this.$request;
        LatLng latLng = this.$currentLatLng;
        object = new LocationPlaceHelper$getNearbyPlacesWithDetailApi$1(function1, findCurrentPlaceRequest, latLng, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocationPlaceHelper$getNearbyPlacesWithDetailApi$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocationPlaceHelper$getNearbyPlacesWithDetailApi$1)object).invokeSuspend(object2);
    }

    public final Object invokeSuspend(Object object) {
        Object object2;
        Object object3;
        block13: {
            object3 = IntrinsicsKt.f();
            int n8 = this.label;
            int n9 = 1;
            if (n8 != 0) {
                if (n8 == n9) {
                    ResultKt.b(object);
                    break block13;
                }
                object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                throw object;
            }
            ResultKt.b(object);
            FindCurrentPlaceRequest findCurrentPlaceRequest = this.$request;
            object2 = this.$currentLatLng;
            object = new LocationPlaceHelper$getNearbyPlacesWithDetailApi$1$result$1(findCurrentPlaceRequest, (LatLng)object2, null);
            this.label = n9;
            long l8 = 10000L;
            object = TimeoutKt.c(l8, (Function2)object, this);
            if (object != object3) break block13;
            return object3;
        }
        object = (List)object;
        object3 = this.$callback;
        try {
            object3.invoke(object);
        }
        catch (TimeoutCancellationException timeoutCancellationException) {
            a$a a$a = a.a;
            int n10 = 4;
            object2 = "LocationP";
            String string2 = "getNearbyPlaces request timed out";
            a$a.f(a$a, (String)object2, string2, false, n10, null);
            object = this.$callback;
            object.invoke(null);
        }
        return Unit.a;
    }
}

