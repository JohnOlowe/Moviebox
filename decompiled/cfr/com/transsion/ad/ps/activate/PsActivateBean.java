/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.ps.activate;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.ps.activate.PsActivateBean$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PsActivateBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String appName;
    private final String buttonText;
    private Double eCPM;
    private final String iconUrl;
    private final String packageName;
    private final String showContent;
    private final String simpleDescription;

    static {
        PsActivateBean$a psActivateBean$a = new PsActivateBean$a();
        CREATOR = psActivateBean$a;
    }

    public PsActivateBean() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public PsActivateBean(String string2, String string3, String string4, String string5, String string6, String string7, Double d9) {
        this.showContent = string2;
        this.appName = string3;
        this.simpleDescription = string4;
        this.buttonText = string5;
        this.packageName = string6;
        this.iconUrl = string7;
        this.eCPM = d9;
    }

    public /* synthetic */ PsActivateBean(String object, String object2, String string2, String string3, String string4, String string5, Double object3, int n8, DefaultConstructorMarker object4) {
        Double d9;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object4 = null;
        } else {
            object4 = object;
        }
        int n10 = n8 & 2;
        Object object5 = n10 != 0 ? null : object2;
        n10 = n8 & 4;
        String string6 = n10 != 0 ? null : string2;
        n10 = n8 & 8;
        String string7 = n10 != 0 ? null : string3;
        n10 = n8 & 0x10;
        String string8 = n10 != 0 ? null : string4;
        n10 = n8 & 0x20;
        String string9 = n10 != 0 ? null : string5;
        n10 = n8 & 0x40;
        if (n10 != 0) {
            n8 = 0;
            d9 = null;
        } else {
            d9 = object3;
        }
        object = this;
        object2 = object4;
        string2 = object5;
        string3 = string6;
        string4 = string7;
        string5 = string8;
        object3 = string9;
        this((String)object4, (String)object5, string6, string7, string8, string9, d9);
    }

    public static /* synthetic */ PsActivateBean copy$default(PsActivateBean psActivateBean, String string2, String object, String string3, String object2, String string4, String string5, Double object3, int n8, Object object4) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = psActivateBean.showContent;
        }
        if ((n9 = n8 & 2) != 0) {
            object = psActivateBean.appName;
        }
        object4 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = psActivateBean.simpleDescription;
        }
        String string6 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = psActivateBean.buttonText;
        }
        String string7 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string4 = psActivateBean.packageName;
        }
        String string8 = string4;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            string5 = psActivateBean.iconUrl;
        }
        String string9 = string5;
        n10 = n8 & 0x40;
        if (n10 != 0) {
            object3 = psActivateBean.eCPM;
        }
        Double d9 = object3;
        object = psActivateBean;
        string3 = string2;
        object2 = object4;
        string4 = string6;
        string5 = string7;
        object3 = string8;
        object4 = d9;
        return psActivateBean.copy(string2, (String)object2, string6, string7, string8, string9, d9);
    }

    public final String component1() {
        return this.showContent;
    }

    public final String component2() {
        return this.appName;
    }

    public final String component3() {
        return this.simpleDescription;
    }

    public final String component4() {
        return this.buttonText;
    }

    public final String component5() {
        return this.packageName;
    }

    public final String component6() {
        return this.iconUrl;
    }

    public final Double component7() {
        return this.eCPM;
    }

    public final PsActivateBean copy(String string2, String string3, String string4, String string5, String string6, String string7, Double d9) {
        PsActivateBean psActivateBean = new PsActivateBean(string2, string3, string4, string5, string6, string7, d9);
        return psActivateBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PsActivateBean;
        if (!bl2) {
            return false;
        }
        object = (PsActivateBean)object;
        Object object2 = this.showContent;
        String string2 = ((PsActivateBean)object).showContent;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.appName;
        string2 = ((PsActivateBean)object).appName;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.simpleDescription;
        string2 = ((PsActivateBean)object).simpleDescription;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.buttonText;
        string2 = ((PsActivateBean)object).buttonText;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.packageName;
        string2 = ((PsActivateBean)object).packageName;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.iconUrl;
        string2 = ((PsActivateBean)object).iconUrl;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.eCPM;
        object = ((PsActivateBean)object).eCPM;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getAppName() {
        return this.appName;
    }

    public final String getButtonText() {
        return this.buttonText;
    }

    public final Double getECPM() {
        return this.eCPM;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getPackageName() {
        return this.packageName;
    }

    public final String getShowContent() {
        return this.showContent;
    }

    public final String getSimpleDescription() {
        return this.simpleDescription;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.showContent;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.appName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.simpleDescription;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.buttonText;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.packageName;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.iconUrl;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.eCPM;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setECPM(Double d9) {
        this.eCPM = d9;
    }

    public String toString() {
        String string2 = this.showContent;
        String string3 = this.appName;
        String string4 = this.simpleDescription;
        String string5 = this.buttonText;
        String string6 = this.packageName;
        String string7 = this.iconUrl;
        Double d9 = this.eCPM;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PsActivateBean(showContent=");
        stringBuilder.append(string2);
        stringBuilder.append(", appName=");
        stringBuilder.append(string3);
        stringBuilder.append(", simpleDescription=");
        stringBuilder.append(string4);
        stringBuilder.append(", buttonText=");
        stringBuilder.append(string5);
        stringBuilder.append(", packageName=");
        stringBuilder.append(string6);
        stringBuilder.append(", iconUrl=");
        stringBuilder.append(string7);
        stringBuilder.append(", eCPM=");
        stringBuilder.append(d9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.showContent;
        parcel.writeString((String)object);
        object = this.appName;
        parcel.writeString((String)object);
        object = this.simpleDescription;
        parcel.writeString((String)object);
        object = this.buttonText;
        parcel.writeString((String)object);
        object = this.packageName;
        parcel.writeString((String)object);
        object = this.iconUrl;
        parcel.writeString((String)object);
        object = this.eCPM;
        if (object == null) {
            object = null;
            parcel.writeInt(0);
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            double d9 = (Double)object;
            parcel.writeDouble(d9);
        }
    }
}

