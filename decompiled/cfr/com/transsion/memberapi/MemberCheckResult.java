/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.MemberCheckResult$a;
import com.transsion.memberapi.MemberRights;
import com.transsion.memberapi.ThreeInOnePopup;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MemberCheckResult
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String currency;
    private String interceptType;
    private String inviteH5Url;
    private String inviteRewardDays;
    private Boolean isPassed;
    private String memberPrice;
    private List memberRights;
    private Integer multiDownloadLimit;
    private String pointUrl;
    private final ThreeInOnePopup threeInOnePopup;
    private List vipAdScenes;
    private Boolean vipEnable;
    private Boolean vipPayEnable;

    static {
        MemberCheckResult$a memberCheckResult$a = new MemberCheckResult$a();
        CREATOR = memberCheckResult$a;
    }

    public MemberCheckResult() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, 8191, null);
    }

    public MemberCheckResult(Boolean bl, String string2, String string3, String string4, List list2, Boolean bl2, Boolean bl3, Integer n8, String string5, String string6, String string7, List list3, ThreeInOnePopup threeInOnePopup) {
        this.isPassed = bl;
        this.interceptType = string2;
        this.memberPrice = string3;
        this.currency = string4;
        this.memberRights = list2;
        this.vipEnable = bl2;
        this.vipPayEnable = bl3;
        this.multiDownloadLimit = n8;
        this.inviteRewardDays = string5;
        this.inviteH5Url = string6;
        this.pointUrl = string7;
        this.vipAdScenes = list3;
        this.threeInOnePopup = threeInOnePopup;
    }

    public /* synthetic */ MemberCheckResult(Boolean object, String object2, String string2, String string3, List object3, Boolean object4, Boolean bl, Integer comparable, String object5, String string4, String string5, List object6, ThreeInOnePopup object7, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        List list2;
        String string6;
        String string7;
        String string8;
        Integer n9;
        Boolean bl2;
        Boolean bl3;
        List list3;
        String string9;
        String string10;
        String string11;
        Boolean bl4;
        int n10 = n8;
        int n11 = n8 & 1;
        ThreeInOnePopup threeInOnePopup = null;
        if (n11 != 0) {
            n11 = 0;
            bl4 = null;
        } else {
            bl4 = object;
        }
        int n12 = n10 & 2;
        if (n12 != 0) {
            n12 = 0;
            string11 = null;
        } else {
            string11 = object2;
        }
        int n13 = n10 & 4;
        if (n13 != 0) {
            n13 = 0;
            string10 = null;
        } else {
            string10 = string2;
        }
        int n14 = n10 & 8;
        if (n14 != 0) {
            n14 = 0;
            string9 = null;
        } else {
            string9 = string3;
        }
        int n15 = n10 & 0x10;
        if (n15 != 0) {
            n15 = 0;
            list3 = null;
        } else {
            list3 = object3;
        }
        int n16 = n10 & 0x20;
        if (n16 != 0) {
            n16 = 0;
            bl3 = null;
        } else {
            bl3 = object4;
        }
        int n17 = n10 & 0x40;
        if (n17 != 0) {
            n17 = 0;
            bl2 = null;
        } else {
            bl2 = bl;
        }
        int n18 = n10 & 0x80;
        if (n18 != 0) {
            n18 = 0;
            n9 = null;
        } else {
            n9 = comparable;
        }
        int n19 = n10 & 0x100;
        if (n19 != 0) {
            n19 = 0;
            string8 = null;
        } else {
            string8 = object5;
        }
        int n20 = n10 & 0x200;
        if (n20 != 0) {
            n20 = 0;
            string7 = null;
        } else {
            string7 = string4;
        }
        int n21 = n10 & 0x400;
        if (n21 != 0) {
            n21 = 0;
            string6 = null;
        } else {
            string6 = string5;
        }
        int n22 = n10 & 0x800;
        if (n22 != 0) {
            n22 = 0;
            list2 = null;
        } else {
            list2 = object6;
        }
        if ((n10 &= 0x1000) == 0) {
            threeInOnePopup = object7;
        }
        object = this;
        object2 = bl4;
        string2 = string11;
        string3 = string10;
        object3 = string9;
        object4 = list3;
        bl = bl3;
        comparable = bl2;
        object5 = n9;
        string4 = string8;
        string5 = string7;
        object6 = string6;
        object7 = list2;
        this(bl4, string11, string10, string9, list3, bl3, bl2, n9, string8, string7, string6, list2, threeInOnePopup);
    }

    public static /* synthetic */ MemberCheckResult copy$default(MemberCheckResult memberCheckResult, Boolean bl, String string2, String string3, String string4, List list2, Boolean bl2, Boolean bl3, Integer n8, String string5, String string6, String string7, List list3, ThreeInOnePopup threeInOnePopup, int n9, Object object) {
        MemberCheckResult memberCheckResult2 = memberCheckResult;
        int n10 = n9;
        int n11 = n9 & 1;
        Boolean bl4 = n11 != 0 ? memberCheckResult.isPassed : bl;
        int n12 = n10 & 2;
        String string8 = n12 != 0 ? memberCheckResult2.interceptType : string2;
        int n13 = n10 & 4;
        String string9 = n13 != 0 ? memberCheckResult2.memberPrice : string3;
        int n14 = n10 & 8;
        String string10 = n14 != 0 ? memberCheckResult2.currency : string4;
        int n15 = n10 & 0x10;
        List list4 = n15 != 0 ? memberCheckResult2.memberRights : list2;
        int n16 = n10 & 0x20;
        Boolean bl5 = n16 != 0 ? memberCheckResult2.vipEnable : bl2;
        int n17 = n10 & 0x40;
        Boolean bl6 = n17 != 0 ? memberCheckResult2.vipPayEnable : bl3;
        int n18 = n10 & 0x80;
        Integer n19 = n18 != 0 ? memberCheckResult2.multiDownloadLimit : n8;
        int n20 = n10 & 0x100;
        String string11 = n20 != 0 ? memberCheckResult2.inviteRewardDays : string5;
        int n21 = n10 & 0x200;
        String string12 = n21 != 0 ? memberCheckResult2.inviteH5Url : string6;
        int n22 = n10 & 0x400;
        String string13 = n22 != 0 ? memberCheckResult2.pointUrl : string7;
        int n23 = n10 & 0x800;
        List list5 = n23 != 0 ? memberCheckResult2.vipAdScenes : list3;
        ThreeInOnePopup threeInOnePopup2 = (n10 &= 0x1000) != 0 ? memberCheckResult2.threeInOnePopup : threeInOnePopup;
        bl = bl4;
        string2 = string8;
        string3 = string9;
        string4 = string10;
        list2 = list4;
        bl2 = bl5;
        bl3 = bl6;
        n8 = n19;
        string5 = string11;
        string6 = string12;
        string7 = string13;
        list3 = list5;
        threeInOnePopup = threeInOnePopup2;
        return memberCheckResult.copy(bl4, string8, string9, string10, list4, bl5, bl6, n19, string11, string12, string13, list5, threeInOnePopup2);
    }

    public final Boolean component1() {
        return this.isPassed;
    }

    public final String component10() {
        return this.inviteH5Url;
    }

    public final String component11() {
        return this.pointUrl;
    }

    public final List component12() {
        return this.vipAdScenes;
    }

    public final ThreeInOnePopup component13() {
        return this.threeInOnePopup;
    }

    public final String component2() {
        return this.interceptType;
    }

    public final String component3() {
        return this.memberPrice;
    }

    public final String component4() {
        return this.currency;
    }

    public final List component5() {
        return this.memberRights;
    }

    public final Boolean component6() {
        return this.vipEnable;
    }

    public final Boolean component7() {
        return this.vipPayEnable;
    }

    public final Integer component8() {
        return this.multiDownloadLimit;
    }

    public final String component9() {
        return this.inviteRewardDays;
    }

    public final MemberCheckResult copy(Boolean bl, String string2, String string3, String string4, List list2, Boolean bl2, Boolean bl3, Integer n8, String string5, String string6, String string7, List list3, ThreeInOnePopup threeInOnePopup) {
        MemberCheckResult memberCheckResult = new MemberCheckResult(bl, string2, string3, string4, list2, bl2, bl3, n8, string5, string6, string7, list3, threeInOnePopup);
        return memberCheckResult;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MemberCheckResult;
        if (!bl2) {
            return false;
        }
        object = (MemberCheckResult)object;
        Object object2 = this.isPassed;
        Object object3 = ((MemberCheckResult)object).isPassed;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.interceptType;
        object3 = ((MemberCheckResult)object).interceptType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.memberPrice;
        object3 = ((MemberCheckResult)object).memberPrice;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.currency;
        object3 = ((MemberCheckResult)object).currency;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.memberRights;
        object3 = ((MemberCheckResult)object).memberRights;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.vipEnable;
        object3 = ((MemberCheckResult)object).vipEnable;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.vipPayEnable;
        object3 = ((MemberCheckResult)object).vipPayEnable;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.multiDownloadLimit;
        object3 = ((MemberCheckResult)object).multiDownloadLimit;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.inviteRewardDays;
        object3 = ((MemberCheckResult)object).inviteRewardDays;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.inviteH5Url;
        object3 = ((MemberCheckResult)object).inviteH5Url;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.pointUrl;
        object3 = ((MemberCheckResult)object).pointUrl;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.vipAdScenes;
        object3 = ((MemberCheckResult)object).vipAdScenes;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.threeInOnePopup;
        object = ((MemberCheckResult)object).threeInOnePopup;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCurrency() {
        return this.currency;
    }

    public final String getInterceptType() {
        return this.interceptType;
    }

    public final String getInviteH5Url() {
        return this.inviteH5Url;
    }

    public final String getInviteRewardDays() {
        return this.inviteRewardDays;
    }

    public final String getMemberPrice() {
        return this.memberPrice;
    }

    public final List getMemberRights() {
        return this.memberRights;
    }

    public final Integer getMultiDownloadLimit() {
        return this.multiDownloadLimit;
    }

    public final String getPointUrl() {
        return this.pointUrl;
    }

    public final ThreeInOnePopup getThreeInOnePopup() {
        return this.threeInOnePopup;
    }

    public final List getVipAdScenes() {
        return this.vipAdScenes;
    }

    public final Boolean getVipEnable() {
        return this.vipEnable;
    }

    public final Boolean getVipPayEnable() {
        return this.vipPayEnable;
    }

    public int hashCode() {
        int n8;
        int n9;
        Boolean bl = this.isPassed;
        int n10 = 0;
        if (bl == null) {
            n9 = 0;
            bl = null;
        } else {
            n9 = ((Object)bl).hashCode();
        }
        n9 *= 31;
        Object object = this.interceptType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.memberPrice;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.currency;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.memberRights;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.vipEnable;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.vipPayEnable;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.multiDownloadLimit;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.inviteRewardDays;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.inviteH5Url;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.pointUrl;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.vipAdScenes;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.threeInOnePopup;
        if (object != null) {
            n10 = ((ThreeInOnePopup)object).hashCode();
        }
        return n9 + n10;
    }

    public final Boolean isPassed() {
        return this.isPassed;
    }

    public final void setCurrency(String string2) {
        this.currency = string2;
    }

    public final void setInterceptType(String string2) {
        this.interceptType = string2;
    }

    public final void setInviteH5Url(String string2) {
        this.inviteH5Url = string2;
    }

    public final void setInviteRewardDays(String string2) {
        this.inviteRewardDays = string2;
    }

    public final void setMemberPrice(String string2) {
        this.memberPrice = string2;
    }

    public final void setMemberRights(List list2) {
        this.memberRights = list2;
    }

    public final void setMultiDownloadLimit(Integer n8) {
        this.multiDownloadLimit = n8;
    }

    public final void setPassed(Boolean bl) {
        this.isPassed = bl;
    }

    public final void setPointUrl(String string2) {
        this.pointUrl = string2;
    }

    public final void setVipAdScenes(List list2) {
        this.vipAdScenes = list2;
    }

    public final void setVipEnable(Boolean bl) {
        this.vipEnable = bl;
    }

    public final void setVipPayEnable(Boolean bl) {
        this.vipPayEnable = bl;
    }

    public String toString() {
        Boolean bl = this.isPassed;
        String string2 = this.interceptType;
        String string3 = this.memberPrice;
        String string4 = this.currency;
        List list2 = this.memberRights;
        Boolean bl2 = this.vipEnable;
        Boolean bl3 = this.vipPayEnable;
        Integer n8 = this.multiDownloadLimit;
        String string5 = this.inviteRewardDays;
        String string6 = this.inviteH5Url;
        String string7 = this.pointUrl;
        List list3 = this.vipAdScenes;
        ThreeInOnePopup threeInOnePopup = this.threeInOnePopup;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberCheckResult(isPassed=");
        stringBuilder.append(bl);
        stringBuilder.append(", interceptType=");
        stringBuilder.append(string2);
        stringBuilder.append(", memberPrice=");
        stringBuilder.append(string3);
        stringBuilder.append(", currency=");
        stringBuilder.append(string4);
        stringBuilder.append(", memberRights=");
        stringBuilder.append(list2);
        stringBuilder.append(", vipEnable=");
        stringBuilder.append(bl2);
        stringBuilder.append(", vipPayEnable=");
        stringBuilder.append(bl3);
        stringBuilder.append(", multiDownloadLimit=");
        stringBuilder.append(n8);
        stringBuilder.append(", inviteRewardDays=");
        stringBuilder.append(string5);
        stringBuilder.append(", inviteH5Url=");
        stringBuilder.append(string6);
        stringBuilder.append(", pointUrl=");
        stringBuilder.append(string7);
        stringBuilder.append(", vipAdScenes=");
        stringBuilder.append(list3);
        stringBuilder.append(", threeInOnePopup=");
        stringBuilder.append(threeInOnePopup);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.isPassed;
        int n10 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            int n9 = ((Boolean)object).booleanValue();
            parcel.writeInt(n9);
        }
        object = this.interceptType;
        parcel.writeString((String)object);
        object = this.memberPrice;
        parcel.writeString((String)object);
        object = this.currency;
        parcel.writeString((String)object);
        object = this.memberRights;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            int n9 = object.size();
            parcel.writeInt(n9);
            object = object.iterator();
            while ((n9 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                MemberRights memberRights = (MemberRights)object.next();
                memberRights.writeToParcel(parcel, n8);
            }
        }
        object = this.vipEnable;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            int n11 = ((Boolean)object).booleanValue();
            parcel.writeInt(n11);
        }
        object = this.vipPayEnable;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            int n12 = ((Boolean)object).booleanValue();
            parcel.writeInt(n12);
        }
        object = this.multiDownloadLimit;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            int n13 = (Integer)object;
            parcel.writeInt(n13);
        }
        object = this.inviteRewardDays;
        parcel.writeString((String)object);
        object = this.inviteH5Url;
        parcel.writeString((String)object);
        object = this.pointUrl;
        parcel.writeString((String)object);
        object = this.vipAdScenes;
        parcel.writeStringList((List<String>)object);
        object = this.threeInOnePopup;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            ((ThreeInOnePopup)object).writeToParcel(parcel, n8);
        }
    }
}

