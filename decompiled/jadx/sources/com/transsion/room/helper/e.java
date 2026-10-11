package com.transsion.room.helper;

import android.app.Activity;
import android.app.PendingIntent;
import android.location.LocationManager;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.IntentSenderRequest;
import androidx.activity.result.b;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import aq.a;
import com.alibaba.sdk.android.oss.common.RequestParameters;
import com.blankj.utilcode.util.Utils;
import com.google.android.gms.common.api.ResolvableApiException;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.location.LocationSettingsRequest;
import com.google.android.gms.location.LocationSettingsResponse;
import com.google.android.gms.location.SettingsClient;
import com.google.android.gms.tasks.Task;
import f.k;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class e implements a {

    /* renamed from: a  reason: collision with root package name */
    private final Fragment f60477a;

    /* renamed from: b  reason: collision with root package name */
    private Function1 f60478b;

    /* renamed from: c  reason: collision with root package name */
    private final b f60479c;

    public e(Fragment fragment) {
        Intrinsics.h(fragment, "fragment");
        this.f60477a = fragment;
        b registerForActivityResult = fragment.registerForActivityResult(new k(), new a(this));
        Intrinsics.g(registerForActivityResult, "registerForActivityResult(...)");
        this.f60479c = registerForActivityResult;
    }

    /* access modifiers changed from: private */
    public static final void g(e eVar, ActivityResult activityResult) {
        boolean z10;
        Intrinsics.h(activityResult, "result");
        Function1 function1 = eVar.f60478b;
        if (function1 != null) {
            if (activityResult.getResultCode() == -1) {
                z10 = true;
            } else {
                z10 = false;
            }
            function1.invoke(Boolean.valueOf(z10));
        }
        eVar.f60478b = null;
    }

    /* access modifiers changed from: private */
    public static final Unit h(Function1 function1, LocationSettingsResponse locationSettingsResponse) {
        function1.invoke(Boolean.TRUE);
        return Unit.f74408a;
    }

    /* access modifiers changed from: private */
    public static final void i(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* access modifiers changed from: private */
    public static final void j(e eVar, Exception exc) {
        Intrinsics.h(exc, "exception");
        if (exc instanceof ResolvableApiException) {
            try {
                PendingIntent resolution = ((ResolvableApiException) exc).getResolution();
                Intrinsics.g(resolution, "getResolution(...)");
                eVar.f60479c.a(new IntentSenderRequest.a(resolution).a());
            } catch (Throwable unused) {
            }
        }
    }

    public void a(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.f60478b = function1;
        LocationRequest create = LocationRequest.create();
        create.setPriority(100);
        Intrinsics.g(create, "apply(...)");
        LocationSettingsRequest.Builder addLocationRequest = new LocationSettingsRequest.Builder().addLocationRequest(create);
        Intrinsics.g(addLocationRequest, "addLocationRequest(...)");
        FragmentActivity activity = this.f60477a.getActivity();
        if (activity == null) {
            function1.invoke(Boolean.FALSE);
            return;
        }
        SettingsClient settingsClient = LocationServices.getSettingsClient((Activity) activity);
        Intrinsics.g(settingsClient, "getSettingsClient(...)");
        Task<LocationSettingsResponse> checkLocationSettings = settingsClient.checkLocationSettings(addLocationRequest.build());
        Intrinsics.g(checkLocationSettings, "checkLocationSettings(...)");
        checkLocationSettings.addOnSuccessListener(new c(new b(function1)));
        checkLocationSettings.addOnFailureListener(new d(this));
    }

    public boolean b() {
        LocationManager locationManager = (LocationManager) Utils.a().getSystemService(RequestParameters.SUBRESOURCE_LOCATION);
        Intrinsics.e(locationManager);
        return locationManager.isProviderEnabled("gps");
    }
}
