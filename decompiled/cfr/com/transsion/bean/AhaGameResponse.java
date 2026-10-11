/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.AhaGameData;
import com.transsion.bean.AhaGameResponse$a;
import kotlin.jvm.internal.Intrinsics;

public final class AhaGameResponse
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private Integer code;
    private AhaGameData data;
    private String message;

    static {
        AhaGameResponse$a ahaGameResponse$a = new AhaGameResponse$a();
        CREATOR = ahaGameResponse$a;
    }

    public AhaGameResponse(Integer n8, String string2, AhaGameData ahaGameData) {
        this.code = n8;
        this.message = string2;
        this.data = ahaGameData;
    }

    public static /* synthetic */ AhaGameResponse copy$default(AhaGameResponse ahaGameResponse, Integer n8, String string2, AhaGameData ahaGameData, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = ahaGameResponse.code;
        }
        if ((n10 = n9 & 2) != 0) {
            string2 = ahaGameResponse.message;
        }
        if ((n9 &= 4) != 0) {
            ahaGameData = ahaGameResponse.data;
        }
        return ahaGameResponse.copy(n8, string2, ahaGameData);
    }

    public final Integer component1() {
        return this.code;
    }

    public final String component2() {
        return this.message;
    }

    public final AhaGameData component3() {
        return this.data;
    }

    public final AhaGameResponse copy(Integer n8, String string2, AhaGameData ahaGameData) {
        AhaGameResponse ahaGameResponse = new AhaGameResponse(n8, string2, ahaGameData);
        return ahaGameResponse;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof AhaGameResponse;
        if (!bl2) {
            return false;
        }
        object = (AhaGameResponse)object;
        Object object2 = this.code;
        Object object3 = ((AhaGameResponse)object).code;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.message;
        object3 = ((AhaGameResponse)object).message;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.data;
        object = ((AhaGameResponse)object).data;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getCode() {
        return this.code;
    }

    public final AhaGameData getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int n8;
        int n9;
        Integer n10 = this.code;
        int n11 = 0;
        if (n10 == null) {
            n9 = 0;
            n10 = null;
        } else {
            n9 = ((Object)n10).hashCode();
        }
        n9 *= 31;
        Object object = this.message;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.data;
        if (object != null) {
            n11 = ((AhaGameData)object).hashCode();
        }
        return n9 + n11;
    }

    public final void setCode(Integer n8) {
        this.code = n8;
    }

    public final void setData(AhaGameData ahaGameData) {
        this.data = ahaGameData;
    }

    public final void setMessage(String string2) {
        this.message = string2;
    }

    public String toString() {
        Integer n8 = this.code;
        String string2 = this.message;
        AhaGameData ahaGameData = this.data;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("AhaGameResponse(code=");
        stringBuilder.append(n8);
        stringBuilder.append(", message=");
        stringBuilder.append(string2);
        stringBuilder.append(", data=");
        stringBuilder.append(ahaGameData);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.code;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = (Integer)object;
            parcel.writeInt(n10);
        }
        object = this.message;
        parcel.writeString((String)object);
        object = this.data;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((AhaGameData)object).writeToParcel(parcel, n8);
        }
    }
}

