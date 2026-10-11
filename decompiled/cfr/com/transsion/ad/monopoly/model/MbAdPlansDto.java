/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.monopoly.model.MbAdPlansBean;
import com.transsion.ad.monopoly.model.MbAdPlansDto$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class MbAdPlansDto
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String code;
    private final MbAdPlansBean data;
    private final String message;
    private final String reason;

    static {
        MbAdPlansDto$a mbAdPlansDto$a = new MbAdPlansDto$a();
        CREATOR = mbAdPlansDto$a;
    }

    public MbAdPlansDto() {
        this(null, null, null, null, 15, null);
    }

    public MbAdPlansDto(String string2, MbAdPlansBean mbAdPlansBean, String string3, String string4) {
        this.code = string2;
        this.data = mbAdPlansBean;
        this.message = string3;
        this.reason = string4;
    }

    public /* synthetic */ MbAdPlansDto(String string2, MbAdPlansBean mbAdPlansBean, String string3, String string4, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            mbAdPlansBean = null;
        }
        if ((n9 = n8 & 4) != 0) {
            string3 = null;
        }
        if ((n8 &= 8) != 0) {
            string4 = null;
        }
        this(string2, mbAdPlansBean, string3, string4);
    }

    public static /* synthetic */ MbAdPlansDto copy$default(MbAdPlansDto mbAdPlansDto, String string2, MbAdPlansBean mbAdPlansBean, String string3, String string4, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = mbAdPlansDto.code;
        }
        if ((n9 = n8 & 2) != 0) {
            mbAdPlansBean = mbAdPlansDto.data;
        }
        if ((n9 = n8 & 4) != 0) {
            string3 = mbAdPlansDto.message;
        }
        if ((n8 &= 8) != 0) {
            string4 = mbAdPlansDto.reason;
        }
        return mbAdPlansDto.copy(string2, mbAdPlansBean, string3, string4);
    }

    public final String component1() {
        return this.code;
    }

    public final MbAdPlansBean component2() {
        return this.data;
    }

    public final String component3() {
        return this.message;
    }

    public final String component4() {
        return this.reason;
    }

    public final MbAdPlansDto copy(String string2, MbAdPlansBean mbAdPlansBean, String string3, String string4) {
        MbAdPlansDto mbAdPlansDto = new MbAdPlansDto(string2, mbAdPlansBean, string3, string4);
        return mbAdPlansDto;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MbAdPlansDto;
        if (!bl2) {
            return false;
        }
        object = (MbAdPlansDto)object;
        Object object2 = this.code;
        Object object3 = ((MbAdPlansDto)object).code;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.data;
        object3 = ((MbAdPlansDto)object).data;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.message;
        object3 = ((MbAdPlansDto)object).message;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.reason;
        object = ((MbAdPlansDto)object).reason;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCode() {
        return this.code;
    }

    public final MbAdPlansBean getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getReason() {
        return this.reason;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.code;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.data;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((MbAdPlansBean)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.message;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.reason;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.code;
        MbAdPlansBean mbAdPlansBean = this.data;
        String string3 = this.message;
        String string4 = this.reason;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MbAdPlansDto(code=");
        stringBuilder.append(string2);
        stringBuilder.append(", data=");
        stringBuilder.append(mbAdPlansBean);
        stringBuilder.append(", message=");
        stringBuilder.append(string3);
        stringBuilder.append(", reason=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        String string2;
        Intrinsics.h(parcel, "dest");
        Object object = this.code;
        parcel.writeString((String)object);
        object = this.data;
        if (object == null) {
            n8 = 0;
            string2 = null;
            parcel.writeInt(0);
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            ((MbAdPlansBean)object).writeToParcel(parcel, n8);
        }
        string2 = this.message;
        parcel.writeString(string2);
        string2 = this.reason;
        parcel.writeString(string2);
    }
}

