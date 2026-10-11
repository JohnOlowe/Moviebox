package com.transsion.transfer.wifi.permission;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.c;
import com.cloud.tmc.kernel.constants.TmcConstants;
import com.transsion.transfer.R$drawable;
import com.transsion.transfer.R$string;
import com.transsion.transfer.wifi.bean.PermissionState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: source */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public static final d f68041a = new d();

    private d() {
    }

    private final boolean a(Context context) {
        if (context == null) {
            return false;
        }
        return Settings.System.canWrite(context);
    }

    private final PermissionsBean d(String str) {
        switch (str.hashCode()) {
            case -2078357533:
                if (!str.equals("android.permission.WRITE_SETTINGS")) {
                    return null;
                }
                int i11 = R$drawable.transfer_wifi_permissions_write_settings;
                String string = Utils.a().getResources().getString(R$string.transfer_wifi_permissions_write_settings);
                String string2 = Utils.a().getResources().getString(R$string.transfer_wifi_permissions_write_settings_tip);
                PermissionState permissionState = PermissionState.PERMISSION_DENIED;
                String string3 = Utils.a().getResources().getString(R$string.wifi_setting);
                Intrinsics.g(string3, "getString(...)");
                return new PermissionsBean(0, i11, string, string2, permissionState, "android.permission.WRITE_SETTINGS", string3);
            case -1888586689:
                if (!str.equals("android.permission.ACCESS_FINE_LOCATION")) {
                    return null;
                }
                int i12 = R$drawable.transfer_wifi_permissions_location;
                String string4 = Utils.a().getResources().getString(R$string.transfer_wifi_permissions_location_title);
                String string5 = Utils.a().getResources().getString(R$string.transfer_wifi_permissions_location_tip);
                PermissionState permissionState2 = PermissionState.PERMISSION_DENIED;
                String string6 = Utils.a().getResources().getString(R$string.wifi_setting);
                Intrinsics.g(string6, "getString(...)");
                return new PermissionsBean(0, i12, string4, string5, permissionState2, "android.permission.ACCESS_FINE_LOCATION", string6);
            case -1208777349:
                if (!str.equals("mb.permission.WIFI")) {
                    return null;
                }
                int i13 = R$drawable.transfer_wifi_permissions_wifi;
                String string7 = Utils.a().getResources().getString(R$string.transfer_wifi_permissions_wifi_title);
                String string8 = Utils.a().getResources().getString(R$string.transfer_wifi_permissions_wifi_tip);
                PermissionState permissionState3 = PermissionState.PERMISSION_DENIED;
                String string9 = Utils.a().getResources().getString(R$string.wifi_setting);
                Intrinsics.g(string9, "getString(...)");
                return new PermissionsBean(0, i13, string7, string8, permissionState3, "mb.permission.WIFI", string9);
            case -909527021:
                if (!str.equals("android.permission.NEARBY_WIFI_DEVICES") || Build.VERSION.SDK_INT < 33) {
                    return null;
                }
                int i14 = R$drawable.transfer_wifi_permissions_devices;
                String string10 = Utils.a().getResources().getString(R$string.transfer_wifi_permissions_device_title);
                String string11 = Utils.a().getResources().getString(R$string.transfer_wifi_permissions_device_tip);
                PermissionState permissionState4 = PermissionState.PERMISSION_DENIED;
                String string12 = Utils.a().getResources().getString(R$string.wifi_setting);
                Intrinsics.g(string12, "getString(...)");
                return new PermissionsBean(0, i14, string10, string11, permissionState4, "android.permission.NEARBY_WIFI_DEVICES", string12);
            case 463403621:
                if (!str.equals("android.permission.CAMERA")) {
                    return null;
                }
                int i15 = R$drawable.transfer_wifi_permissions_camera;
                String string13 = Utils.a().getResources().getString(R$string.transfer_wifi_permissions_camera_title);
                String string14 = Utils.a().getResources().getString(R$string.transfer_wifi_permissions_camera_tip);
                PermissionState permissionState5 = PermissionState.PERMISSION_DENIED;
                String string15 = Utils.a().getResources().getString(R$string.wifi_setting);
                Intrinsics.g(string15, "getString(...)");
                return new PermissionsBean(0, i15, string13, string14, permissionState5, "android.permission.CAMERA", string15);
            default:
                return null;
        }
    }

    public final boolean b(String str) {
        Intrinsics.h(str, TmcConstants.MENU_KEY_PERMISSION);
        if (Utils.a().checkSelfPermission(str) == 0) {
            return true;
        }
        return false;
    }

    public final List c() {
        ArrayList<PermissionsBean> arrayList = new ArrayList<>();
        PermissionsBean d11 = d("android.permission.CAMERA");
        if (d11 != null) {
            arrayList.add(d11);
        }
        arrayList.addAll(e());
        for (PermissionsBean permissionsBean : arrayList) {
            if (f68041a.f(permissionsBean.getPermission())) {
                permissionsBean.setState(PermissionState.PERMISSION_GRANTED);
            }
        }
        return arrayList;
    }

    public final List e() {
        PermissionsBean d11;
        ArrayList<PermissionsBean> arrayList = new ArrayList<>();
        PermissionsBean d12 = d("mb.permission.WIFI");
        if (d12 != null) {
            arrayList.add(d12);
        }
        int i11 = Build.VERSION.SDK_INT;
        PermissionsBean d13 = d("android.permission.WRITE_SETTINGS");
        if (d13 != null) {
            arrayList.add(d13);
        }
        PermissionsBean d14 = d("android.permission.ACCESS_FINE_LOCATION");
        if (d14 != null) {
            arrayList.add(d14);
        }
        if (i11 >= 33 && (d11 = d("android.permission.NEARBY_WIFI_DEVICES")) != null) {
            arrayList.add(d11);
        }
        for (PermissionsBean permissionsBean : arrayList) {
            if (f68041a.f(permissionsBean.getPermission())) {
                permissionsBean.setState(PermissionState.PERMISSION_GRANTED);
            }
        }
        return arrayList;
    }

    public final boolean f(String str) {
        Intrinsics.h(str, TmcConstants.MENU_KEY_PERMISSION);
        if (Intrinsics.c(str, "mb.permission.WIFI")) {
            Object systemService = Utils.a().getApplicationContext().getSystemService("wifi");
            Intrinsics.f(systemService, "null cannot be cast to non-null type android.net.wifi.WifiManager");
            return ((WifiManager) systemService).isWifiEnabled();
        } else if (Intrinsics.c(str, "android.permission.WRITE_SETTINGS")) {
            return a(Utils.a());
        } else {
            return b(str);
        }
    }

    public final boolean g(List list) {
        if (list == null) {
            return true;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (!f68041a.f(((PermissionsBean) it.next()).getPermission())) {
                return false;
            }
        }
        return true;
    }

    public final void h(AppCompatActivity appCompatActivity) {
        Intrinsics.h(appCompatActivity, "activity");
        try {
            Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
            intent.setData(Uri.fromParts("package", c.e(), (String) null));
            appCompatActivity.startActivity(intent);
        } catch (Throwable unused) {
        }
    }

    public final void i(AppCompatActivity appCompatActivity, String str, int i11) {
        Intrinsics.h(appCompatActivity, "activity");
        Intrinsics.h(str, TmcConstants.MENU_KEY_PERMISSION);
        ActivityCompat.g(appCompatActivity, new String[]{str}, i11);
    }
}
