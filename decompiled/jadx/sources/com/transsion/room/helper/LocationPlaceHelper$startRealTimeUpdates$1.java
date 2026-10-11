package com.transsion.room.helper;

import android.location.Location;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;

/* compiled from: source */
public final class LocationPlaceHelper$startRealTimeUpdates$1 extends LocationCallback {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ FusedLocationProviderClient f60471a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ Function1 f60472b;

    LocationPlaceHelper$startRealTimeUpdates$1(FusedLocationProviderClient fusedLocationProviderClient, Function1 function1) {
        this.f60471a = fusedLocationProviderClient;
        this.f60472b = function1;
    }

    public void onLocationAvailability(LocationAvailability locationAvailability) {
        Intrinsics.h(locationAvailability, "availability");
        if (!locationAvailability.isLocationAvailable()) {
            a.f27369a.x("LocationP", "Location services unavailable", true);
        }
    }

    public void onLocationResult(LocationResult locationResult) {
        Intrinsics.h(locationResult, "result");
        Location lastLocation = locationResult.getLastLocation();
        if (lastLocation != null) {
            FusedLocationProviderClient fusedLocationProviderClient = this.f60471a;
            Function1 function1 = this.f60472b;
            LocationPlaceHelper.f60468d = 0;
            LocationPlaceHelper.f60465a.A(fusedLocationProviderClient);
            double latitude = lastLocation.getLatitude();
            double longitude = lastLocation.getLongitude();
            a.C0299a aVar = a.f27369a;
            aVar.c("LocationP", "Location--update--------------1 success " + latitude + ", :" + longitude, true);
            if (k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$1$1(latitude, longitude, function1, (Continuation<? super LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$1$1>) null), 3, (Object) null) != null) {
                return;
            }
        }
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$2$1(this.f60472b, (Continuation<? super LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$2$1>) null), 3, (Object) null);
    }
}
