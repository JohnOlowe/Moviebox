package com.transsion.room.helper;

import android.app.Activity;
import android.location.Address;
import android.location.Geocoder;
import android.location.Location;
import android.os.Looper;
import androidx.core.app.ActivityCompat;
import androidx.fragment.app.FragmentActivity;
import com.blankj.utilcode.util.Utils;
import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationCallback;
import com.google.android.gms.location.LocationRequest;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.model.Place;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.permissionx.guolindev.callback.PermissionDialogClickType;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$drawable;
import com.tn.lib.widget.R$string;
import com.transsion.baselib.report.launch.b;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.room.api.bean.LocationPlace;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.t1;
import kotlinx.coroutines.y0;
import lg.a;
import sm.f;
import ye.c;

/* compiled from: source */
public final class LocationPlaceHelper {

    /* renamed from: a  reason: collision with root package name */
    public static final LocationPlaceHelper f60465a = new LocationPlaceHelper();
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static PlacesClient f60466b;

    /* renamed from: c  reason: collision with root package name */
    private static LocationCallback f60467c;
    /* access modifiers changed from: private */

    /* renamed from: d  reason: collision with root package name */
    public static int f60468d;

    private LocationPlaceHelper() {
    }

    /* access modifiers changed from: private */
    public final void A(FusedLocationProviderClient fusedLocationProviderClient) {
        int i11 = f60468d;
        if (i11 >= 3) {
            a.f27369a.u("LocationP", "Location--update---- removeLocationUpdates, 超过上限3次，不再移除", true);
            return;
        }
        f60468d = i11 + 1;
        LocationCallback locationCallback = f60467c;
        if (locationCallback != null) {
            a.f27369a.u("LocationP", "Location--update---- removeLocationUpdates", true);
            fusedLocationProviderClient.removeLocationUpdates(locationCallback).addOnCompleteListener(new k(fusedLocationProviderClient));
        }
    }

    /* access modifiers changed from: private */
    public static final void B(FusedLocationProviderClient fusedLocationProviderClient, Task task) {
        Intrinsics.h(task, "task");
        if (task.isSuccessful()) {
            f60467c = null;
            a.C0299a.z(a.f27369a, "LocationP", "Location--update----成功移除监听", false, 4, (Object) null);
            return;
        }
        a.C0299a.l(a.f27369a, "LocationP", "Location--update----移除监听失败", false, 4, (Object) null);
        f60465a.A(fusedLocationProviderClient);
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x005c  */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0064  */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x0084  */
    /* JADX WARNING: Removed duplicated region for block: B:45:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x008c  */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x00ac  */
    /* JADX WARNING: Removed duplicated region for block: B:55:0x00b1  */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x00b4  */
    /* JADX WARNING: Removed duplicated region for block: B:64:0x00d4  */
    /* JADX WARNING: Removed duplicated region for block: B:65:0x00d9  */
    /* JADX WARNING: Removed duplicated region for block: B:67:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00fa  */
    /* JADX WARNING: Removed duplicated region for block: B:74:0x010c  */
    /* JADX WARNING: Removed duplicated region for block: B:77:0x013e  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.transsion.room.api.bean.LocationPlace l(double r21, double r23, android.location.Address r25) {
        /*
            r20 = this;
            r0 = r25
            r1 = 0
            if (r0 == 0) goto L_0x000a
            int r2 = r25.getMaxAddressLineIndex()
            goto L_0x000b
        L_0x000a:
            r2 = r1
        L_0x000b:
            r3 = 0
            if (r2 < 0) goto L_0x0017
            if (r0 == 0) goto L_0x0015
            java.lang.String r2 = r0.getAddressLine(r1)
            goto L_0x0019
        L_0x0015:
            r2 = r3
            goto L_0x0019
        L_0x0017:
            java.lang.String r2 = ""
        L_0x0019:
            r10 = 1
            if (r2 == 0) goto L_0x0025
            int r4 = r2.length()
            if (r4 != 0) goto L_0x0023
            goto L_0x0025
        L_0x0023:
            r4 = r1
            goto L_0x0026
        L_0x0025:
            r4 = r10
        L_0x0026:
            if (r4 == 0) goto L_0x0054
            if (r2 == 0) goto L_0x0046
            if (r0 == 0) goto L_0x0035
            java.lang.String r4 = r25.getCountryName()
            if (r4 != 0) goto L_0x0033
            goto L_0x0035
        L_0x0033:
            r5 = r4
            goto L_0x0038
        L_0x0035:
            java.lang.String r4 = "-"
            goto L_0x0033
        L_0x0038:
            r8 = 6
            r9 = 0
            r6 = 0
            r7 = 0
            r4 = r2
            int r4 = kotlin.text.StringsKt.o0(r4, r5, r6, r7, r8, r9)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            goto L_0x0047
        L_0x0046:
            r4 = r3
        L_0x0047:
            if (r4 == 0) goto L_0x004e
            int r4 = r4.intValue()
            goto L_0x004f
        L_0x004e:
            r4 = r1
        L_0x004f:
            r5 = 5
            if (r4 >= r5) goto L_0x0054
            r4 = r10
            goto L_0x0055
        L_0x0054:
            r4 = r1
        L_0x0055:
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            if (r0 == 0) goto L_0x0061
            java.lang.String r5 = r25.getLocality()
            goto L_0x0062
        L_0x0061:
            r5 = r3
        L_0x0062:
            if (r5 == 0) goto L_0x0082
            java.lang.String r5 = r25.getLocality()
            java.lang.String r6 = "getLocality(...)"
            kotlin.jvm.internal.Intrinsics.g(r5, r6)
            int r5 = r5.length()
            if (r5 <= 0) goto L_0x0075
            r5 = r10
            goto L_0x0076
        L_0x0075:
            r5 = r1
        L_0x0076:
            if (r5 == 0) goto L_0x0082
            java.lang.String r5 = r25.getLocality()
            kotlin.jvm.internal.Intrinsics.g(r5, r6)
            r11.add(r5)
        L_0x0082:
            if (r0 == 0) goto L_0x0089
            java.lang.String r5 = r25.getSubLocality()
            goto L_0x008a
        L_0x0089:
            r5 = r3
        L_0x008a:
            if (r5 == 0) goto L_0x00aa
            java.lang.String r5 = r25.getSubLocality()
            java.lang.String r6 = "getSubLocality(...)"
            kotlin.jvm.internal.Intrinsics.g(r5, r6)
            int r5 = r5.length()
            if (r5 <= 0) goto L_0x009d
            r5 = r10
            goto L_0x009e
        L_0x009d:
            r5 = r1
        L_0x009e:
            if (r5 == 0) goto L_0x00aa
            java.lang.String r5 = r25.getSubLocality()
            kotlin.jvm.internal.Intrinsics.g(r5, r6)
            r11.add(r5)
        L_0x00aa:
            if (r0 == 0) goto L_0x00b1
            java.lang.String r5 = r25.getThoroughfare()
            goto L_0x00b2
        L_0x00b1:
            r5 = r3
        L_0x00b2:
            if (r5 == 0) goto L_0x00d2
            java.lang.String r5 = r25.getThoroughfare()
            java.lang.String r6 = "getThoroughfare(...)"
            kotlin.jvm.internal.Intrinsics.g(r5, r6)
            int r5 = r5.length()
            if (r5 <= 0) goto L_0x00c5
            r5 = r10
            goto L_0x00c6
        L_0x00c5:
            r5 = r1
        L_0x00c6:
            if (r5 == 0) goto L_0x00d2
            java.lang.String r5 = r25.getThoroughfare()
            kotlin.jvm.internal.Intrinsics.g(r5, r6)
            r11.add(r5)
        L_0x00d2:
            if (r0 == 0) goto L_0x00d9
            java.lang.String r5 = r25.getFeatureName()
            goto L_0x00da
        L_0x00d9:
            r5 = r3
        L_0x00da:
            if (r5 == 0) goto L_0x00f8
            java.lang.String r5 = r25.getFeatureName()
            java.lang.String r6 = "getFeatureName(...)"
            kotlin.jvm.internal.Intrinsics.g(r5, r6)
            int r5 = r5.length()
            if (r5 <= 0) goto L_0x00ec
            r1 = r10
        L_0x00ec:
            if (r1 == 0) goto L_0x00f8
            java.lang.String r1 = r25.getFeatureName()
            kotlin.jvm.internal.Intrinsics.g(r1, r6)
            r11.add(r1)
        L_0x00f8:
            if (r4 == 0) goto L_0x010c
            r18 = 62
            r19 = 0
            java.lang.String r12 = " "
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            java.lang.String r1 = kotlin.collections.CollectionsKt.s0(r11, r12, r13, r14, r15, r16, r17, r18, r19)
            goto L_0x0121
        L_0x010c:
            java.util.List r1 = kotlin.collections.CollectionsKt.U(r11)
            r4 = r1
            java.lang.Iterable r4 = (java.lang.Iterable) r4
            r11 = 62
            r12 = 0
            java.lang.String r5 = " "
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            java.lang.String r1 = kotlin.collections.CollectionsKt.s0(r4, r5, r6, r7, r8, r9, r10, r11, r12)
        L_0x0121:
            com.transsion.room.api.bean.LocationPlace r11 = new com.transsion.room.api.bean.LocationPlace
            r9 = 15
            r10 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r4 = r11
            r4.<init>(r5, r6, r7, r8, r9, r10)
            r11.setName(r1)
            java.lang.String r1 = "<1m"
            r11.setDistance(r1)
            r11.setAddress(r2)
            r11.setLocationAddress(r0)
            if (r0 == 0) goto L_0x0142
            java.lang.String r3 = r25.getCountryCode()
        L_0x0142:
            r11.setCountryCode(r3)
            java.lang.Double r0 = java.lang.Double.valueOf(r21)
            r11.setLat(r0)
            java.lang.Double r0 = java.lang.Double.valueOf(r23)
            r11.setLon(r0)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.helper.LocationPlaceHelper.l(double, double, android.location.Address):com.transsion.room.api.bean.LocationPlace");
    }

    /* access modifiers changed from: private */
    public final Address m(double d11, double d12) {
        try {
            List<Address> fromLocation = new Geocoder(Utils.a(), Locale.getDefault()).getFromLocation(d11, d12, 1);
            Collection collection = fromLocation;
            if (collection == null) {
                return null;
            }
            if (collection.isEmpty()) {
                return null;
            }
            return fromLocation.get(0);
        } catch (Throwable th2) {
            a.C0299a aVar = a.f27369a;
            a.C0299a.l(aVar, "LocationP", "Location-------------- ll2address error:" + th2, false, 4, (Object) null);
            return null;
        }
    }

    /* access modifiers changed from: private */
    public static final void o(FusedLocationProviderClient fusedLocationProviderClient, Function1 function1, Task task) {
        FusedLocationProviderClient fusedLocationProviderClient2 = fusedLocationProviderClient;
        Function1 function12 = function1;
        Intrinsics.h(task, "task");
        if (task.isSuccessful()) {
            Location location = (Location) task.getResult();
            if (location != null) {
                double latitude = location.getLatitude();
                double longitude = location.getLongitude();
                a.C0299a aVar = a.f27369a;
                aVar.c("LocationP", "Location--------------1 success " + longitude + ", :" + latitude, true);
                t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new LocationPlaceHelper$getCurrentLocation$2$1(latitude, longitude, function1, (Continuation<? super LocationPlaceHelper$getCurrentLocation$2$1>) null), 3, (Object) null);
                return;
            }
            a.f27369a.i("LocationP", "Location-------------- fail: location null---do update", true);
            f60465a.y(fusedLocationProviderClient2, function12);
            return;
        }
        a.C0299a aVar2 = a.f27369a;
        Exception exception = task.getException();
        aVar2.i("LocationP", "Location-------------- fail: " + exception + ", do update", true);
        f60465a.y(fusedLocationProviderClient2, function12);
    }

    private final void q(double d11, double d12, Function1 function1) {
        Function1 function12 = function1;
        String r11 = r();
        if (r11 == null || r11.length() == 0) {
            a.C0299a.f(a.f27369a, "LocationP", "getNearbyPlaces apiKey isNullOrEmpty", false, 4, (Object) null);
            function12.invoke((Object) null);
            return;
        }
        if (!Places.isInitialized()) {
            a.C0299a.r(a.f27369a, "LocationP", new String[]{"getNearbyPlaces initialize place"}, false, 4, (Object) null);
            Places.initialize(Utils.a(), r11);
        }
        if (f60466b == null) {
            f60466b = Places.createClient(Utils.a());
        }
        LatLng latLng = new LatLng(d11, d12);
        t1 unused = k.d(o0.a(y0.c()), (CoroutineContext) null, (CoroutineStart) null, new LocationPlaceHelper$getNearbyPlacesWithDetailApi$1(function12, FindCurrentPlaceRequest.newInstance(CollectionsKt.o(Place.Field.NAME, Place.Field.ADDRESS, Place.Field.LAT_LNG)), latLng, (Continuation<? super LocationPlaceHelper$getNearbyPlacesWithDetailApi$1>) null), 3, (Object) null);
    }

    private final String r() {
        String str;
        String str2;
        ConfigBean c11 = f.f2508c.a().c("sa_lo_place_key", true);
        if (c11 != null) {
            str = c11.getValue();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0 || (str2 = str.toString()) == null) {
            return null;
        }
        return str2;
    }

    private final int s() {
        String str;
        Integer v11;
        ConfigBean c11 = f.f2508c.a().c("sa_lo_place_api", true);
        if (c11 != null) {
            str = c11.getValue();
        } else {
            str = null;
        }
        if (str == null || str.length() == 0 || (v11 = StringsKt.v(str)) == null) {
            return 1;
        }
        return v11.intValue();
    }

    /* access modifiers changed from: private */
    public static final void u(boolean z10, cf.f fVar, List list, boolean z11, boolean z12) {
        cf.f fVar2 = fVar;
        List list2 = list;
        Intrinsics.h(fVar2, "scope");
        Intrinsics.h(list2, "deniedList");
        if (!z11) {
            a.C0299a.f(a.f27369a, "LocationP", "location 请求权限之后，", false, 4, (Object) null);
        } else if (!z12) {
            a.C0299a.f(a.f27369a, "LocationP", "直接请求权限", false, 4, (Object) null);
            fVar.b(list);
        } else if (z10) {
            a.C0299a.f(a.f27369a, "LocationP", "请求权限，需要跳到设置页，先展示提示弹窗", false, 4, (Object) null);
            fVar2.c(list2, new bf.a((String) null, Utils.a().getString(R$string.location_permission_dialog_tips), Utils.a().getString(R$string.Enable), Integer.valueOf(R$drawable.ic_location_permission_tips), Integer.valueOf(R$color.white_20), 1, (DefaultConstructorMarker) null));
        } else {
            fVar.a(list);
        }
    }

    /* access modifiers changed from: private */
    public static final void w(FragmentActivity fragmentActivity, Function1 function1, boolean z10, List list, List list2) {
        Intrinsics.h(list, "grantedList");
        Intrinsics.h(list2, "deniedList");
        if (z10 && list.size() == 1 && !ActivityCompat.j(fragmentActivity, (String) list.get(0))) {
            c.f50041a.d().putBoolean((String) list.get(0), false);
        }
        a.C0299a aVar = a.f27369a;
        a.C0299a.f(aVar, "LocationP", "location 请求权限结果:" + z10, false, 4, (Object) null);
        function1.invoke(Boolean.valueOf(z10));
    }

    private final void x(Double d11, Double d12, Function1 function1) {
        if (d11 == null || d12 == null) {
            function1.invoke((Object) null);
            return;
        }
        String r11 = r();
        if (r11 == null || r11.length() == 0) {
            function1.invoke((Object) null);
            return;
        }
        t1 unused = k.d(o0.a(y0.b()), (CoroutineContext) null, (CoroutineStart) null, new LocationPlaceHelper$searchNearbyPlaces$1(d11 + "," + d12, 20000, r11, d11, d12, function1, (Continuation<? super LocationPlaceHelper$searchNearbyPlaces$1>) null), 3, (Object) null);
    }

    private final void y(FusedLocationProviderClient fusedLocationProviderClient, Function1 function1) {
        LocationRequest build = new LocationRequest.Builder(100, 10000).setWaitForAccurateLocation(true).setMinUpdateIntervalMillis(5000).build();
        Intrinsics.g(build, "build(...)");
        LocationPlaceHelper$startRealTimeUpdates$1 locationPlaceHelper$startRealTimeUpdates$1 = new LocationPlaceHelper$startRealTimeUpdates$1(fusedLocationProviderClient, function1);
        f60467c = locationPlaceHelper$startRealTimeUpdates$1;
        Intrinsics.f(locationPlaceHelper$startRealTimeUpdates$1, "null cannot be cast to non-null type com.google.android.gms.location.LocationCallback");
        fusedLocationProviderClient.requestLocationUpdates(build, (LocationCallback) locationPlaceHelper$startRealTimeUpdates$1, Looper.getMainLooper()).addOnFailureListener(new j());
    }

    /* access modifiers changed from: private */
    public static final void z(Exception exc) {
        Intrinsics.h(exc, "e");
        a.C0299a aVar = a.f27369a;
        String message = exc.getMessage();
        a.C0299a.l(aVar, "LocationP", "Updates request failed: " + message, false, 4, (Object) null);
    }

    public final void n(FragmentActivity fragmentActivity, Function1 function1) {
        Double s11;
        FragmentActivity fragmentActivity2 = fragmentActivity;
        Function1 function12 = function1;
        Intrinsics.h(fragmentActivity2, "activity");
        Intrinsics.h(function12, "callback");
        a.C0299a aVar = a.f27369a;
        a.C0299a.f(aVar, "LocationP", "Location-------------- start getCurrentLocation", false, 4, (Object) null);
        String string = b.f1681a.b().getString("key_lo_mock_test_lab_lat", "");
        if (!(string == null || string.length() == 0 || !StringsKt.c0(string, "|", false, 2, (Object) null))) {
            try {
                Result.Companion companion = Result.Companion;
                List S0 = StringsKt.S0(string, new String[]{"|"}, false, 0, 6, (Object) null);
                Double s12 = StringsKt.s((String) S0.get(0));
                if (s12 == null || (s11 = StringsKt.s((String) S0.get(1))) == null) {
                    Result.m1constructorimpl(Unit.f74408a);
                } else {
                    String str = (String) S0.get(2);
                    String str2 = (String) S0.get(3);
                    LocationPlace locationPlace = new LocationPlace((String) null, (String) null, (Double) null, (Double) null, 15, (DefaultConstructorMarker) null);
                    locationPlace.setName(str);
                    locationPlace.setDistance("<1m");
                    locationPlace.setAddress(str2);
                    locationPlace.setLat(s12);
                    locationPlace.setLon(s11);
                    aVar.c("LocationP", "Location-------------- mock 的定位数据 name:" + str + ",address:" + str2 + ".不使用实际定位,需要真实定位请求清楚mock数据", true);
                    function12.invoke(locationPlace);
                    return;
                }
            } catch (Throwable th2) {
                Result.Companion companion2 = Result.Companion;
                Result.m1constructorimpl(ResultKt.a(th2));
            }
        }
        FusedLocationProviderClient fusedLocationProviderClient = LocationServices.getFusedLocationProviderClient((Activity) fragmentActivity);
        Intrinsics.g(fusedLocationProviderClient, "getFusedLocationProviderClient(...)");
        fusedLocationProviderClient.getLastLocation().addOnCompleteListener((Activity) fragmentActivity2, new f(fusedLocationProviderClient, function12));
    }

    public final void p(double d11, double d12, Function1 function1) {
        Intrinsics.h(function1, "callback");
        int s11 = s();
        if (s11 == 0) {
            a.f27369a.c("LocationP", "place api use detail", true);
            q(d11, d12, function1);
        } else if (s11 != 1) {
            a.C0299a aVar = a.f27369a;
            aVar.c("LocationP", "place api ,null " + s11, true);
            function1.invoke((Object) null);
        } else {
            a.f27369a.c("LocationP", "place api use search", true);
            x(Double.valueOf(d11), Double.valueOf(d12), function1);
        }
    }

    public final void t(FragmentActivity fragmentActivity, boolean z10, Function1 function1) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(function1, "callback");
        c.f50041a.e(fragmentActivity).b("android.permission.ACCESS_FINE_LOCATION").b().c(new g(z10)).d(new h()).a(new i(fragmentActivity, function1));
    }

    /* access modifiers changed from: private */
    public static final void v(BaseDialog baseDialog, Boolean bool, PermissionDialogClickType permissionDialogClickType) {
    }
}
