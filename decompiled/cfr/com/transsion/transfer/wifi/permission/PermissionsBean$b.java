/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.permission;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.transfer.wifi.bean.PermissionState;
import com.transsion.transfer.wifi.permission.PermissionsBean;
import kotlin.jvm.internal.Intrinsics;

public final class PermissionsBean$b
implements Parcelable.Creator {
    public final PermissionsBean a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        int n8 = parcel.readInt();
        int n9 = parcel.readInt();
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        PermissionState permissionState = PermissionState.valueOf(parcel.readString());
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        PermissionsBean permissionsBean = new PermissionsBean(n8, n9, string2, string3, permissionState, string4, string5);
        return permissionsBean;
    }

    public final PermissionsBean[] b(int n8) {
        return new PermissionsBean[n8];
    }
}

