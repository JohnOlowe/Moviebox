/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.member;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.db.member.MemberResolutionBean$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MemberResolutionBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final int ep;
    private Boolean isUnlock;
    private final int se;
    private final String subjectId;
    private Boolean vipResolutionTip;

    static {
        MemberResolutionBean$a memberResolutionBean$a = new MemberResolutionBean$a();
        CREATOR = memberResolutionBean$a;
    }

    public MemberResolutionBean(String string2, int n8, int n9, Boolean bl, Boolean bl2) {
        Intrinsics.h(string2, "subjectId");
        this.subjectId = string2;
        this.ep = n8;
        this.se = n9;
        this.vipResolutionTip = bl;
        this.isUnlock = bl2;
    }

    public /* synthetic */ MemberResolutionBean(String string2, int n8, int n9, Boolean bl, Boolean bl2, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 2;
        int n12 = n11 != 0 ? 0 : n8;
        n8 = n10 & 4;
        int n13 = n8 != 0 ? 0 : n9;
        n8 = n10 & 8;
        if (n8 != 0) {
            bl = Boolean.FALSE;
        }
        Boolean bl3 = bl;
        n8 = n10 & 0x10;
        if (n8 != 0) {
            bl2 = Boolean.FALSE;
        }
        this(string2, n12, n13, bl3, bl2);
    }

    public static /* synthetic */ MemberResolutionBean copy$default(MemberResolutionBean memberResolutionBean, String string2, int n8, int n9, Boolean bl, Boolean bl2, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            string2 = memberResolutionBean.subjectId;
        }
        if ((n11 = n10 & 2) != 0) {
            n8 = memberResolutionBean.ep;
        }
        n11 = n8;
        n8 = n10 & 4;
        if (n8 != 0) {
            n9 = memberResolutionBean.se;
        }
        int n12 = n9;
        n8 = n10 & 8;
        if (n8 != 0) {
            bl = memberResolutionBean.vipResolutionTip;
        }
        Boolean bl3 = bl;
        n8 = n10 & 0x10;
        if (n8 != 0) {
            bl2 = memberResolutionBean.isUnlock;
        }
        return memberResolutionBean.copy(string2, n11, n12, bl3, bl2);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final int component2() {
        return this.ep;
    }

    public final int component3() {
        return this.se;
    }

    public final Boolean component4() {
        return this.vipResolutionTip;
    }

    public final Boolean component5() {
        return this.isUnlock;
    }

    public final MemberResolutionBean copy(String string2, int n8, int n9, Boolean bl, Boolean bl2) {
        Intrinsics.h(string2, "subjectId");
        MemberResolutionBean memberResolutionBean = new MemberResolutionBean(string2, n8, n9, bl, bl2);
        return memberResolutionBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof MemberResolutionBean;
        if (n8 == 0) {
            return false;
        }
        object = (MemberResolutionBean)object;
        Object object2 = this.subjectId;
        Object object3 = ((MemberResolutionBean)object).subjectId;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.ep;
        int n9 = ((MemberResolutionBean)object).ep;
        if (n8 != n9) {
            return false;
        }
        n8 = this.se;
        n9 = ((MemberResolutionBean)object).se;
        if (n8 != n9) {
            return false;
        }
        object2 = this.vipResolutionTip;
        object3 = ((MemberResolutionBean)object).vipResolutionTip;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.isUnlock;
        object = ((MemberResolutionBean)object).isUnlock;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final int getEp() {
        return this.ep;
    }

    public final int getSe() {
        return this.se;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final Boolean getVipResolutionTip() {
        return this.vipResolutionTip;
    }

    public int hashCode() {
        String string2 = this.subjectId;
        int n8 = string2.hashCode() * 31;
        int n9 = this.ep;
        n8 = (n8 + n9) * 31;
        n9 = this.se;
        n8 = (n8 + n9) * 31;
        Boolean bl = this.vipResolutionTip;
        int n10 = 0;
        if (bl == null) {
            n9 = 0;
            bl = null;
        } else {
            n9 = ((Object)bl).hashCode();
        }
        n8 = (n8 + n9) * 31;
        bl = this.isUnlock;
        if (bl != null) {
            n10 = ((Object)bl).hashCode();
        }
        return n8 + n10;
    }

    public final Boolean isUnlock() {
        return this.isUnlock;
    }

    public final void setUnlock(Boolean bl) {
        this.isUnlock = bl;
    }

    public final void setVipResolutionTip(Boolean bl) {
        this.vipResolutionTip = bl;
    }

    public String toString() {
        String string2 = this.subjectId;
        int n8 = this.ep;
        int n9 = this.se;
        Boolean bl = this.vipResolutionTip;
        Boolean bl2 = this.isUnlock;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberResolutionBean(subjectId=");
        stringBuilder.append(string2);
        stringBuilder.append(", ep=");
        stringBuilder.append(n8);
        stringBuilder.append(", se=");
        stringBuilder.append(n9);
        stringBuilder.append(", vipResolutionTip=");
        stringBuilder.append(bl);
        stringBuilder.append(", isUnlock=");
        stringBuilder.append(bl2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.subjectId;
        parcel.writeString((String)object);
        n8 = this.ep;
        parcel.writeInt(n8);
        n8 = this.se;
        parcel.writeInt(n8);
        object = this.vipResolutionTip;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)object).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
        object = this.isUnlock;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)object).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
    }
}

