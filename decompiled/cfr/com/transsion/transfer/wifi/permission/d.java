/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.permission;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.net.Uri;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import com.blankj.utilcode.util.Utils;
import com.blankj.utilcode.util.c;
import com.transsion.transfer.R$drawable;
import com.transsion.transfer.R$string;
import com.transsion.transfer.wifi.bean.PermissionState;
import com.transsion.transfer.wifi.permission.PermissionsBean;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class d {
    public static final d a;

    static {
        d d9;
        a = d9 = new d();
    }

    private d() {
    }

    private final boolean a(Context context) {
        if (context == null) {
            return false;
        }
        return Settings.System.canWrite(context);
    }

    private final PermissionsBean d(String object) {
        int n8 = ((String)object).hashCode();
        PermissionsBean permissionsBean = null;
        String string2 = "getString(...)";
        switch (n8) {
            default: {
                break;
            }
            case 463403621: {
                String string3 = "android.permission.CAMERA";
                boolean bl = ((String)object).equals(string3);
                if (!bl) break;
                int n11 = R$drawable.transfer_wifi_permissions_camera;
                object = ((Context)Utils.a()).getResources();
                n8 = R$string.transfer_wifi_permissions_camera_title;
                String string9 = ((Resources)object).getString(n8);
                object = ((Context)Utils.a()).getResources();
                n8 = R$string.transfer_wifi_permissions_camera_tip;
                String string10 = ((Resources)object).getString(n8);
                PermissionState permissionState = PermissionState.PERMISSION_DENIED;
                object = ((Context)Utils.a()).getResources();
                n8 = R$string.wifi_setting;
                String string11 = ((Resources)object).getString(n8);
                Intrinsics.g(string11, string2);
                String string12 = "android.permission.CAMERA";
                permissionsBean = new PermissionsBean(0, n11, string9, string10, permissionState, string12, string11);
                break;
            }
            case -909527021: {
                int bl;
                String string8 = "android.permission.NEARBY_WIFI_DEVICES";
                boolean n10 = ((String)object).equals(string8);
                if (!n10 || (bl = Build.VERSION.SDK_INT) < (n8 = 33)) break;
                int n12 = R$drawable.transfer_wifi_permissions_devices;
                object = ((Context)Utils.a()).getResources();
                n8 = R$string.transfer_wifi_permissions_device_title;
                String string14 = ((Resources)object).getString(n8);
                object = ((Context)Utils.a()).getResources();
                n8 = R$string.transfer_wifi_permissions_device_tip;
                String string15 = ((Resources)object).getString(n8);
                PermissionState permissionState = PermissionState.PERMISSION_DENIED;
                object = ((Context)Utils.a()).getResources();
                n8 = R$string.wifi_setting;
                String string16 = ((Resources)object).getString(n8);
                Intrinsics.g(string16, string2);
                String string17 = "android.permission.NEARBY_WIFI_DEVICES";
                permissionsBean = new PermissionsBean(0, n12, string14, string15, permissionState, string17, string16);
                break;
            }
            case -1208777349: {
                String string13 = "mb.permission.WIFI";
                boolean bl = ((String)object).equals(string13);
                if (!bl) break;
                int n13 = R$drawable.transfer_wifi_permissions_wifi;
                object = ((Context)Utils.a()).getResources();
                n8 = R$string.transfer_wifi_permissions_wifi_title;
                String string19 = ((Resources)object).getString(n8);
                object = ((Context)Utils.a()).getResources();
                n8 = R$string.transfer_wifi_permissions_wifi_tip;
                String string20 = ((Resources)object).getString(n8);
                PermissionState permissionState = PermissionState.PERMISSION_DENIED;
                object = ((Context)Utils.a()).getResources();
                n8 = R$string.wifi_setting;
                String string21 = ((Resources)object).getString(n8);
                Intrinsics.g(string21, string2);
                String string22 = "mb.permission.WIFI";
                permissionsBean = new PermissionsBean(0, n13, string19, string20, permissionState, string22, string21);
                break;
            }
            case -1888586689: {
                String string18 = "android.permission.ACCESS_FINE_LOCATION";
                boolean bl = ((String)object).equals(string18);
                if (!bl) break;
                int n14 = R$drawable.transfer_wifi_permissions_location;
                object = ((Context)Utils.a()).getResources();
                n8 = R$string.transfer_wifi_permissions_location_title;
                String string24 = ((Resources)object).getString(n8);
                object = ((Context)Utils.a()).getResources();
                n8 = R$string.transfer_wifi_permissions_location_tip;
                String string25 = ((Resources)object).getString(n8);
                PermissionState permissionState = PermissionState.PERMISSION_DENIED;
                object = ((Context)Utils.a()).getResources();
                n8 = R$string.wifi_setting;
                String string26 = ((Resources)object).getString(n8);
                Intrinsics.g(string26, string2);
                String string27 = "android.permission.ACCESS_FINE_LOCATION";
                permissionsBean = new PermissionsBean(0, n14, string24, string25, permissionState, string27, string26);
                break;
            }
            case -2078357533: {
                String string23 = "android.permission.WRITE_SETTINGS";
                boolean bl = ((String)object).equals(string23);
                if (!bl) break;
                int n9 = R$drawable.transfer_wifi_permissions_write_settings;
                object = ((Context)Utils.a()).getResources();
                n8 = R$string.transfer_wifi_permissions_write_settings;
                String string3 = ((Resources)object).getString(n8);
                object = ((Context)Utils.a()).getResources();
                n8 = R$string.transfer_wifi_permissions_write_settings_tip;
                String string4 = ((Resources)object).getString(n8);
                PermissionState permissionState = PermissionState.PERMISSION_DENIED;
                object = ((Context)Utils.a()).getResources();
                n8 = R$string.wifi_setting;
                String string5 = ((Resources)object).getString(n8);
                Intrinsics.g(string5, string2);
                String string6 = "android.permission.WRITE_SETTINGS";
                permissionsBean = new PermissionsBean(0, n9, string3, string4, permissionState, string6, string5);
            }
        }
        return permissionsBean;
    }

    /*
     * WARNING - void declaration
     */
    public final boolean b(String string2) {
        void var3_6;
        Intrinsics.h(string2, "permission");
        Application application = Utils.a();
        int bl = ((Context)application).checkSelfPermission(string2);
        if (bl == 0) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
            string2 = null;
        }
        return (boolean)var3_6;
    }

    public final List c() {
        boolean bl;
        ArrayList<PermissionsBean> arrayList = new ArrayList<PermissionsBean>();
        Object object = this.d("android.permission.CAMERA");
        if (object != null) {
            arrayList.add((PermissionsBean)object);
        }
        object = this.e();
        arrayList.addAll((Collection<PermissionsBean>)object);
        object = arrayList.iterator();
        while (bl = object.hasNext()) {
            Object object2 = a;
            PermissionsBean permissionsBean = (PermissionsBean)object.next();
            String string2 = permissionsBean.getPermission();
            boolean bl2 = object2.f(string2);
            if (!bl2) continue;
            object2 = PermissionState.PERMISSION_GRANTED;
            permissionsBean.setState((PermissionState)((Object)object2));
        }
        return arrayList;
    }

    public final List e() {
        int n8;
        ArrayList<Object> arrayList = new ArrayList<Object>();
        Object object = this.d("mb.permission.WIFI");
        if (object != null) {
            arrayList.add(object);
        }
        int n9 = Build.VERSION.SDK_INT;
        PermissionsBean permissionsBean = this.d("android.permission.WRITE_SETTINGS");
        if (permissionsBean != null) {
            arrayList.add(permissionsBean);
        }
        if ((permissionsBean = this.d("android.permission.ACCESS_FINE_LOCATION")) != null) {
            arrayList.add(permissionsBean);
        }
        if (n9 >= (n8 = 33) && (object = this.d("android.permission.NEARBY_WIFI_DEVICES")) != null) {
            arrayList.add(object);
        }
        object = arrayList.iterator();
        while ((n8 = (int)(object.hasNext() ? 1 : 0)) != 0) {
            Object object2 = a;
            permissionsBean = (PermissionsBean)object.next();
            String string2 = permissionsBean.getPermission();
            boolean bl = object2.f(string2);
            if (!bl) continue;
            object2 = PermissionState.PERMISSION_GRANTED;
            permissionsBean.setState((PermissionState)((Object)object2));
        }
        return arrayList;
    }

    public final boolean f(String object) {
        boolean bl;
        Intrinsics.h(object, "permission");
        String string2 = "mb.permission.WIFI";
        boolean bl2 = Intrinsics.c(object, string2);
        if (bl2) {
            object = ((Context)Utils.a()).getApplicationContext().getSystemService("wifi");
            string2 = "null cannot be cast to non-null type android.net.wifi.WifiManager";
            Intrinsics.f(object, string2);
            object = (WifiManager)object;
            bl = ((WifiManager)object).isWifiEnabled();
        } else {
            string2 = "android.permission.WRITE_SETTINGS";
            bl2 = Intrinsics.c(object, string2);
            if (bl2) {
                object = Utils.a();
                bl = this.a((Context)object);
            } else {
                bl = this.b((String)object);
            }
        }
        return bl;
    }

    public final boolean g(List object) {
        if (object != null) {
            boolean bl;
            object = ((Iterable)object).iterator();
            while (bl = object.hasNext()) {
                Object object2 = (PermissionsBean)object.next();
                d d9 = a;
                bl = d9.f((String)(object2 = ((PermissionsBean)object2).getPermission()));
                if (bl) continue;
                return false;
            }
        }
        return true;
    }

    /*
     * Enabled force condition propagation
     * Lifted jumps to return sites
     */
    public final void h(AppCompatActivity appCompatActivity) {
        Object object = "activity";
        Intrinsics.h(appCompatActivity, (String)object);
        Object object2 = "android.settings.APPLICATION_DETAILS_SETTINGS";
        try {
            object = new Intent((String)object2);
            object2 = "package";
        }
        catch (Throwable throwable) {
            return;
        }
        String string2 = c.e();
        object2 = Uri.fromParts((String)object2, string2, null);
        ((Intent)object).setData((Uri)object2);
        ((Context)appCompatActivity).startActivity((Intent)object);
    }

    public final void i(AppCompatActivity appCompatActivity, String stringArray, int n8) {
        Intrinsics.h(appCompatActivity, "activity");
        Intrinsics.h(stringArray, "permission");
        stringArray = new String[]{stringArray};
        ActivityCompat.g(appCompatActivity, stringArray, n8);
    }
}

