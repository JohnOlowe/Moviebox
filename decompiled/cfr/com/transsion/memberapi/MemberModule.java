/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.MemberModule$a;
import com.transsion.memberapi.ThreeInOnePopupTitle;
import kotlin.jvm.internal.Intrinsics;

public final class MemberModule
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final Boolean enable;
    private final String iconUrl;
    private final ThreeInOnePopupTitle text;

    static {
        MemberModule$a memberModule$a = new MemberModule$a();
        CREATOR = memberModule$a;
    }

    public MemberModule(Boolean bl, String string2, ThreeInOnePopupTitle threeInOnePopupTitle) {
        this.enable = bl;
        this.iconUrl = string2;
        this.text = threeInOnePopupTitle;
    }

    public static /* synthetic */ MemberModule copy$default(MemberModule memberModule, Boolean bl, String string2, ThreeInOnePopupTitle threeInOnePopupTitle, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = memberModule.enable;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = memberModule.iconUrl;
        }
        if ((n8 &= 4) != 0) {
            threeInOnePopupTitle = memberModule.text;
        }
        return memberModule.copy(bl, string2, threeInOnePopupTitle);
    }

    public final Boolean component1() {
        return this.enable;
    }

    public final String component2() {
        return this.iconUrl;
    }

    public final ThreeInOnePopupTitle component3() {
        return this.text;
    }

    public final MemberModule copy(Boolean bl, String string2, ThreeInOnePopupTitle threeInOnePopupTitle) {
        MemberModule memberModule = new MemberModule(bl, string2, threeInOnePopupTitle);
        return memberModule;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof MemberModule;
        if (!bl2) {
            return false;
        }
        object = (MemberModule)object;
        Object object2 = this.enable;
        Object object3 = ((MemberModule)object).enable;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.iconUrl;
        object3 = ((MemberModule)object).iconUrl;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.text;
        object = ((MemberModule)object).text;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Boolean getEnable() {
        return this.enable;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final ThreeInOnePopupTitle getText() {
        return this.text;
    }

    public int hashCode() {
        int n8;
        int n9;
        Boolean bl = this.enable;
        int n10 = 0;
        if (bl == null) {
            n9 = 0;
            bl = null;
        } else {
            n9 = ((Object)bl).hashCode();
        }
        n9 *= 31;
        Object object = this.iconUrl;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.text;
        if (object != null) {
            n10 = ((ThreeInOnePopupTitle)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        Boolean bl = this.enable;
        String string2 = this.iconUrl;
        ThreeInOnePopupTitle threeInOnePopupTitle = this.text;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("MemberModule(enable=");
        stringBuilder.append(bl);
        stringBuilder.append(", iconUrl=");
        stringBuilder.append(string2);
        stringBuilder.append(", text=");
        stringBuilder.append(threeInOnePopupTitle);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.enable;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = ((Boolean)object).booleanValue();
            parcel.writeInt(n10);
        }
        object = this.iconUrl;
        parcel.writeString((String)object);
        object = this.text;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((ThreeInOnePopupTitle)object).writeToParcel(parcel, n8);
        }
    }
}

