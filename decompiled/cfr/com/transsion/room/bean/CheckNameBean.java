/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.room.bean.CheckNameBean$a;
import kotlin.jvm.internal.Intrinsics;

public final class CheckNameBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String groupId;
    private boolean isExist;

    static {
        CheckNameBean$a checkNameBean$a = new CheckNameBean$a();
        CREATOR = checkNameBean$a;
    }

    public CheckNameBean(String string2, boolean bl) {
        Intrinsics.h(string2, "groupId");
        this.groupId = string2;
        this.isExist = bl;
    }

    public static /* synthetic */ CheckNameBean copy$default(CheckNameBean checkNameBean, String string2, boolean bl, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = checkNameBean.groupId;
        }
        if ((n8 &= 2) != 0) {
            bl = checkNameBean.isExist;
        }
        return checkNameBean.copy(string2, bl);
    }

    public final String component1() {
        return this.groupId;
    }

    public final boolean component2() {
        return this.isExist;
    }

    public final CheckNameBean copy(String string2, boolean bl) {
        Intrinsics.h(string2, "groupId");
        CheckNameBean checkNameBean = new CheckNameBean(string2, bl);
        return checkNameBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof CheckNameBean;
        if (!bl2) {
            return false;
        }
        object = (CheckNameBean)object;
        String string2 = this.groupId;
        String string3 = ((CheckNameBean)object).groupId;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        bl2 = this.isExist;
        boolean bl3 = ((CheckNameBean)object).isExist;
        if (bl2 != bl3) {
            return false;
        }
        return bl;
    }

    public final String getGroupId() {
        return this.groupId;
    }

    public int hashCode() {
        int n8 = this.groupId.hashCode() * 31;
        int n9 = e.a(this.isExist);
        return n8 + n9;
    }

    public final boolean isExist() {
        return this.isExist;
    }

    public final void setExist(boolean bl) {
        this.isExist = bl;
    }

    public final void setGroupId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.groupId = string2;
    }

    public String toString() {
        String string2 = this.groupId;
        boolean bl = this.isExist;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("CheckNameBean(groupId=");
        stringBuilder.append(string2);
        stringBuilder.append(", isExist=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.groupId;
        parcel.writeString(string2);
        n8 = this.isExist ? 1 : 0;
        parcel.writeInt(n8);
    }
}

