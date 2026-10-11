/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.MemberFeatureData$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MemberFeatureData
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final Integer basic;
    private final String featureIcon;
    private final String featureLink;
    private final String featureName;
    private final Integer pro;
    private final String superscript;

    static {
        MemberFeatureData$a memberFeatureData$a = new MemberFeatureData$a();
        CREATOR = memberFeatureData$a;
    }

    public MemberFeatureData() {
        this(null, null, null, null, null, null, 63, null);
    }

    public MemberFeatureData(String string2, String string3, String string4, Integer n8, Integer n9, String string5) {
        this.featureIcon = string2;
        this.featureName = string3;
        this.featureLink = string4;
        this.basic = n8;
        this.pro = n9;
        this.superscript = string5;
    }

    public /* synthetic */ MemberFeatureData(String object, String object2, String string2, Integer object3, Integer n8, String object4, int n9, DefaultConstructorMarker object5) {
        int n10 = n9 & 1;
        String string3 = "";
        object5 = n10 != 0 ? string3 : object;
        int n11 = n9 & 2;
        Object object6 = n11 != 0 ? string3 : object2;
        n11 = n9 & 4;
        String string4 = n11 != 0 ? string3 : string2;
        n11 = n9 & 8;
        object2 = null;
        if (n11 != 0) {
            object3 = 0;
        }
        Integer n12 = object3;
        n11 = n9 & 0x10;
        if (n11 != 0) {
            n8 = 0;
        }
        Integer n13 = n8;
        n11 = n9 & 0x20;
        Object object7 = n11 != 0 ? string3 : object4;
        object = this;
        object2 = object5;
        string2 = object6;
        object3 = string4;
        n8 = n12;
        object4 = n13;
        this((String)object5, (String)object6, string4, n12, n13, (String)object7);
    }

    public static /* synthetic */ MemberFeatureData copy$default(MemberFeatureData memberFeatureData, String string2, String object, String string3, Integer object2, Integer object3, String object4, int n8, Object object5) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = memberFeatureData.featureIcon;
        }
        if ((n9 = n8 & 2) != 0) {
            object = memberFeatureData.featureName;
        }
        object5 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = memberFeatureData.featureLink;
        }
        String string4 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = memberFeatureData.basic;
        }
        Integer n11 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object3 = memberFeatureData.pro;
        }
        Integer n12 = object3;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            object4 = memberFeatureData.superscript;
        }
        String string5 = object4;
        object = memberFeatureData;
        string3 = string2;
        object2 = object5;
        object3 = string4;
        object4 = n11;
        object5 = string5;
        return memberFeatureData.copy(string2, (String)object2, string4, n11, n12, string5);
    }

    public final String component1() {
        return this.featureIcon;
    }

    public final String component2() {
        return this.featureName;
    }

    public final String component3() {
        return this.featureLink;
    }

    public final Integer component4() {
        return this.basic;
    }

    public final Integer component5() {
        return this.pro;
    }

    public final String component6() {
        return this.superscript;
    }

    public final MemberFeatureData copy(String string2, String string3, String string4, Integer n8, Integer n9, String string5) {
        MemberFeatureData memberFeatureData = new MemberFeatureData(string2, string3, string4, n8, n9, string5);
        return memberFeatureData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MemberFeatureData;
        if (!bl2) {
            return false;
        }
        object = (MemberFeatureData)object;
        Object object2 = this.featureIcon;
        Object object3 = ((MemberFeatureData)object).featureIcon;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.featureName;
        object3 = ((MemberFeatureData)object).featureName;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.featureLink;
        object3 = ((MemberFeatureData)object).featureLink;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.basic;
        object3 = ((MemberFeatureData)object).basic;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.pro;
        object3 = ((MemberFeatureData)object).pro;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.superscript;
        object = ((MemberFeatureData)object).superscript;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getBasic() {
        return this.basic;
    }

    public final String getFeatureIcon() {
        return this.featureIcon;
    }

    public final String getFeatureLink() {
        return this.featureLink;
    }

    public final String getFeatureName() {
        return this.featureName;
    }

    public final Integer getPro() {
        return this.pro;
    }

    public final String getSuperscript() {
        return this.superscript;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.featureIcon;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.featureName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.featureLink;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.basic;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.pro;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.superscript;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.featureIcon;
        String string3 = this.featureName;
        String string4 = this.featureLink;
        Integer n8 = this.basic;
        Integer n9 = this.pro;
        String string5 = this.superscript;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberFeatureData(featureIcon=");
        stringBuilder.append(string2);
        stringBuilder.append(", featureName=");
        stringBuilder.append(string3);
        stringBuilder.append(", featureLink=");
        stringBuilder.append(string4);
        stringBuilder.append(", basic=");
        stringBuilder.append(n8);
        stringBuilder.append(", pro=");
        stringBuilder.append(n9);
        stringBuilder.append(", superscript=");
        stringBuilder.append(string5);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.featureIcon;
        parcel.writeString((String)object);
        object = this.featureName;
        parcel.writeString((String)object);
        object = this.featureLink;
        parcel.writeString((String)object);
        object = this.basic;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.pro;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.superscript;
        parcel.writeString((String)object);
    }
}

