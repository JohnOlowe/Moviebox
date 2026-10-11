/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.LotteryDisableModule;
import com.transsion.memberapi.ThreeInOnePopupTitle;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryDisableModule$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final LotteryDisableModule a(Parcel parcel) {
        ThreeInOnePopupTitle threeInOnePopupTitle;
        Boolean bl;
        Intrinsics.h(parcel, "parcel");
        int bl2 = parcel.readInt();
        ThreeInOnePopupTitle threeInOnePopupTitle2 = null;
        if (bl2 == 0) {
            boolean bl3 = false;
            bl = null;
        } else {
            void var3_8;
            int n8 = parcel.readInt();
            if (n8 != 0) {
                boolean bl4 = true;
            } else {
                boolean bl5 = false;
                bl = null;
            }
            bl = (boolean)var3_8;
        }
        String string2 = parcel.readString();
        int n9 = parcel.readInt();
        if (n9 == 0) {
            n9 = 0;
            threeInOnePopupTitle = null;
        } else {
            threeInOnePopupTitle = (ThreeInOnePopupTitle)ThreeInOnePopupTitle.CREATOR.createFromParcel(parcel);
        }
        threeInOnePopupTitle = threeInOnePopupTitle;
        int n10 = parcel.readInt();
        if (n10 != 0) {
            threeInOnePopupTitle2 = ThreeInOnePopupTitle.CREATOR.createFromParcel(parcel);
        }
        threeInOnePopupTitle2 = threeInOnePopupTitle2;
        LotteryDisableModule lotteryDisableModule = new LotteryDisableModule(bl, string2, threeInOnePopupTitle, threeInOnePopupTitle2);
        return lotteryDisableModule;
    }

    public final LotteryDisableModule[] b(int n8) {
        return new LotteryDisableModule[n8];
    }
}

