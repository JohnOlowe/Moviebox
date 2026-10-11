/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.db.pslink;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.db.pslink.PsLinkAdPlan$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PsLinkAdPlan
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String adSource;
    private Integer clickMax;
    private int clickedTimes;
    private String extAdSlot;
    private int id;
    private int isOffer;
    private String nonId;
    private String psInfoJson;
    private String psLinkAdInfoStr;
    private String psPlanId;
    private int rank;
    private String showDate;
    private String showHours;
    private Integer showMax;
    private int showedTimes;
    private Long updateTimestamp;

    static {
        PsLinkAdPlan$a psLinkAdPlan$a = new PsLinkAdPlan$a();
        CREATOR = psLinkAdPlan$a;
    }

    public PsLinkAdPlan(int n8, String string2, String string3, String string4, int n9, String string5, String string6, String string7, Long l8, Integer n10, Integer n11, String string8, int n12, int n13, String string9, int n14) {
        Intrinsics.h(string2, "nonId");
        Intrinsics.h(string3, "adSource");
        Intrinsics.h(string4, "extAdSlot");
        this.id = n8;
        this.nonId = string2;
        this.adSource = string3;
        this.extAdSlot = string4;
        this.rank = n9;
        this.psPlanId = string5;
        this.psLinkAdInfoStr = string6;
        this.psInfoJson = string7;
        this.updateTimestamp = l8;
        this.showMax = n10;
        this.clickMax = n11;
        this.showHours = string8;
        this.showedTimes = n12;
        this.clickedTimes = n13;
        this.showDate = string9;
        this.isOffer = n14;
    }

    public /* synthetic */ PsLinkAdPlan(int n8, String string2, String string3, String string4, int n9, String string5, String string6, String string7, Long l8, Integer n10, Integer n11, String string8, int n12, int n13, String string9, int n14, int n15, DefaultConstructorMarker defaultConstructorMarker) {
        int n16 = n15;
        int n17 = n15 & 0x10;
        int n18 = n17 != 0 ? 0 : n9;
        n17 = n16 & 0x20;
        String string10 = n17 != 0 ? null : string5;
        n17 = n16 & 0x40;
        String string11 = n17 != 0 ? null : string6;
        n17 = n16 & 0x80;
        String string12 = n17 != 0 ? null : string7;
        n17 = n16 & 0x100;
        Long l9 = n17 != 0 ? null : l8;
        n17 = n16 & 0x200;
        Integer n19 = n17 != 0 ? null : n10;
        n17 = n16 & 0x400;
        Integer n20 = n17 != 0 ? null : n11;
        n17 = n16 & 0x800;
        String string13 = n17 != 0 ? null : string8;
        n17 = n16 & 0x1000;
        int n21 = n17 != 0 ? 0 : n12;
        n17 = n16 & 0x2000;
        int n22 = n17 != 0 ? 0 : n13;
        String string14 = (n16 &= 0x4000) != 0 ? null : string9;
        this(n8, string2, string3, string4, n18, string10, string11, string12, l9, n19, n20, string13, n21, n22, string14, n14);
    }

    public static /* synthetic */ PsLinkAdPlan copy$default(PsLinkAdPlan psLinkAdPlan, int n8, String string2, String string3, String string4, int n9, String string5, String string6, String string7, Long l8, Integer n10, Integer n11, String string8, int n12, int n13, String string9, int n14, int n15, Object object) {
        PsLinkAdPlan psLinkAdPlan2 = psLinkAdPlan;
        int n16 = n15;
        int n17 = n15 & 1;
        n17 = n17 != 0 ? psLinkAdPlan.id : n8;
        int n18 = n16 & 2;
        String string10 = n18 != 0 ? psLinkAdPlan2.nonId : string2;
        int n19 = n16 & 4;
        String string11 = n19 != 0 ? psLinkAdPlan2.adSource : string3;
        int n20 = n16 & 8;
        String string12 = n20 != 0 ? psLinkAdPlan2.extAdSlot : string4;
        int n21 = n16 & 0x10;
        n21 = n21 != 0 ? psLinkAdPlan2.rank : n9;
        int n22 = n16 & 0x20;
        String string13 = n22 != 0 ? psLinkAdPlan2.psPlanId : string5;
        int n23 = n16 & 0x40;
        String string14 = n23 != 0 ? psLinkAdPlan2.psLinkAdInfoStr : string6;
        int n24 = n16 & 0x80;
        String string15 = n24 != 0 ? psLinkAdPlan2.psInfoJson : string7;
        int n25 = n16 & 0x100;
        Long l9 = n25 != 0 ? psLinkAdPlan2.updateTimestamp : l8;
        int n26 = n16 & 0x200;
        Integer n27 = n26 != 0 ? psLinkAdPlan2.showMax : n10;
        int n28 = n16 & 0x400;
        Integer n29 = n28 != 0 ? psLinkAdPlan2.clickMax : n11;
        int n30 = n16 & 0x800;
        String string16 = n30 != 0 ? psLinkAdPlan2.showHours : string8;
        int n31 = n16 & 0x1000;
        n31 = n31 != 0 ? psLinkAdPlan2.showedTimes : n12;
        int n32 = n16 & 0x2000;
        n32 = n32 != 0 ? psLinkAdPlan2.clickedTimes : n13;
        n13 = n32;
        n32 = n16 & 0x4000;
        String string17 = n32 != 0 ? psLinkAdPlan2.showDate : string9;
        int n33 = 32768;
        n16 = (n16 &= n33) != 0 ? psLinkAdPlan2.isOffer : n14;
        n8 = n17;
        string2 = string10;
        string3 = string11;
        string4 = string12;
        n9 = n21;
        string5 = string13;
        string6 = string14;
        string7 = string15;
        l8 = l9;
        n10 = n27;
        n11 = n29;
        string8 = string16;
        n12 = n31;
        string9 = string17;
        n14 = n16;
        return psLinkAdPlan.copy(n17, string10, string11, string12, n21, string13, string14, string15, l9, n27, n29, string16, n31, n13, string17, n16);
    }

    public final int component1() {
        return this.id;
    }

    public final Integer component10() {
        return this.showMax;
    }

    public final Integer component11() {
        return this.clickMax;
    }

    public final String component12() {
        return this.showHours;
    }

    public final int component13() {
        return this.showedTimes;
    }

    public final int component14() {
        return this.clickedTimes;
    }

    public final String component15() {
        return this.showDate;
    }

    public final int component16() {
        return this.isOffer;
    }

    public final String component2() {
        return this.nonId;
    }

    public final String component3() {
        return this.adSource;
    }

    public final String component4() {
        return this.extAdSlot;
    }

    public final int component5() {
        return this.rank;
    }

    public final String component6() {
        return this.psPlanId;
    }

    public final String component7() {
        return this.psLinkAdInfoStr;
    }

    public final String component8() {
        return this.psInfoJson;
    }

    public final Long component9() {
        return this.updateTimestamp;
    }

    public final PsLinkAdPlan copy(int n8, String string2, String string3, String string4, int n9, String string5, String string6, String string7, Long l8, Integer n10, Integer n11, String string8, int n12, int n13, String string9, int n14) {
        Intrinsics.h(string2, "nonId");
        Intrinsics.h(string3, "adSource");
        Intrinsics.h(string4, "extAdSlot");
        PsLinkAdPlan psLinkAdPlan = new PsLinkAdPlan(n8, string2, string3, string4, n9, string5, string6, string7, l8, n10, n11, string8, n12, n13, string9, n14);
        return psLinkAdPlan;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof PsLinkAdPlan;
        if (n8 == 0) {
            return false;
        }
        object = (PsLinkAdPlan)object;
        n8 = this.id;
        int n9 = ((PsLinkAdPlan)object).id;
        if (n8 != n9) {
            return false;
        }
        Object object2 = this.nonId;
        Object object3 = ((PsLinkAdPlan)object).nonId;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.adSource;
        object3 = ((PsLinkAdPlan)object).adSource;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.extAdSlot;
        object3 = ((PsLinkAdPlan)object).extAdSlot;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.rank;
        n9 = ((PsLinkAdPlan)object).rank;
        if (n8 != n9) {
            return false;
        }
        object2 = this.psPlanId;
        object3 = ((PsLinkAdPlan)object).psPlanId;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.psLinkAdInfoStr;
        object3 = ((PsLinkAdPlan)object).psLinkAdInfoStr;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.psInfoJson;
        object3 = ((PsLinkAdPlan)object).psInfoJson;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.updateTimestamp;
        object3 = ((PsLinkAdPlan)object).updateTimestamp;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.showMax;
        object3 = ((PsLinkAdPlan)object).showMax;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.clickMax;
        object3 = ((PsLinkAdPlan)object).clickMax;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.showHours;
        object3 = ((PsLinkAdPlan)object).showHours;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.showedTimes;
        n9 = ((PsLinkAdPlan)object).showedTimes;
        if (n8 != n9) {
            return false;
        }
        n8 = this.clickedTimes;
        n9 = ((PsLinkAdPlan)object).clickedTimes;
        if (n8 != n9) {
            return false;
        }
        object2 = this.showDate;
        object3 = ((PsLinkAdPlan)object).showDate;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        n8 = this.isOffer;
        int n10 = ((PsLinkAdPlan)object).isOffer;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final String getAdSource() {
        return this.adSource;
    }

    public final Integer getClickMax() {
        return this.clickMax;
    }

    public final int getClickedTimes() {
        return this.clickedTimes;
    }

    public final String getExtAdSlot() {
        return this.extAdSlot;
    }

    public final int getId() {
        return this.id;
    }

    public final String getNonId() {
        return this.nonId;
    }

    public final String getPsInfoJson() {
        return this.psInfoJson;
    }

    public final String getPsLinkAdInfoStr() {
        return this.psLinkAdInfoStr;
    }

    public final String getPsPlanId() {
        return this.psPlanId;
    }

    public final int getRank() {
        return this.rank;
    }

    public final String getShowDate() {
        return this.showDate;
    }

    public final String getShowHours() {
        return this.showHours;
    }

    public final Integer getShowMax() {
        return this.showMax;
    }

    public final int getShowedTimes() {
        return this.showedTimes;
    }

    public final Long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    public int hashCode() {
        int n8 = this.id * 31;
        int n9 = this.nonId.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.adSource.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.extAdSlot.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.rank;
        n8 = (n8 + n9) * 31;
        Object object = this.psPlanId;
        int n10 = 0;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.psLinkAdInfoStr;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.psInfoJson;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.updateTimestamp;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = object.hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.showMax;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = object.hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.clickMax;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = object.hashCode();
        }
        n8 = (n8 + n9) * 31;
        object = this.showHours;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            n9 = ((String)object).hashCode();
        }
        n8 = (n8 + n9) * 31;
        n9 = this.showedTimes;
        n8 = (n8 + n9) * 31;
        n9 = this.clickedTimes;
        n8 = (n8 + n9) * 31;
        object = this.showDate;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        n8 = (n8 + n10) * 31;
        n9 = this.isOffer;
        return n8 + n9;
    }

    public final int isOffer() {
        return this.isOffer;
    }

    public final void setAdSource(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.adSource = string2;
    }

    public final void setClickMax(Integer n8) {
        this.clickMax = n8;
    }

    public final void setClickedTimes(int n8) {
        this.clickedTimes = n8;
    }

    public final void setExtAdSlot(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.extAdSlot = string2;
    }

    public final void setId(int n8) {
        this.id = n8;
    }

    public final void setNonId(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.nonId = string2;
    }

    public final void setOffer(int n8) {
        this.isOffer = n8;
    }

    public final void setPsInfoJson(String string2) {
        this.psInfoJson = string2;
    }

    public final void setPsLinkAdInfoStr(String string2) {
        this.psLinkAdInfoStr = string2;
    }

    public final void setPsPlanId(String string2) {
        this.psPlanId = string2;
    }

    public final void setRank(int n8) {
        this.rank = n8;
    }

    public final void setShowDate(String string2) {
        this.showDate = string2;
    }

    public final void setShowHours(String string2) {
        this.showHours = string2;
    }

    public final void setShowMax(Integer n8) {
        this.showMax = n8;
    }

    public final void setShowedTimes(int n8) {
        this.showedTimes = n8;
    }

    public final void setUpdateTimestamp(Long l8) {
        this.updateTimestamp = l8;
    }

    public String toString() {
        Object object = this;
        int n8 = this.id;
        String string2 = this.nonId;
        String string3 = this.adSource;
        String string4 = this.extAdSlot;
        int n9 = this.rank;
        String string5 = this.psPlanId;
        String string6 = this.psLinkAdInfoStr;
        String string7 = this.psInfoJson;
        Long l8 = this.updateTimestamp;
        Integer n10 = this.showMax;
        Integer n11 = this.clickMax;
        String string8 = this.showHours;
        int n12 = this.showedTimes;
        int n13 = this.clickedTimes;
        String string9 = this.showDate;
        int n14 = this.isOffer;
        object = new StringBuilder();
        ((StringBuilder)object).append("PsLinkAdPlan(id=");
        ((StringBuilder)object).append(n8);
        ((StringBuilder)object).append(", nonId=");
        ((StringBuilder)object).append(string2);
        ((StringBuilder)object).append(", adSource=");
        ((StringBuilder)object).append(string3);
        ((StringBuilder)object).append(", extAdSlot=");
        ((StringBuilder)object).append(string4);
        ((StringBuilder)object).append(", rank=");
        ((StringBuilder)object).append(n9);
        ((StringBuilder)object).append(", psPlanId=");
        ((StringBuilder)object).append(string5);
        ((StringBuilder)object).append(", psLinkAdInfoStr=");
        ((StringBuilder)object).append(string6);
        ((StringBuilder)object).append(", psInfoJson=");
        ((StringBuilder)object).append(string7);
        ((StringBuilder)object).append(", updateTimestamp=");
        ((StringBuilder)object).append(l8);
        ((StringBuilder)object).append(", showMax=");
        ((StringBuilder)object).append(n10);
        ((StringBuilder)object).append(", clickMax=");
        ((StringBuilder)object).append(n11);
        ((StringBuilder)object).append(", showHours=");
        ((StringBuilder)object).append(string8);
        ((StringBuilder)object).append(", showedTimes=");
        ((StringBuilder)object).append(n12);
        ((StringBuilder)object).append(", clickedTimes=");
        ((StringBuilder)object).append(n13);
        ((StringBuilder)object).append(", showDate=");
        ((StringBuilder)object).append(string9);
        ((StringBuilder)object).append(", isOffer=");
        n8 = n14;
        ((StringBuilder)object).append(n14);
        ((StringBuilder)object).append(")");
        return ((StringBuilder)object).toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.id;
        parcel.writeInt(n8);
        Object object = this.nonId;
        parcel.writeString((String)object);
        object = this.adSource;
        parcel.writeString((String)object);
        object = this.extAdSlot;
        parcel.writeString((String)object);
        n8 = this.rank;
        parcel.writeInt(n8);
        object = this.psPlanId;
        parcel.writeString((String)object);
        object = this.psLinkAdInfoStr;
        parcel.writeString((String)object);
        object = this.psInfoJson;
        parcel.writeString((String)object);
        object = this.updateTimestamp;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            long l8 = (Long)object;
            parcel.writeLong(l8);
        }
        object = this.showMax;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.clickMax;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.showHours;
        parcel.writeString((String)object);
        n8 = this.showedTimes;
        parcel.writeInt(n8);
        n8 = this.clickedTimes;
        parcel.writeInt(n8);
        object = this.showDate;
        parcel.writeString((String)object);
        n8 = this.isOffer;
        parcel.writeInt(n8);
    }
}

