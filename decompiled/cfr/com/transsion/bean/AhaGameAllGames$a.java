/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.AhaGameAllGames;
import com.transsion.bean.GameLayoutType;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class AhaGameAllGames$a
implements Parcelable.Creator {
    /*
     * Enabled aggressive block sorting
     */
    public final AhaGameAllGames a(Parcel parcel) {
        Object object;
        Parcel parcel2 = parcel;
        Object object2 = "parcel";
        Intrinsics.h(parcel, (String)object2);
        int n8 = parcel.readInt();
        ArrayList arrayList = null;
        if (n8 == 0) {
            object = null;
        } else {
            n8 = parcel.readInt();
            object = object2 = Integer.valueOf(n8);
        }
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        String string9 = parcel.readString();
        String string10 = parcel.readString();
        object2 = parcel.readString();
        GameLayoutType gameLayoutType = GameLayoutType.valueOf((String)object2);
        n8 = parcel.readInt();
        if (n8 != 0) {
            n8 = parcel.readInt();
            arrayList = new ArrayList(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                Object t8 = AhaGameAllGames.CREATOR.createFromParcel(parcel2);
                arrayList.add(t8);
            }
        }
        ArrayList arrayList2 = arrayList;
        return new AhaGameAllGames((Integer)object, string2, string3, string4, string5, string6, string7, string8, string9, string10, gameLayoutType, arrayList);
    }

    public final AhaGameAllGames[] b(int n8) {
        return new AhaGameAllGames[n8];
    }
}

