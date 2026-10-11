/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.PremiumV2CheckAccessDto$a;
import com.transsion.memberapi.PremiumV2CheckAccessDto$b;
import com.transsion.memberapi.ThreeInOnePopup;
import kotlin.jvm.internal.Intrinsics;

public final class PremiumV2CheckAccessDto
implements Parcelable {
    public static final String ACTION_ACCESS_ACTION_LOTTERY = "ACCESS_ACTION_LOTTERY";
    public static final String ACTION_ACCESS_ACTION_VIP = "ACCESS_ACTION_VIP";
    public static final Parcelable.Creator CREATOR;
    public static final PremiumV2CheckAccessDto$a Companion;
    private final String action;
    private final Boolean hasAccess;
    private final ThreeInOnePopup popup;

    static {
        Object object = new PremiumV2CheckAccessDto$a(null);
        Companion = object;
        CREATOR = object = new PremiumV2CheckAccessDto$b();
    }

    public PremiumV2CheckAccessDto(Boolean bl, String string2, ThreeInOnePopup threeInOnePopup) {
        Intrinsics.h(string2, "action");
        Intrinsics.h(threeInOnePopup, "popup");
        this.hasAccess = bl;
        this.action = string2;
        this.popup = threeInOnePopup;
    }

    public static /* synthetic */ PremiumV2CheckAccessDto copy$default(PremiumV2CheckAccessDto premiumV2CheckAccessDto, Boolean bl, String string2, ThreeInOnePopup threeInOnePopup, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = premiumV2CheckAccessDto.hasAccess;
        }
        if ((n9 = n8 & 2) != 0) {
            string2 = premiumV2CheckAccessDto.action;
        }
        if ((n8 &= 4) != 0) {
            threeInOnePopup = premiumV2CheckAccessDto.popup;
        }
        return premiumV2CheckAccessDto.copy(bl, string2, threeInOnePopup);
    }

    public final Boolean component1() {
        return this.hasAccess;
    }

    public final String component2() {
        return this.action;
    }

    public final ThreeInOnePopup component3() {
        return this.popup;
    }

    public final PremiumV2CheckAccessDto copy(Boolean bl, String string2, ThreeInOnePopup threeInOnePopup) {
        Intrinsics.h(string2, "action");
        Intrinsics.h(threeInOnePopup, "popup");
        PremiumV2CheckAccessDto premiumV2CheckAccessDto = new PremiumV2CheckAccessDto(bl, string2, threeInOnePopup);
        return premiumV2CheckAccessDto;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof PremiumV2CheckAccessDto;
        if (!bl2) {
            return false;
        }
        object = (PremiumV2CheckAccessDto)object;
        Object object2 = this.hasAccess;
        Object object3 = ((PremiumV2CheckAccessDto)object).hasAccess;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.action;
        object3 = ((PremiumV2CheckAccessDto)object).action;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.popup;
        object = ((PremiumV2CheckAccessDto)object).popup;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getAction() {
        return this.action;
    }

    public final Boolean getHasAccess() {
        return this.hasAccess;
    }

    public final ThreeInOnePopup getPopup() {
        return this.popup;
    }

    public int hashCode() {
        int n8;
        Boolean bl = this.hasAccess;
        if (bl == null) {
            n8 = 0;
            bl = null;
        } else {
            n8 = ((Object)bl).hashCode();
        }
        n8 *= 31;
        int n9 = this.action.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.popup.hashCode();
        return n8 + n9;
    }

    public String toString() {
        Boolean bl = this.hasAccess;
        String string2 = this.action;
        ThreeInOnePopup threeInOnePopup = this.popup;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PremiumV2CheckAccessDto(hasAccess=");
        stringBuilder.append(bl);
        stringBuilder.append(", action=");
        stringBuilder.append(string2);
        stringBuilder.append(", popup=");
        stringBuilder.append(threeInOnePopup);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    /*
     * Enabled aggressive block sorting
     */
    public final void writeToParcel(Parcel parcel, int n8) {
        int n9;
        Intrinsics.h(parcel, "dest");
        Object object = this.hasAccess;
        if (object == null) {
            n9 = 0;
            object = null;
        } else {
            int n10 = 1;
            parcel.writeInt(n10);
            n9 = ((Boolean)object).booleanValue() ? 1 : 0;
        }
        parcel.writeInt(n9);
        object = this.action;
        parcel.writeString((String)object);
        this.popup.writeToParcel(parcel, n8);
    }
}

