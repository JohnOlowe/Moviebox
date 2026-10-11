/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.helper;

import android.location.Location;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationAvailability;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationResult;
import com.transsion.room.helper.LocationPlaceHelper;
import com.transsion.room.helper.LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$1$1;
import com.transsion.room.helper.LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$2$1;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.i;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a;
import lg.a$a;

public final class LocationPlaceHelper$startRealTimeUpdates$1
extends LocationCallback {
    final /* synthetic */ FusedLocationProviderClient a;
    final /* synthetic */ Function1 b;

    LocationPlaceHelper$startRealTimeUpdates$1(FusedLocationProviderClient fusedLocationProviderClient, Function1 function1) {
        this.a = fusedLocationProviderClient;
        this.b = function1;
    }

    public void onLocationAvailability(LocationAvailability object) {
        String string2 = "availability";
        Intrinsics.h(object, string2);
        boolean bl = ((LocationAvailability)object).isLocationAvailable();
        if (!bl) {
            object = lg.a.a;
            string2 = "Location services unavailable";
            boolean bl2 = true;
            String string3 = "LocationP";
            ((a$a)object).x(string3, string2, bl2);
        }
    }

    public void onLocationResult(LocationResult object) {
        block3: {
            Object object2;
            Function1 function1;
            Object object3;
            block2: {
                LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$1$1 locationPlaceHelper$startRealTimeUpdates$1$onLocationResult$1$1;
                object3 = "result";
                Intrinsics.h(object, (String)object3);
                object = ((LocationResult)object).getLastLocation();
                if (object == null) break block2;
                object3 = this.a;
                function1 = this.b;
                LocationPlaceHelper.j(0);
                LocationPlaceHelper.k(LocationPlaceHelper.a, (FusedLocationProviderClient)object3);
                double d9 = ((Location)object).getLatitude();
                double d10 = ((Location)object).getLongitude();
                object = lg.a.a;
                object3 = new StringBuilder();
                ((StringBuilder)object3).append("Location--update--------------1 success ");
                ((StringBuilder)object3).append(d9);
                ((StringBuilder)object3).append(", :");
                ((StringBuilder)object3).append(d10);
                object3 = ((StringBuilder)object3).toString();
                boolean bl = true;
                ((a$a)object).c("LocationP", (String)object3, bl);
                object = o0.a(y0.b());
                object2 = locationPlaceHelper$startRealTimeUpdates$1$onLocationResult$1$1;
                locationPlaceHelper$startRealTimeUpdates$1$onLocationResult$1$1 = new LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$1$1(d9, d10, function1, null);
                int n8 = 3;
                object = i.d((n0)object, null, null, locationPlaceHelper$startRealTimeUpdates$1$onLocationResult$1$1, n8, null);
                if (object != null) break block3;
            }
            object = this.b;
            object2 = o0.a(y0.c());
            object3 = null;
            LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$2$1 locationPlaceHelper$startRealTimeUpdates$1$onLocationResult$2$1 = new LocationPlaceHelper$startRealTimeUpdates$1$onLocationResult$2$1((Function1)object, null);
            int n9 = 3;
            function1 = null;
            i.d((n0)object2, null, null, locationPlaceHelper$startRealTimeUpdates$1$onLocationResult$2$1, n9, null);
        }
    }
}

