/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.helper;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import android.location.LocationManager;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest$a;
import androidx.fragment.app.Fragment;
import com.blankj.utilcode.util.Utils;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsRequest$Builder;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;
import com.transsion.room.helper.a;
import com.transsion.room.helper.b;
import com.transsion.room.helper.c;
import com.transsion.room.helper.d;
import f.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class e
implements aq.a {
    private final Fragment a;
    private Function1 b;
    private final androidx.activity.result.b c;

    public e(Fragment object) {
        Intrinsics.h(object, "fragment");
        this.a = object;
        k k8 = new k();
        a a9 = new a(this);
        object = ((Fragment)object).registerForActivityResult(k8, a9);
        Intrinsics.g(object, "registerForActivityResult(...)");
        this.c = object;
    }

    public static /* synthetic */ void c(Function1 function1, Object object) {
        e.i(function1, object);
    }

    public static /* synthetic */ void d(e e9, ActivityResult activityResult) {
        e.g(e9, activityResult);
    }

    public static /* synthetic */ void e(e e9, Exception exception) {
        e.j(e9, exception);
    }

    public static /* synthetic */ Unit f(Function1 function1, LocationSettingsResponse locationSettingsResponse) {
        return e.h(function1, locationSettingsResponse);
    }

    private static final void g(e e9, ActivityResult object) {
        Intrinsics.h(object, "result");
        Function1 function1 = e9.b;
        if (function1 != null) {
            int n8;
            int n9 = ((ActivityResult)object).getResultCode();
            if (n9 == (n8 = -1)) {
                n9 = 1;
            } else {
                n9 = 0;
                object = null;
            }
            object = n9 != 0;
            function1.invoke(object);
        }
        e9.b = null;
    }

    private static final Unit h(Function1 function1, LocationSettingsResponse object) {
        object = Boolean.TRUE;
        function1.invoke(object);
        return Unit.a;
    }

    private static final void i(Function1 function1, Object object) {
        function1.invoke(object);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    private static final void j(e object, Exception object2) {
        Object object3 = "exception";
        Intrinsics.h(object2, (String)object3);
        boolean bl = object2 instanceof ResolvableApiException;
        if (!bl) return;
        try {
            object2 = (ResolvableApiException)object2;
            object2 = ((ResolvableApiException)object2).getResolution();
            String string2 = "getResolution(...)";
            Intrinsics.g(object2, string2);
            object3 = new IntentSenderRequest$a((PendingIntent)object2);
            object2 = ((IntentSenderRequest$a)object3).a();
            object = ((e)object).c;
            ((androidx.activity.result.b)object).a(object2);
            return;
        }
        catch (Throwable throwable) {
            return;
        }
    }

    public void a(Function1 object) {
        Intrinsics.h(object, "callback");
        this.b = object;
        Object object2 = LocationRequest.create();
        int n8 = 100;
        ((LocationRequest)object2).setPriority(n8);
        Intrinsics.g(object2, "apply(...)");
        Object object3 = new LocationSettingsRequest$Builder();
        object2 = ((LocationSettingsRequest$Builder)object3).addLocationRequest((LocationRequest)object2);
        Intrinsics.g(object2, "addLocationRequest(...)");
        object3 = this.a.getActivity();
        if (object3 == null) {
            object2 = Boolean.FALSE;
            object.invoke(object2);
            return;
        }
        object3 = LocationServices.getSettingsClient((Activity)object3);
        Intrinsics.g(object3, "getSettingsClient(...)");
        object2 = ((LocationSettingsRequest$Builder)object2).build();
        object2 = object3.checkLocationSettings((LocationSettingsRequest)object2);
        Intrinsics.g(object2, "checkLocationSettings(...)");
        object3 = new b((Function1)object);
        object = new c((Function1)object3);
        ((Task)object2).addOnSuccessListener((OnSuccessListener)object);
        object = new d(this);
        ((Task)object2).addOnFailureListener((OnFailureListener)object);
    }

    public boolean b() {
        LocationManager locationManager = (LocationManager)((Context)Utils.a()).getSystemService("location");
        Intrinsics.e(locationManager);
        return locationManager.isProviderEnabled("gps");
    }
}

