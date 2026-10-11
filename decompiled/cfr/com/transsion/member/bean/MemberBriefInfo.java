/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.member.bean.MemberBriefInfo$a;
import kotlin.jvm.internal.Intrinsics;

public final class MemberBriefInfo
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private String expiryDate;
    private boolean isActive;
    private int memberType;

    static {
        MemberBriefInfo$a memberBriefInfo$a = new MemberBriefInfo$a();
        CREATOR = memberBriefInfo$a;
        $stable = 8;
    }

    public MemberBriefInfo(boolean bl, int n8, String string2) {
        Intrinsics.h(string2, "expiryDate");
        this.isActive = bl;
        this.memberType = n8;
        this.expiryDate = string2;
    }

    public static /* synthetic */ MemberBriefInfo copy$default(MemberBriefInfo memberBriefInfo, boolean bl, int n8, String string2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            bl = memberBriefInfo.isActive;
        }
        if ((n10 = n9 & 2) != 0) {
            n8 = memberBriefInfo.memberType;
        }
        if ((n9 &= 4) != 0) {
            string2 = memberBriefInfo.expiryDate;
        }
        return memberBriefInfo.copy(bl, n8, string2);
    }

    public final boolean component1() {
        return this.isActive;
    }

    public final int component2() {
        return this.memberType;
    }

    public final String component3() {
        return this.expiryDate;
    }

    public final MemberBriefInfo copy(boolean bl, int n8, String string2) {
        Intrinsics.h(string2, "expiryDate");
        MemberBriefInfo memberBriefInfo = new MemberBriefInfo(bl, n8, string2);
        return memberBriefInfo;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof MemberBriefInfo;
        if (n8 == 0) {
            return false;
        }
        object = (MemberBriefInfo)object;
        n8 = this.isActive;
        int n9 = ((MemberBriefInfo)object).isActive;
        if (n8 != n9) {
            return false;
        }
        n8 = this.memberType;
        n9 = ((MemberBriefInfo)object).memberType;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.expiryDate;
        object = ((MemberBriefInfo)object).expiryDate;
        boolean bl2 = Intrinsics.c(string2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final String getExpiryDate() {
        return this.expiryDate;
    }

    public final int getMemberType() {
        return this.memberType;
    }

    public int hashCode() {
        int n8 = e.a(this.isActive) * 31;
        int n9 = this.memberType;
        n8 = (n8 + n9) * 31;
        n9 = this.expiryDate.hashCode();
        return n8 + n9;
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public final void setActive(boolean bl) {
        this.isActive = bl;
    }

    public final void setExpiryDate(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.expiryDate = string2;
    }

    public final void setMemberType(int n8) {
        this.memberType = n8;
    }

    public String toString() {
        boolean bl = this.isActive;
        int n8 = this.memberType;
        String string2 = this.expiryDate;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberBriefInfo(isActive=");
        stringBuilder.append(bl);
        stringBuilder.append(", memberType=");
        stringBuilder.append(n8);
        stringBuilder.append(", expiryDate=");
        stringBuilder.append(string2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.isActive ? 1 : 0;
        parcel.writeInt(n8);
        n8 = this.memberType;
        parcel.writeInt(n8);
        String string2 = this.expiryDate;
        parcel.writeString(string2);
    }
}

