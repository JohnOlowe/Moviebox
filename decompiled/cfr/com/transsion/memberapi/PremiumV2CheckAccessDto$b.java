/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.PremiumV2CheckAccessDto;
import com.transsion.memberapi.ThreeInOnePopup;
import kotlin.jvm.internal.Intrinsics;

public final class PremiumV2CheckAccessDto$b
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final PremiumV2CheckAccessDto a(Parcel object) {
        Boolean bl;
        Intrinsics.h(object, "parcel");
        int bl2 = ((Parcel)object).readInt();
        if (bl2 == 0) {
            boolean bl3 = false;
            bl = null;
        } else {
            void var3_8;
            int n8 = ((Parcel)object).readInt();
            if (n8 != 0) {
                boolean bl4 = true;
            } else {
                boolean bl5 = false;
                bl = null;
            }
            bl = (boolean)var3_8;
        }
        String string2 = ((Parcel)object).readString();
        object = (ThreeInOnePopup)ThreeInOnePopup.CREATOR.createFromParcel((Parcel)object);
        PremiumV2CheckAccessDto premiumV2CheckAccessDto = new PremiumV2CheckAccessDto(bl, string2, (ThreeInOnePopup)object);
        return premiumV2CheckAccessDto;
    }

    public final PremiumV2CheckAccessDto[] b(int n8) {
        return new PremiumV2CheckAccessDto[n8];
    }
}

