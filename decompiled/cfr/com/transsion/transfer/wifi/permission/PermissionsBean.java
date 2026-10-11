/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.transfer.wifi.permission;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.transfer.wifi.bean.PermissionState;
import com.transsion.transfer.wifi.permission.PermissionsBean$a;
import com.transsion.transfer.wifi.permission.PermissionsBean$b;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PermissionsBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    public static final PermissionsBean$a Companion;
    public static final int ITEM_TYPE_PERMISSION;
    private String btnName;
    private String content;
    private int icon;
    private int itemType;
    private String permission;
    private PermissionState state;
    private String title;

    static {
        Object object = new PermissionsBean$a(null);
        Companion = object;
        CREATOR = object = new PermissionsBean$b();
    }

    public PermissionsBean(int n8, int n9, String string2, String string3, PermissionState permissionState, String string4, String string5) {
        Intrinsics.h((Object)permissionState, "state");
        Intrinsics.h(string4, "permission");
        Intrinsics.h(string5, "btnName");
        this.itemType = n8;
        this.icon = n9;
        this.title = string2;
        this.content = string3;
        this.state = permissionState;
        this.permission = string4;
        this.btnName = string5;
    }

    public /* synthetic */ PermissionsBean(int n8, int n9, String string2, String string3, PermissionState permissionState, String string4, String string5, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 1;
        int n12 = n11 != 0 ? 0 : n8;
        n11 = n10 & 2;
        int n13 = n11 != 0 ? 0 : n9;
        n11 = n10 & 4;
        String string6 = n11 != 0 ? null : string2;
        n11 = n10 & 8;
        String string7 = n11 != 0 ? null : string3;
        this(n12, n13, string6, string7, permissionState, string4, string5);
    }

    public static /* synthetic */ PermissionsBean copy$default(PermissionsBean permissionsBean, int n8, int n9, String string2, String string3, PermissionState object, String string4, String object2, int n10, Object object3) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            n8 = permissionsBean.itemType;
        }
        if ((n11 = n10 & 2) != 0) {
            n9 = permissionsBean.icon;
        }
        n11 = n9;
        n9 = n10 & 4;
        if (n9 != 0) {
            string2 = permissionsBean.title;
        }
        String string5 = string2;
        n9 = n10 & 8;
        if (n9 != 0) {
            string3 = permissionsBean.content;
        }
        String string6 = string3;
        n9 = n10 & 0x10;
        if (n9 != 0) {
            object = permissionsBean.state;
        }
        PermissionState permissionState = object;
        n9 = n10 & 0x20;
        if (n9 != 0) {
            string4 = permissionsBean.permission;
        }
        String string7 = string4;
        n9 = n10 & 0x40;
        if (n9 != 0) {
            object2 = permissionsBean.btnName;
        }
        String string8 = object2;
        object = string5;
        string4 = string6;
        object2 = permissionState;
        return permissionsBean.copy(n8, n11, string5, string6, permissionState, string7, string8);
    }

    public final int component1() {
        return this.itemType;
    }

    public final int component2() {
        return this.icon;
    }

    public final String component3() {
        return this.title;
    }

    public final String component4() {
        return this.content;
    }

    public final PermissionState component5() {
        return this.state;
    }

    public final String component6() {
        return this.permission;
    }

    public final String component7() {
        return this.btnName;
    }

    public final PermissionsBean copy(int n8, int n9, String string2, String string3, PermissionState permissionState, String string4, String string5) {
        Intrinsics.h((Object)permissionState, "state");
        Intrinsics.h(string4, "permission");
        Intrinsics.h(string5, "btnName");
        PermissionsBean permissionsBean = new PermissionsBean(n8, n9, string2, string3, permissionState, string4, string5);
        return permissionsBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof PermissionsBean;
        if (n8 == 0) {
            return false;
        }
        object = (PermissionsBean)object;
        n8 = this.itemType;
        int n9 = ((PermissionsBean)object).itemType;
        if (n8 != n9) {
            return false;
        }
        n8 = this.icon;
        n9 = ((PermissionsBean)object).icon;
        if (n8 != n9) {
            return false;
        }
        Object object2 = this.title;
        Object object3 = ((PermissionsBean)object).title;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.content;
        object3 = ((PermissionsBean)object).content;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.state;
        object3 = ((PermissionsBean)object).state;
        if (object2 != object3) {
            return false;
        }
        object2 = this.permission;
        object3 = ((PermissionsBean)object).permission;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.btnName;
        object = ((PermissionsBean)object).btnName;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getBtnName() {
        return this.btnName;
    }

    public final String getContent() {
        return this.content;
    }

    public final int getIcon() {
        return this.icon;
    }

    public final int getItemType() {
        return this.itemType;
    }

    public final String getPermission() {
        return this.permission;
    }

    public final PermissionState getState() {
        return this.state;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8 = this.itemType * 31;
        int n9 = this.icon;
        n8 = (n8 + n9) * 31;
        String string2 = this.title;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n8 = (n8 + n9) * 31;
        string2 = this.content;
        if (string2 != null) {
            n10 = string2.hashCode();
        }
        n8 = (n8 + n10) * 31;
        n9 = ((Object)((Object)this.state)).hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.permission.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.btnName.hashCode();
        return n8 + n9;
    }

    public final void setBtnName(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.btnName = string2;
    }

    public final void setContent(String string2) {
        this.content = string2;
    }

    public final void setIcon(int n8) {
        this.icon = n8;
    }

    public final void setItemType(int n8) {
        this.itemType = n8;
    }

    public final void setPermission(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.permission = string2;
    }

    public final void setState(PermissionState permissionState) {
        Intrinsics.h((Object)permissionState, "<set-?>");
        this.state = permissionState;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        int n8 = this.itemType;
        int n9 = this.icon;
        String string2 = this.title;
        String string3 = this.content;
        PermissionState permissionState = this.state;
        String string4 = this.permission;
        String string5 = this.btnName;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PermissionsBean(itemType=");
        stringBuilder.append(n8);
        stringBuilder.append(", icon=");
        stringBuilder.append(n9);
        stringBuilder.append(", title=");
        stringBuilder.append(string2);
        stringBuilder.append(", content=");
        stringBuilder.append(string3);
        stringBuilder.append(", state=");
        stringBuilder.append((Object)permissionState);
        stringBuilder.append(", permission=");
        stringBuilder.append(string4);
        stringBuilder.append(", btnName=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.itemType;
        parcel.writeInt(n8);
        n8 = this.icon;
        parcel.writeInt(n8);
        String string2 = this.title;
        parcel.writeString(string2);
        string2 = this.content;
        parcel.writeString(string2);
        string2 = this.state.name();
        parcel.writeString(string2);
        string2 = this.permission;
        parcel.writeString(string2);
        string2 = this.btnName;
        parcel.writeString(string2);
    }
}

