/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.download;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.db.download.VipInfo$a;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class VipInfo
implements Parcelable,
Serializable {
    public static final Parcelable.Creator CREATOR;
    private Integer freeEpisodeCount;
    private String memberIcon;
    private Integer previewSeconds;
    private Integer requireMemberType;

    static {
        VipInfo$a vipInfo$a = new VipInfo$a();
        CREATOR = vipInfo$a;
    }

    public VipInfo(Integer n8, String string2, Integer n9, Integer n10) {
        this.requireMemberType = n8;
        this.memberIcon = string2;
        this.previewSeconds = n9;
        this.freeEpisodeCount = n10;
    }

    public static /* synthetic */ VipInfo copy$default(VipInfo vipInfo, Integer n8, String string2, Integer n9, Integer n10, int n11, Object object) {
        int n12 = n11 & 1;
        if (n12 != 0) {
            n8 = vipInfo.requireMemberType;
        }
        if ((n12 = n11 & 2) != 0) {
            string2 = vipInfo.memberIcon;
        }
        if ((n12 = n11 & 4) != 0) {
            n9 = vipInfo.previewSeconds;
        }
        if ((n11 &= 8) != 0) {
            n10 = vipInfo.freeEpisodeCount;
        }
        return vipInfo.copy(n8, string2, n9, n10);
    }

    public final Integer component1() {
        return this.requireMemberType;
    }

    public final String component2() {
        return this.memberIcon;
    }

    public final Integer component3() {
        return this.previewSeconds;
    }

    public final Integer component4() {
        return this.freeEpisodeCount;
    }

    public final VipInfo copy(Integer n8, String string2, Integer n9, Integer n10) {
        VipInfo vipInfo = new VipInfo(n8, string2, n9, n10);
        return vipInfo;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof VipInfo;
        if (!bl2) {
            return false;
        }
        object = (VipInfo)object;
        Object object2 = this.requireMemberType;
        Object object3 = ((VipInfo)object).requireMemberType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.memberIcon;
        object3 = ((VipInfo)object).memberIcon;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.previewSeconds;
        object3 = ((VipInfo)object).previewSeconds;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.freeEpisodeCount;
        object = ((VipInfo)object).freeEpisodeCount;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getFreeEpisodeCount() {
        return this.freeEpisodeCount;
    }

    public final String getMemberIcon() {
        return this.memberIcon;
    }

    public final Integer getPreviewSeconds() {
        return this.previewSeconds;
    }

    public final Integer getRequireMemberType() {
        return this.requireMemberType;
    }

    public int hashCode() {
        int n8;
        int n9;
        Integer n10 = this.requireMemberType;
        int n11 = 0;
        if (n10 == null) {
            n9 = 0;
            n10 = null;
        } else {
            n9 = ((Object)n10).hashCode();
        }
        n9 *= 31;
        Object object = this.memberIcon;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.previewSeconds;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.freeEpisodeCount;
        if (object != null) {
            n11 = object.hashCode();
        }
        return n9 + n11;
    }

    public final void setFreeEpisodeCount(Integer n8) {
        this.freeEpisodeCount = n8;
    }

    public final void setMemberIcon(String string2) {
        this.memberIcon = string2;
    }

    public final void setPreviewSeconds(Integer n8) {
        this.previewSeconds = n8;
    }

    public final void setRequireMemberType(Integer n8) {
        this.requireMemberType = n8;
    }

    public String toString() {
        Integer n8 = this.requireMemberType;
        String string2 = this.memberIcon;
        Integer n9 = this.previewSeconds;
        Integer n10 = this.freeEpisodeCount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("VipInfo(requireMemberType=");
        stringBuilder.append(n8);
        stringBuilder.append(", memberIcon=");
        stringBuilder.append(string2);
        stringBuilder.append(", previewSeconds=");
        stringBuilder.append(n9);
        stringBuilder.append(", freeEpisodeCount=");
        stringBuilder.append(n10);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.requireMemberType;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.memberIcon;
        parcel.writeString((String)object);
        object = this.previewSeconds;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.freeEpisodeCount;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
    }
}

