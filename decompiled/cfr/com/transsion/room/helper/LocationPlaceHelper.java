/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.helper;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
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
import com.google.android.gms.location.LocationRequest$Builder;
import com.google.android.gms.location.LocationServices;
import com.google.android.gms.maps.model.LatLng;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.OnFailureListener;
import com.google.android.gms.tasks.Task;
import com.google.android.libraries.places.api.Places;
import com.google.android.libraries.places.api.model.Place$Field;
import com.google.android.libraries.places.api.net.FindCurrentPlaceRequest;
import com.google.android.libraries.places.api.net.PlacesClient;
import com.permissionx.guolindev.callback.PermissionDialogClickType;
import com.tencent.mmkv.MMKV;
import com.tn.lib.widget.R$color;
import com.tn.lib.widget.R$drawable;
import com.tn.lib.widget.R$string;
import com.transsion.baseui.dialog.BaseDialog;
import com.transsion.mb.config.manager.ConfigBean;
import com.transsion.room.api.bean.LocationPlace;
import com.transsion.room.helper.LocationPlaceHelper$getCurrentLocation$2$1;
import com.transsion.room.helper.LocationPlaceHelper$getNearbyPlacesWithDetailApi$1;
import com.transsion.room.helper.LocationPlaceHelper$searchNearbyPlaces$1;
import com.transsion.room.helper.LocationPlaceHelper$startRealTimeUpdates$1;
import com.transsion.room.helper.f;
import com.transsion.room.helper.g;
import com.transsion.room.helper.h;
import com.transsion.room.helper.i;
import com.transsion.room.helper.j;
import com.transsion.room.helper.k;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.n0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.y0;
import lg.a$a;
import ye.a;
import ye.c;
import ze.b;

public final class LocationPlaceHelper {
    public static final LocationPlaceHelper a;
    private static PlacesClient b;
    private static LocationCallback c;
    private static int d;

    static {
        LocationPlaceHelper locationPlaceHelper;
        a = locationPlaceHelper = new LocationPlaceHelper();
    }

    private LocationPlaceHelper() {
    }

    private final void A(FusedLocationProviderClient fusedLocationProviderClient) {
        int n8 = d;
        int n9 = 3;
        String string2 = "LocationP";
        int n10 = 1;
        if (n8 >= n9) {
            lg.a.a.u(string2, "Location--update---- removeLocationUpdates, \u8d85\u8fc7\u4e0a\u96503\u6b21\uff0c\u4e0d\u518d\u79fb\u9664", n10 != 0);
            return;
        }
        d = n8 += n10;
        Object object = c;
        if (object != null) {
            Object object2 = lg.a.a;
            String string3 = "Location--update---- removeLocationUpdates";
            ((a$a)object2).u(string2, string3, n10 != 0);
            object = fusedLocationProviderClient.removeLocationUpdates((LocationCallback)object);
            object2 = new k(fusedLocationProviderClient);
            ((Task)object).addOnCompleteListener((OnCompleteListener)object2);
        }
    }

    private static final void B(FusedLocationProviderClient fusedLocationProviderClient, Task object) {
        Object object2 = "task";
        Intrinsics.h(object, (String)object2);
        boolean bl = ((Task)object).isSuccessful();
        if (bl) {
            fusedLocationProviderClient = null;
            c = null;
            object2 = lg.a.a;
            int n8 = 4;
            String string2 = "LocationP";
            String string3 = "Location--update----\u6210\u529f\u79fb\u9664\u76d1\u542c";
            a$a.z((a$a)object2, string2, string3, false, n8, null);
        } else {
            a$a a$a = lg.a.a;
            int n9 = 4;
            String string4 = "LocationP";
            String string5 = "Location--update----\u79fb\u9664\u76d1\u542c\u5931\u8d25";
            a$a.l(a$a, string4, string5, false, n9, null);
            object = a;
            super.A(fusedLocationProviderClient);
        }
    }

    public static /* synthetic */ void a(FragmentActivity fragmentActivity, Function1 function1, boolean bl, List list2, List list3) {
        LocationPlaceHelper.w(fragmentActivity, function1, bl, list2, list3);
    }

    public static /* synthetic */ void b(FusedLocationProviderClient fusedLocationProviderClient, Task task2) {
        LocationPlaceHelper.B(fusedLocationProviderClient, task2);
    }

    public static /* synthetic */ void c(FusedLocationProviderClient fusedLocationProviderClient, Function1 function1, Task task2) {
        LocationPlaceHelper.o(fusedLocationProviderClient, function1, task2);
    }

    public static /* synthetic */ void d(Exception exception) {
        LocationPlaceHelper.z(exception);
    }

    public static /* synthetic */ void e(BaseDialog baseDialog, Boolean bl, PermissionDialogClickType permissionDialogClickType) {
        LocationPlaceHelper.v(baseDialog, bl, permissionDialogClickType);
    }

    public static /* synthetic */ void f(boolean bl, cf.f f9, List list2, boolean bl2, boolean bl3) {
        LocationPlaceHelper.u(bl, f9, list2, bl2, bl3);
    }

    public static final /* synthetic */ LocationPlace g(LocationPlaceHelper locationPlaceHelper, double d9, double d10, Address address) {
        return locationPlaceHelper.l(d9, d10, address);
    }

    public static final /* synthetic */ Address h(LocationPlaceHelper locationPlaceHelper, double d9, double d10) {
        return locationPlaceHelper.m(d9, d10);
    }

    public static final /* synthetic */ PlacesClient i() {
        return b;
    }

    public static final /* synthetic */ void j(int n8) {
        d = n8;
    }

    public static final /* synthetic */ void k(LocationPlaceHelper locationPlaceHelper, FusedLocationProviderClient fusedLocationProviderClient) {
        locationPlaceHelper.A(fusedLocationProviderClient);
    }

    /*
     * Unable to fully structure code
     */
    private final LocationPlace l(double var1_1, double var3_2, Address var5_3) {
        var6_4 = var5_3;
        var7_5 = 0;
        var8_6 = null;
        if (var5_3 != null) {
            var9_7 = var5_3.getMaxAddressLineIndex();
        } else {
            var9_7 = 0;
            var10_8 = null;
        }
        var11_9 = null;
        if (var9_7 >= 0) {
            if (var6_4 != null) {
                var10_8 = var6_4.getAddressLine(0);
            } else {
                var9_7 = 0;
                var10_8 = null;
            }
        } else {
            var10_8 = "";
        }
        var12_10 = 1;
        if (var10_8 != null && (var13_11 = var10_8.length()) != 0) {
            var13_11 = 0;
            var14_12 = null;
        } else {
            var13_11 = var12_10;
        }
        if (var13_11 == 0) ** GOTO lbl-1000
        if (var10_8 != null) {
            if (var6_4 != null && (var14_12 = var5_3.getCountryName()) != null) lbl-1000:
            // 2 sources

            {
                while (true) {
                    continue;
                    break;
                }
            }
            var14_12 = "-";
            ** continue;
            var15_13 = var14_12;
            var16_14 = 6;
            var17_15 = 0;
            var18_16 = null;
            var14_12 = var10_8;
            var13_11 = StringsKt.o0(var10_8, var15_13, 0, false, var16_14, null);
            var14_12 = var13_11;
        } else {
            var13_11 = 0;
            var14_12 = null;
        }
        if (var14_12 != null) {
            var13_11 = var14_12.intValue();
        } else {
            var13_11 = 0;
            var14_12 = null;
        }
        var19_17 = 5;
        if (var13_11 < var19_17) {
            var13_11 = var12_10;
        } else lbl-1000:
        // 2 sources

        {
            var13_11 = 0;
            var14_12 = null;
        }
        var20_18 = new ArrayList();
        if (var6_4 != null) {
            var15_13 = var5_3.getLocality();
        } else {
            var19_17 = 0;
            var15_13 = null;
        }
        if (var15_13 != null) {
            var15_13 = var5_3.getLocality();
            var18_16 = "getLocality(...)";
            Intrinsics.g(var15_13, var18_16);
            var19_17 = var15_13.length();
            if (var19_17 > 0) {
                var19_17 = var12_10;
            } else {
                var19_17 = 0;
                var15_13 = null;
            }
            if (var19_17 != 0) {
                var15_13 = var5_3.getLocality();
                Intrinsics.g(var15_13, var18_16);
                var20_18.add(var15_13);
            }
        }
        if (var6_4 != null) {
            var15_13 = var5_3.getSubLocality();
        } else {
            var19_17 = 0;
            var15_13 = null;
        }
        if (var15_13 != null) {
            var15_13 = var5_3.getSubLocality();
            var18_16 = "getSubLocality(...)";
            Intrinsics.g(var15_13, var18_16);
            var19_17 = var15_13.length();
            if (var19_17 > 0) {
                var19_17 = var12_10;
            } else {
                var19_17 = 0;
                var15_13 = null;
            }
            if (var19_17 != 0) {
                var15_13 = var5_3.getSubLocality();
                Intrinsics.g(var15_13, var18_16);
                var20_18.add(var15_13);
            }
        }
        if (var6_4 != null) {
            var15_13 = var5_3.getThoroughfare();
        } else {
            var19_17 = 0;
            var15_13 = null;
        }
        if (var15_13 != null) {
            var15_13 = var5_3.getThoroughfare();
            var18_16 = "getThoroughfare(...)";
            Intrinsics.g(var15_13, var18_16);
            var19_17 = var15_13.length();
            if (var19_17 > 0) {
                var19_17 = var12_10;
            } else {
                var19_17 = 0;
                var15_13 = null;
            }
            if (var19_17 != 0) {
                var15_13 = var5_3.getThoroughfare();
                Intrinsics.g(var15_13, var18_16);
                var20_18.add(var15_13);
            }
        }
        if (var6_4 != null) {
            var15_13 = var5_3.getFeatureName();
        } else {
            var19_17 = 0;
            var15_13 = null;
        }
        if (var15_13 != null) {
            var15_13 = var5_3.getFeatureName();
            var18_16 = "getFeatureName(...)";
            Intrinsics.g(var15_13, var18_16);
            var19_17 = var15_13.length();
            if (var19_17 > 0) {
                var7_5 = var12_10;
            }
            if (var7_5 != 0) {
                var8_6 = var5_3.getFeatureName();
                Intrinsics.g(var8_6, var18_16);
                var20_18.add(var8_6);
            }
        }
        if (var13_11 != 0) {
            var21_19 = 62;
            var22_20 = " ";
            var8_6 = CollectionsKt.s0(var20_18, var22_20, null, null, 0, null, null, var21_19, null);
        } else {
            var14_12 = var8_6 = CollectionsKt.U(var20_18);
            var14_12 = (Iterable)var8_6;
            var23_22 = 62;
            var22_21 = null;
            var15_13 = " ";
            var18_16 = null;
            var16_14 = 0;
            var17_15 = 0;
            var12_10 = 0;
            var8_6 = CollectionsKt.s0((Iterable)var14_12, var15_13, null, null, 0, null, null, var23_22, null);
        }
        var17_15 = 15;
        var12_10 = 0;
        var19_17 = 0;
        var15_13 = null;
        var18_16 = null;
        var16_14 = 0;
        var14_12 = var20_18;
        var20_18 = new LocationPlace(null, null, null, null, var17_15, null);
        var20_18.setName((String)var8_6);
        var8_6 = "<1m";
        var20_18.setDistance((String)var8_6);
        var20_18.setAddress(var10_8);
        var20_18.setLocationAddress((Address)var6_4);
        if (var6_4 != null) {
            var11_9 = var5_3.getCountryCode();
        }
        var20_18.setCountryCode(var11_9);
        var6_4 = var1_1;
        var20_18.setLat((Double)var6_4);
        var6_4 = var3_2;
        var20_18.setLon((Double)var6_4);
        return var20_18;
    }

    private final Address m(double d9, double d10) {
        Object object;
        Object object2;
        Object object3;
        Throwable throwable2;
        block11: {
            Object object4;
            block10: {
                Object object5;
                Application application;
                object4 = null;
                try {
                    application = Utils.a();
                }
                catch (Throwable throwable2) {}
                object3 = Locale.getDefault();
                object2 = new Geocoder(application, (Locale)object3);
                int n8 = 1;
                object = object5 = ((Geocoder)object2).getFromLocation(d9, d10, n8);
                object = (Collection)object5;
                if (object == null) break block10;
                boolean bl = object.isEmpty();
                if (bl) break block10;
                bl = false;
                object = null;
                object5 = object5.get(0);
                object4 = object5 = (Address)object5;
                break block11;
            }
            return object4;
        }
        object2 = lg.a.a;
        object = new StringBuilder();
        ((StringBuilder)object).append("Location-------------- ll2address error:");
        ((StringBuilder)object).append(throwable2);
        object3 = ((StringBuilder)object).toString();
        a$a.l((a$a)object2, "LocationP", (String)object3, false, 4, null);
        return null;
    }

    private static final void o(FusedLocationProviderClient fusedLocationProviderClient, Function1 function1, Task task2) {
        Object object = fusedLocationProviderClient;
        Object object2 = "task";
        Object object3 = task2;
        Intrinsics.h(task2, (String)object2);
        boolean bl = task2.isSuccessful();
        boolean bl2 = true;
        String string2 = "LocationP";
        if (bl) {
            object2 = (Location)task2.getResult();
            if (object2 != null) {
                LocationPlaceHelper$getCurrentLocation$2$1 locationPlaceHelper$getCurrentLocation$2$1;
                double d9 = ((Location)object2).getLatitude();
                double d10 = ((Location)object2).getLongitude();
                object = lg.a.a;
                object2 = new StringBuilder();
                ((StringBuilder)object2).append("Location--------------1 success ");
                ((StringBuilder)object2).append(d10);
                object3 = ", :";
                ((StringBuilder)object2).append((String)object3);
                ((StringBuilder)object2).append(d9);
                object2 = ((StringBuilder)object2).toString();
                ((a$a)object).c(string2, (String)object2, bl2);
                n0 n02 = o0.a(y0.b());
                object = locationPlaceHelper$getCurrentLocation$2$1;
                Object var15_13 = null;
                locationPlaceHelper$getCurrentLocation$2$1 = new LocationPlaceHelper$getCurrentLocation$2$1(d9, d10, function1, null);
                int n8 = 3;
                kotlinx.coroutines.i.d(n02, null, null, locationPlaceHelper$getCurrentLocation$2$1, n8, null);
            } else {
                object2 = lg.a.a;
                object3 = "Location-------------- fail: location null---do update";
                ((a$a)object2).i(string2, (String)object3, bl2);
                object2 = a;
                super.y(fusedLocationProviderClient, function1);
            }
        } else {
            object2 = lg.a.a;
            object3 = task2.getException();
            StringBuilder stringBuilder = new StringBuilder();
            String string3 = "Location-------------- fail: ";
            stringBuilder.append(string3);
            stringBuilder.append(object3);
            stringBuilder.append(", do update");
            object3 = stringBuilder.toString();
            ((a$a)object2).i(string2, (String)object3, bl2);
            object2 = a;
            super.y(fusedLocationProviderClient, function1);
        }
    }

    private final void q(double d9, double d10, Function1 function1) {
        int n8;
        Function1 function12 = function1;
        Object object = this.r();
        if (object != null && (n8 = object.length()) != 0) {
            Object object2;
            Object object3;
            Object object4;
            n8 = Places.isInitialized() ? 1 : 0;
            if (n8 == 0) {
                object4 = lg.a.a;
                String[] stringArray = new String[]{"getNearbyPlaces initialize place"};
                int n9 = 4;
                object3 = "LocationP";
                a$a.r((a$a)object4, (String)object3, stringArray, false, n9, null);
                object2 = Utils.a();
                Places.initialize((Context)object2, (String)object);
            }
            if ((object = b) == null) {
                b = object = Places.createClient(Utils.a());
            }
            object = new LatLng(d9, d10);
            object4 = Place$Field.NAME;
            object4 = Place$Field.ADDRESS;
            object4 = Place$Field.LAT_LNG;
            object2 = new Place$Field[]{object4, object4, object4};
            object2 = FindCurrentPlaceRequest.newInstance(CollectionsKt.o(object2));
            object3 = o0.a(y0.c());
            LocationPlaceHelper$getNearbyPlacesWithDetailApi$1 locationPlaceHelper$getNearbyPlacesWithDetailApi$1 = new LocationPlaceHelper$getNearbyPlacesWithDetailApi$1(function12, (FindCurrentPlaceRequest)object2, (LatLng)object, null);
            kotlinx.coroutines.i.d((n0)object3, null, null, locationPlaceHelper$getNearbyPlacesWithDetailApi$1, 3, null);
            return;
        }
        a$a.f(lg.a.a, "LocationP", "getNearbyPlaces apiKey isNullOrEmpty", false, 4, null);
        function12.invoke(null);
    }

    private final String r() {
        Object object = sm.f.c.a();
        int n8 = 1;
        object = ((sm.f)object).c("sa_lo_place_key", n8 != 0);
        Object object2 = null;
        object = object != null ? ((ConfigBean)object).getValue() : null;
        if (object != null && (n8 = object.length()) != 0 && (object = ((String)object).toString()) != null) {
            object2 = object;
        }
        return object2;
    }

    private final int s() {
        int n8;
        Object object = sm.f.c.a();
        String string2 = "sa_lo_place_api";
        int n9 = 1;
        object = (object = ((sm.f)object).c(string2, n9 != 0)) != null ? ((ConfigBean)object).getValue() : null;
        if (object != null && (n8 = object.length()) != 0 && (object = StringsKt.v((String)object)) != null) {
            n9 = (Integer)object;
        }
        return n9;
    }

    private static final void u(boolean bl, cf.f f9, List list2, boolean bl2, boolean bl3) {
        Intrinsics.h(f9, "scope");
        Object object = "deniedList";
        Intrinsics.h(list2, (String)object);
        if (!bl2) {
            a$a.f(lg.a.a, "LocationP", "location \u8bf7\u6c42\u6743\u9650\u4e4b\u540e\uff0c", false, 4, null);
            return;
        }
        if (bl3) {
            if (bl) {
                a$a a$a = lg.a.a;
                int n8 = 4;
                String string2 = "LocationP";
                String string3 = "\u8bf7\u6c42\u6743\u9650\uff0c\u9700\u8981\u8df3\u5230\u8bbe\u7f6e\u9875\uff0c\u5148\u5c55\u793a\u63d0\u793a\u5f39\u7a97";
                a$a.f(a$a, string2, string3, false, n8, null);
                Application application = Utils.a();
                int n9 = R$string.location_permission_dialog_tips;
                String string4 = application.getString(n9);
                application = Utils.a();
                n9 = R$string.Enable;
                String string5 = application.getString(n9);
                Integer n10 = R$drawable.ic_location_permission_tips;
                int n11 = R$color.white_20;
                Integer n12 = n11;
                int n13 = 1;
                object = new bf.a(null, string4, string5, n10, n12, n13, null);
                f9.c(list2, (bf.a)object);
            } else {
                f9.a(list2);
            }
            return;
        }
        a$a.f(lg.a.a, "LocationP", "\u76f4\u63a5\u8bf7\u6c42\u6743\u9650", false, 4, null);
        f9.b(list2);
    }

    private static final void v(BaseDialog baseDialog, Boolean bl, PermissionDialogClickType permissionDialogClickType) {
    }

    private static final void w(FragmentActivity object, Function1 function1, boolean bl, List object2, List list2) {
        int n8;
        int n9;
        Intrinsics.h(object2, "grantedList");
        Object object3 = "deniedList";
        Intrinsics.h(list2, (String)object3);
        if (bl && (n9 = object2.size()) == (n8 = 1)) {
            n9 = 0;
            list2 = null;
            object3 = (String)object2.get(0);
            boolean bl2 = ActivityCompat.j((Activity)object, (String)object3);
            if (!bl2) {
                object = ye.c.a.d();
                object2 = (String)object2.get(0);
                ((MMKV)object).putBoolean((String)object2, false);
            }
        }
        object3 = lg.a.a;
        object = new StringBuilder();
        ((StringBuilder)object).append("location \u8bf7\u6c42\u6743\u9650\u7ed3\u679c:");
        ((StringBuilder)object).append(bl);
        String string2 = ((StringBuilder)object).toString();
        a$a.f((a$a)object3, "LocationP", string2, false, 4, null);
        object = bl;
        function1.invoke(object);
    }

    private final void x(Double d9, Double d10, Function1 function1) {
        Object object = null;
        if (d9 != null && d10 != null) {
            int n8;
            String string2 = this.r();
            if (string2 != null && (n8 = string2.length()) != 0) {
                object = new StringBuilder();
                ((StringBuilder)object).append(d9);
                ((StringBuilder)object).append(",");
                ((StringBuilder)object).append(d10);
                String string3 = ((StringBuilder)object).toString();
                object = o0.a(y0.b());
                LocationPlaceHelper$searchNearbyPlaces$1 locationPlaceHelper$searchNearbyPlaces$1 = new LocationPlaceHelper$searchNearbyPlaces$1(string3, 20000, string2, d9, d10, function1, null);
                int n9 = 3;
                kotlinx.coroutines.i.d((n0)object, null, null, locationPlaceHelper$searchNearbyPlaces$1, n9, null);
                return;
            }
            function1.invoke(null);
            return;
        }
        function1.invoke(null);
    }

    private final void y(FusedLocationProviderClient object, Function1 object2) {
        Object object3 = new LocationRequest$Builder(100, 10000L);
        object3 = ((LocationRequest$Builder)object3).setWaitForAccurateLocation(true).setMinUpdateIntervalMillis(5000L).build();
        Intrinsics.g(object3, "build(...)");
        LocationPlaceHelper$startRealTimeUpdates$1 locationPlaceHelper$startRealTimeUpdates$1 = new LocationPlaceHelper$startRealTimeUpdates$1((FusedLocationProviderClient)object, (Function1)object2);
        c = locationPlaceHelper$startRealTimeUpdates$1;
        Intrinsics.f(locationPlaceHelper$startRealTimeUpdates$1, "null cannot be cast to non-null type com.google.android.gms.location.LocationCallback");
        object2 = Looper.getMainLooper();
        object = object.requestLocationUpdates((LocationRequest)object3, locationPlaceHelper$startRealTimeUpdates$1, (Looper)object2);
        object2 = new j();
        ((Task)object).addOnFailureListener((OnFailureListener)object2);
    }

    private static final void z(Exception object) {
        Intrinsics.h(object, "e");
        a$a a$a = lg.a.a;
        object = ((Throwable)object).getMessage();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Updates request failed: ");
        stringBuilder.append((String)object);
        String string2 = stringBuilder.toString();
        a$a.l(a$a, "LocationP", string2, false, 4, null);
    }

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    public final void n(FragmentActivity fragmentActivity, Function1 function1) {
        Object object;
        Object object2;
        Object object3;
        Function1 function12;
        FragmentActivity fragmentActivity2;
        block7: {
            int n8;
            fragmentActivity2 = fragmentActivity;
            function12 = function1;
            Intrinsics.h(fragmentActivity, "activity");
            Intrinsics.h(function1, "callback");
            object3 = lg.a.a;
            int n9 = 4;
            int n10 = 0;
            Object object4 = null;
            object2 = object3;
            a$a.f((a$a)object3, "LocationP", "Location-------------- start getCurrentLocation", false, n9, null);
            object2 = com.transsion.baselib.report.launch.b.a.b();
            object = "key_lo_mock_test_lab_lat";
            String string2 = "";
            Object object5 = ((MMKV)object2).getString((String)object, string2);
            if (object5 != null && (n8 = object5.length()) != 0) {
                object2 = null;
                object = "|";
                boolean bl = false;
                string2 = null;
                int n11 = 2;
                n8 = StringsKt.c0((CharSequence)object5, (CharSequence)object, false, n11, null) ? 1 : 0;
                if (n8 != 0) {
                    Throwable throwable2;
                    block6: {
                        block5: {
                            try {
                                object2 = Result.Companion;
                                Object object6 = new String[]{object};
                                int n12 = 6;
                                n10 = 0;
                                object4 = null;
                                object2 = StringsKt.S0((CharSequence)object5, object6, false, 0, n12, null);
                                object = object2.get(0);
                                object = (String)object;
                                object = StringsKt.s((String)object);
                                if (object == null) break block5;
                                bl = true;
                                object5 = object2.get(bl ? 1 : 0);
                                if ((object5 = StringsKt.s((String)object5)) != null) {
                                    LocationPlace locationPlace;
                                    object6 = object2.get(n11);
                                    object6 = (String)object6;
                                    n10 = 3;
                                    object2 = object2.get(n10);
                                    object2 = (String)object2;
                                    int n13 = 15;
                                    n12 = 0;
                                    n11 = 0;
                                    object4 = locationPlace;
                                    locationPlace = new LocationPlace(null, null, null, null, n13, null);
                                    locationPlace.setName((String)object6);
                                    object4 = "<1m";
                                    locationPlace.setDistance((String)object4);
                                    locationPlace.setAddress((String)object2);
                                    locationPlace.setLat((Double)object);
                                    locationPlace.setLon((Double)object5);
                                    object = "LocationP";
                                    object5 = new StringBuilder();
                                    object4 = "Location-------------- mock \u7684\u5b9a\u4f4d\u6570\u636e name:";
                                    ((StringBuilder)object5).append((String)object4);
                                    ((StringBuilder)object5).append((String)object6);
                                    object6 = ",address:";
                                    ((StringBuilder)object5).append((String)object6);
                                    ((StringBuilder)object5).append((String)object2);
                                    object2 = ".\u4e0d\u4f7f\u7528\u5b9e\u9645\u5b9a\u4f4d,\u9700\u8981\u771f\u5b9e\u5b9a\u4f4d\u8bf7\u6c42\u6e05\u695amock\u6570\u636e";
                                    ((StringBuilder)object5).append((String)object2);
                                    object2 = ((StringBuilder)object5).toString();
                                    ((a$a)object3).c((String)object, (String)object2, bl);
                                    function1.invoke(locationPlace);
                                    return;
                                }
                            }
                            catch (Throwable throwable2) {
                                break block6;
                            }
                        }
                        object3 = Unit.a;
                        Result.constructor-impl(object3);
                        break block7;
                    }
                    object2 = Result.Companion;
                    object3 = ResultKt.a(throwable2);
                    Result.constructor-impl(object3);
                }
            }
        }
        object3 = LocationServices.getFusedLocationProviderClient(fragmentActivity);
        Intrinsics.g(object3, "getFusedLocationProviderClient(...)");
        object2 = object3.getLastLocation();
        object = new f((FusedLocationProviderClient)object3, function12);
        ((Task)object2).addOnCompleteListener(fragmentActivity2, (OnCompleteListener)object);
    }

    public final void p(double d9, double d10, Function1 function1) {
        Object object = "callback";
        Intrinsics.h(function1, (String)object);
        boolean bl = this.s();
        String string2 = "LocationP";
        boolean bl2 = true;
        if (bl) {
            if (bl != bl2) {
                a$a a$a = lg.a.a;
                CharSequence charSequence = new StringBuilder();
                String string3 = "place api ,null ";
                charSequence.append(string3);
                charSequence.append(bl ? 1 : 0);
                charSequence = charSequence.toString();
                a$a.c(string2, (String)charSequence, bl2);
                a$a = null;
                function1.invoke(null);
            } else {
                object = lg.a.a;
                String string4 = "place api use search";
                ((a$a)object).c(string2, string4, bl2);
                Double d11 = d9;
                Double d12 = d10;
                this.x(d11, d12, function1);
            }
        } else {
            object = lg.a.a;
            String string5 = "place api use detail";
            ((a$a)object).c(string2, string5, bl2);
            this.q(d9, d10, function1);
        }
    }

    public final void t(FragmentActivity fragmentActivity, boolean bl, Function1 function1) {
        Intrinsics.h(fragmentActivity, "activity");
        Intrinsics.h(function1, "callback");
        Object object = ye.c.a.e(fragmentActivity);
        Object object2 = new String[]{"android.permission.ACCESS_FINE_LOCATION"};
        object = ((a)object).b((String)object2).b();
        object2 = new g(bl);
        cf.h h9 = object.c((b)object2);
        object = new h();
        h9 = h9.d((ze.a)object);
        object = new i(fragmentActivity, function1);
        h9.a((ze.c)object);
    }
}

