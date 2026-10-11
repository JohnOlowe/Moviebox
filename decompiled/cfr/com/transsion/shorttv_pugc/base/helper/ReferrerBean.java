/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.helper;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.base.helper.ReferrerBean$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ReferrerBean
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private String utmCampaign;
    private String utmContent;
    private String utmMedium;
    private String utmSource;
    private String utmTerm;

    static {
        ReferrerBean$a referrerBean$a = new ReferrerBean$a();
        CREATOR = referrerBean$a;
    }

    public ReferrerBean() {
        this(null, null, null, null, null, 31, null);
    }

    public ReferrerBean(String string2, String string3, String string4, String string5, String string6) {
        this.utmSource = string2;
        this.utmContent = string3;
        this.utmTerm = string4;
        this.utmMedium = string5;
        this.utmCampaign = string6;
    }

    public /* synthetic */ ReferrerBean(String object, String object2, String string2, String string3, String string4, int n8, DefaultConstructorMarker object3) {
        String string5;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object3 = null;
        } else {
            object3 = object;
        }
        int n10 = n8 & 2;
        Object object4 = n10 != 0 ? null : object2;
        n10 = n8 & 4;
        String string6 = n10 != 0 ? null : string2;
        n10 = n8 & 8;
        String string7 = n10 != 0 ? null : string3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            n8 = 0;
            string5 = null;
        } else {
            string5 = string4;
        }
        object = this;
        object2 = object3;
        string2 = object4;
        string3 = string6;
        string4 = string7;
        this((String)object3, (String)object4, string6, string7, string5);
    }

    public static /* synthetic */ ReferrerBean copy$default(ReferrerBean referrerBean, String string2, String object, String string3, String object2, String string4, int n8, Object object3) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = referrerBean.utmSource;
        }
        if ((n9 = n8 & 2) != 0) {
            object = referrerBean.utmContent;
        }
        object3 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            string3 = referrerBean.utmTerm;
        }
        String string5 = string3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = referrerBean.utmMedium;
        }
        String string6 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string4 = referrerBean.utmCampaign;
        }
        String string7 = string4;
        object = referrerBean;
        string3 = string2;
        object2 = object3;
        string4 = string5;
        object3 = string7;
        return referrerBean.copy(string2, (String)object2, string5, string6, string7);
    }

    public final String component1() {
        return this.utmSource;
    }

    public final String component2() {
        return this.utmContent;
    }

    public final String component3() {
        return this.utmTerm;
    }

    public final String component4() {
        return this.utmMedium;
    }

    public final String component5() {
        return this.utmCampaign;
    }

    public final ReferrerBean copy(String string2, String string3, String string4, String string5, String string6) {
        ReferrerBean referrerBean = new ReferrerBean(string2, string3, string4, string5, string6);
        return referrerBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof ReferrerBean;
        if (!bl2) {
            return false;
        }
        object = (ReferrerBean)object;
        String string2 = this.utmSource;
        String string3 = ((ReferrerBean)object).utmSource;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.utmContent;
        string3 = ((ReferrerBean)object).utmContent;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.utmTerm;
        string3 = ((ReferrerBean)object).utmTerm;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.utmMedium;
        string3 = ((ReferrerBean)object).utmMedium;
        bl2 = Intrinsics.c(string2, string3);
        if (!bl2) {
            return false;
        }
        string2 = this.utmCampaign;
        object = ((ReferrerBean)object).utmCampaign;
        boolean bl3 = Intrinsics.c(string2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getUtmCampaign() {
        return this.utmCampaign;
    }

    public final String getUtmContent() {
        return this.utmContent;
    }

    public final String getUtmMedium() {
        return this.utmMedium;
    }

    public final String getUtmSource() {
        return this.utmSource;
    }

    public final String getUtmTerm() {
        return this.utmTerm;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.utmSource;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        String string3 = this.utmContent;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.utmTerm;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.utmMedium;
        if (string3 == null) {
            n8 = 0;
            string3 = null;
        } else {
            n8 = string3.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string3 = this.utmCampaign;
        if (string3 != null) {
            n10 = string3.hashCode();
        }
        return n9 + n10;
    }

    public final void setUtmCampaign(String string2) {
        this.utmCampaign = string2;
    }

    public final void setUtmContent(String string2) {
        this.utmContent = string2;
    }

    public final void setUtmMedium(String string2) {
        this.utmMedium = string2;
    }

    public final void setUtmSource(String string2) {
        this.utmSource = string2;
    }

    public final void setUtmTerm(String string2) {
        this.utmTerm = string2;
    }

    public String toString() {
        String string2 = this.utmSource;
        String string3 = this.utmContent;
        String string4 = this.utmTerm;
        String string5 = this.utmMedium;
        String string6 = this.utmCampaign;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("ReferrerBean(utmSource=");
        stringBuilder.append(string2);
        stringBuilder.append(", utmContent=");
        stringBuilder.append(string3);
        stringBuilder.append(", utmTerm=");
        stringBuilder.append(string4);
        stringBuilder.append(", utmMedium=");
        stringBuilder.append(string5);
        stringBuilder.append(", utmCampaign=");
        stringBuilder.append(string6);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        String string2 = this.utmSource;
        parcel.writeString(string2);
        string2 = this.utmContent;
        parcel.writeString(string2);
        string2 = this.utmTerm;
        parcel.writeString(string2);
        string2 = this.utmMedium;
        parcel.writeString(string2);
        string2 = this.utmCampaign;
        parcel.writeString(string2);
    }
}

