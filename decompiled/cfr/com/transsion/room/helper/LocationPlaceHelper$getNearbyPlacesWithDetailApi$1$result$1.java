/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.helper;

import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.transsion.room.helper.LocationPlaceHelper;
import com.transsion.room.helper.LocationPlaceHelper$getNearbyPlacesWithDetailApi$1$result$1$a;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.n0;
import lg.a;
import lg.a$a;

final class LocationPlaceHelper$getNearbyPlacesWithDetailApi$1$result$1
extends SuspendLambda
implements Function2 {
    final /* synthetic */ LatLng $currentLatLng;
    final /* synthetic */ FindCurrentPlaceRequest $request;
    Object L$0;
    Object L$1;
    int label;

    LocationPlaceHelper$getNearbyPlacesWithDetailApi$1$result$1(FindCurrentPlaceRequest findCurrentPlaceRequest, LatLng latLng, Continuation continuation) {
        this.$request = findCurrentPlaceRequest;
        this.$currentLatLng = latLng;
        super(2, continuation);
    }

    public final Continuation create(Object object, Continuation continuation) {
        FindCurrentPlaceRequest findCurrentPlaceRequest = this.$request;
        LatLng latLng = this.$currentLatLng;
        object = new LocationPlaceHelper$getNearbyPlacesWithDetailApi$1$result$1(findCurrentPlaceRequest, latLng, continuation);
        return object;
    }

    public final Object invoke(n0 object, Continuation object2) {
        object = (LocationPlaceHelper$getNearbyPlacesWithDetailApi$1$result$1)this.create(object, (Continuation)object2);
        object2 = Unit.a;
        return ((LocationPlaceHelper$getNearbyPlacesWithDetailApi$1$result$1)object).invokeSuspend(object2);
    }

    /*
     * Enabled aggressive block sorting
     */
    public final Object invokeSuspend(Object object) {
        Object object2 = IntrinsicsKt.f();
        int n8 = this.label;
        int n9 = 1;
        if (n8 != 0) {
            if (n8 == n9) {
                object2 = (LatLng)this.L$1;
                object2 = (FindCurrentPlaceRequest)this.L$0;
                ResultKt.b(object);
                return object;
            }
            object = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            throw object;
        }
        ResultKt.b(object);
        object = this.$request;
        Object object3 = this.$currentLatLng;
        this.L$0 = object;
        this.L$1 = object3;
        this.label = n9;
        Object object4 = IntrinsicsKt.c(this);
        SafeContinuation safeContinuation = new SafeContinuation((Continuation)object4);
        object4 = LocationPlaceHelper.i();
        object = object4 != null ? object4.findCurrentPlace((FindCurrentPlaceRequest)object) : null;
        object4 = a.a;
        int n10 = 4;
        String string2 = "LocationP";
        String string3 = "getNearbyPlaces --findCurrentPlace";
        a$a.f((a$a)object4, string2, string3, false, n10, null);
        if (object != null) {
            object4 = new LocationPlaceHelper$getNearbyPlacesWithDetailApi$1$result$1$a(safeContinuation, (LatLng)object3);
            ((Task)object).addOnCompleteListener((OnCompleteListener)object4);
        }
        if ((object = safeContinuation.a()) == (object3 = IntrinsicsKt.f())) {
            DebugProbesKt.c(this);
        }
        if (object != object2) return object;
        return object2;
    }
}

