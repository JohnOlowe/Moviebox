/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.lottery.LotteryUserActivityInfoActivityBean$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryUserActivityInfoActivityBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String attendRule;
    private final String attendUserNum;
    private final String endTime;
    private final String id;
    private final String link;
    private final String name;
    private final String startTime;
    private final Integer status;

    static {
        LotteryUserActivityInfoActivityBean$a lotteryUserActivityInfoActivityBean$a = new LotteryUserActivityInfoActivityBean$a();
        CREATOR = lotteryUserActivityInfoActivityBean$a;
    }

    public LotteryUserActivityInfoActivityBean() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    public LotteryUserActivityInfoActivityBean(String string2, String string3, Integer n8, String string4, String string5, String string6, String string7, String string8) {
        this.id = string2;
        this.name = string3;
        this.status = n8;
        this.startTime = string4;
        this.endTime = string5;
        this.attendUserNum = string6;
        this.link = string7;
        this.attendRule = string8;
    }

    public /* synthetic */ LotteryUserActivityInfoActivityBean(String object, String string2, Integer object2, String object3, String string3, String string4, String string5, String string6, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        String string7;
        String string8;
        String string9;
        String string10;
        Integer n9;
        String string11;
        String string12;
        int n10 = n8;
        int n11 = n8 & 1;
        String string13 = null;
        if (n11 != 0) {
            n11 = 0;
            string12 = null;
        } else {
            string12 = object;
        }
        int n12 = n10 & 2;
        if (n12 != 0) {
            n12 = 0;
            string11 = null;
        } else {
            string11 = string2;
        }
        int n13 = n10 & 4;
        if (n13 != 0) {
            n13 = 0;
            n9 = null;
        } else {
            n9 = object2;
        }
        int n14 = n10 & 8;
        if (n14 != 0) {
            n14 = 0;
            string10 = null;
        } else {
            string10 = object3;
        }
        int n15 = n10 & 0x10;
        if (n15 != 0) {
            n15 = 0;
            string9 = null;
        } else {
            string9 = string3;
        }
        int n16 = n10 & 0x20;
        if (n16 != 0) {
            n16 = 0;
            string8 = null;
        } else {
            string8 = string4;
        }
        int n17 = n10 & 0x40;
        if (n17 != 0) {
            n17 = 0;
            string7 = null;
        } else {
            string7 = string5;
        }
        if ((n10 &= 0x80) == 0) {
            string13 = string6;
        }
        object = this;
        string2 = string12;
        object2 = string11;
        object3 = n9;
        string3 = string10;
        string4 = string9;
        string5 = string8;
        string6 = string7;
        this(string12, string11, n9, string10, string9, string8, string7, string13);
    }

    public static /* synthetic */ LotteryUserActivityInfoActivityBean copy$default(LotteryUserActivityInfoActivityBean lotteryUserActivityInfoActivityBean, String string2, String string3, Integer n8, String string4, String string5, String string6, String string7, String string8, int n9, Object object) {
        LotteryUserActivityInfoActivityBean lotteryUserActivityInfoActivityBean2 = lotteryUserActivityInfoActivityBean;
        int n10 = n9;
        int n11 = n9 & 1;
        String string9 = n11 != 0 ? lotteryUserActivityInfoActivityBean.id : string2;
        int n12 = n10 & 2;
        String string10 = n12 != 0 ? lotteryUserActivityInfoActivityBean2.name : string3;
        int n13 = n10 & 4;
        Integer n14 = n13 != 0 ? lotteryUserActivityInfoActivityBean2.status : n8;
        int n15 = n10 & 8;
        String string11 = n15 != 0 ? lotteryUserActivityInfoActivityBean2.startTime : string4;
        int n16 = n10 & 0x10;
        String string12 = n16 != 0 ? lotteryUserActivityInfoActivityBean2.endTime : string5;
        int n17 = n10 & 0x20;
        String string13 = n17 != 0 ? lotteryUserActivityInfoActivityBean2.attendUserNum : string6;
        int n18 = n10 & 0x40;
        String string14 = n18 != 0 ? lotteryUserActivityInfoActivityBean2.link : string7;
        String string15 = (n10 &= 0x80) != 0 ? lotteryUserActivityInfoActivityBean2.attendRule : string8;
        string2 = string9;
        string3 = string10;
        n8 = n14;
        string4 = string11;
        string5 = string12;
        string6 = string13;
        string7 = string14;
        string8 = string15;
        return lotteryUserActivityInfoActivityBean.copy(string9, string10, n14, string11, string12, string13, string14, string15);
    }

    public final String component1() {
        return this.id;
    }

    public final String component2() {
        return this.name;
    }

    public final Integer component3() {
        return this.status;
    }

    public final String component4() {
        return this.startTime;
    }

    public final String component5() {
        return this.endTime;
    }

    public final String component6() {
        return this.attendUserNum;
    }

    public final String component7() {
        return this.link;
    }

    public final String component8() {
        return this.attendRule;
    }

    public final LotteryUserActivityInfoActivityBean copy(String string2, String string3, Integer n8, String string4, String string5, String string6, String string7, String string8) {
        LotteryUserActivityInfoActivityBean lotteryUserActivityInfoActivityBean = new LotteryUserActivityInfoActivityBean(string2, string3, n8, string4, string5, string6, string7, string8);
        return lotteryUserActivityInfoActivityBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LotteryUserActivityInfoActivityBean;
        if (!bl2) {
            return false;
        }
        object = (LotteryUserActivityInfoActivityBean)object;
        Object object2 = this.id;
        Object object3 = ((LotteryUserActivityInfoActivityBean)object).id;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.name;
        object3 = ((LotteryUserActivityInfoActivityBean)object).name;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.status;
        object3 = ((LotteryUserActivityInfoActivityBean)object).status;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.startTime;
        object3 = ((LotteryUserActivityInfoActivityBean)object).startTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.endTime;
        object3 = ((LotteryUserActivityInfoActivityBean)object).endTime;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.attendUserNum;
        object3 = ((LotteryUserActivityInfoActivityBean)object).attendUserNum;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.link;
        object3 = ((LotteryUserActivityInfoActivityBean)object).link;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.attendRule;
        object = ((LotteryUserActivityInfoActivityBean)object).attendRule;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getAttendRule() {
        return this.attendRule;
    }

    public final String getAttendUserNum() {
        return this.attendUserNum;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final String getId() {
        return this.id;
    }

    public final String getLink() {
        return this.link;
    }

    public final String getName() {
        return this.name;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public final Integer getStatus() {
        return this.status;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.id;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.name;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.status;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.startTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.endTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.attendUserNum;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.link;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.attendRule;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.id;
        String string3 = this.name;
        Integer n8 = this.status;
        String string4 = this.startTime;
        String string5 = this.endTime;
        String string6 = this.attendUserNum;
        String string7 = this.link;
        String string8 = this.attendRule;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LotteryUserActivityInfoActivityBean(id=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", status=");
        stringBuilder.append(n8);
        stringBuilder.append(", startTime=");
        stringBuilder.append(string4);
        stringBuilder.append(", endTime=");
        stringBuilder.append(string5);
        stringBuilder.append(", attendUserNum=");
        stringBuilder.append(string6);
        stringBuilder.append(", link=");
        stringBuilder.append(string7);
        stringBuilder.append(", attendRule=");
        stringBuilder.append(string8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.id;
        parcel.writeString((String)object);
        object = this.name;
        parcel.writeString((String)object);
        object = this.status;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            n8 = (Integer)object;
        }
        parcel.writeInt(n8);
        object = this.startTime;
        parcel.writeString((String)object);
        object = this.endTime;
        parcel.writeString((String)object);
        object = this.attendUserNum;
        parcel.writeString((String)object);
        object = this.link;
        parcel.writeString((String)object);
        object = this.attendRule;
        parcel.writeString((String)object);
    }
}

