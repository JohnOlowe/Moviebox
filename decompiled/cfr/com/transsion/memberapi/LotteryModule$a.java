/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.LotteryModule;
import com.transsion.memberapi.ThreeInOnePopupTitle;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryModule$a
implements Parcelable.Creator {
    public final LotteryModule a(Parcel object) {
        LotteryModule lotteryModule;
        Object object2;
        Object object3;
        Intrinsics.h(object, "parcel");
        int n8 = ((Parcel)object).readInt();
        Boolean bl = null;
        if (n8 == 0) {
            object3 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            if (n8 != 0) {
                n8 = 1;
            } else {
                n8 = 0;
                object2 = null;
            }
            object3 = object2 = Boolean.valueOf(n8 != 0);
        }
        Object object4 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object2 = null;
        } else {
            object2 = ThreeInOnePopupTitle.CREATOR.createFromParcel((Parcel)object);
        }
        Object object5 = object2;
        object5 = (ThreeInOnePopupTitle)object2;
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object2 = null;
        } else {
            object2 = ThreeInOnePopupTitle.CREATOR.createFromParcel((Parcel)object);
        }
        Object object6 = object2;
        object6 = (ThreeInOnePopupTitle)object2;
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            object2 = ThreeInOnePopupTitle.CREATOR;
            bl = (Boolean)object2.createFromParcel((Parcel)object);
        }
        object = bl;
        object = (ThreeInOnePopupTitle)((Object)bl);
        object2 = lotteryModule;
        bl = object3;
        object3 = object4;
        object4 = object5;
        object5 = object6;
        object6 = object;
        lotteryModule = new LotteryModule(bl, (String)object3, (ThreeInOnePopupTitle)object4, (ThreeInOnePopupTitle)object5, (ThreeInOnePopupTitle)object);
        return lotteryModule;
    }

    public final LotteryModule[] b(int n8) {
        return new LotteryModule[n8];
    }
}

