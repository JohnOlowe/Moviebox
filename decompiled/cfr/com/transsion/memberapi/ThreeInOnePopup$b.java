/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.AdModule;
import com.transsion.memberapi.LotteryDisableModule;
import com.transsion.memberapi.LotteryModule;
import com.transsion.memberapi.MemberModule;
import com.transsion.memberapi.OrModule;
import com.transsion.memberapi.PayModule;
import com.transsion.memberapi.ThreeInOnePopup;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class ThreeInOnePopup$b
implements Parcelable.Creator {
    public final ThreeInOnePopup a(Parcel object) {
        ThreeInOnePopup threeInOnePopup;
        Object object2;
        Intrinsics.h(object, "parcel");
        ArrayList<String> arrayList = ((Parcel)object).createStringArrayList();
        int n8 = ((Parcel)object).readInt();
        LotteryModule lotteryModule = null;
        if (n8 == 0) {
            n8 = 0;
            object2 = null;
        } else {
            object2 = LotteryModule.CREATOR.createFromParcel((Parcel)object);
        }
        LotteryModule lotteryModule2 = object2;
        lotteryModule2 = (LotteryModule)object2;
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object2 = null;
        } else {
            object2 = PayModule.CREATOR.createFromParcel((Parcel)object);
        }
        Parcelable parcelable = object2;
        parcelable = (PayModule)object2;
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object2 = null;
        } else {
            object2 = MemberModule.CREATOR.createFromParcel((Parcel)object);
        }
        Parcelable parcelable2 = object2;
        parcelable2 = (MemberModule)object2;
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object2 = null;
        } else {
            object2 = AdModule.CREATOR.createFromParcel((Parcel)object);
        }
        Parcelable parcelable3 = object2;
        parcelable3 = (AdModule)object2;
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object2 = null;
        } else {
            object2 = LotteryDisableModule.CREATOR.createFromParcel((Parcel)object);
        }
        Object object3 = object2;
        object3 = (LotteryDisableModule)object2;
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            object2 = OrModule.CREATOR;
            lotteryModule = (LotteryModule)object2.createFromParcel((Parcel)object);
        }
        object = lotteryModule;
        object = (OrModule)((Object)lotteryModule);
        object2 = threeInOnePopup;
        lotteryModule = lotteryModule2;
        lotteryModule2 = parcelable;
        parcelable = parcelable2;
        parcelable2 = parcelable3;
        parcelable3 = object3;
        object3 = object;
        threeInOnePopup = new ThreeInOnePopup(arrayList, lotteryModule, (PayModule)((Object)lotteryModule2), (MemberModule)parcelable, (AdModule)parcelable2, (LotteryDisableModule)parcelable3, (OrModule)object);
        return threeInOnePopup;
    }

    public final ThreeInOnePopup[] b(int n8) {
        return new ThreeInOnePopup[n8];
    }
}

