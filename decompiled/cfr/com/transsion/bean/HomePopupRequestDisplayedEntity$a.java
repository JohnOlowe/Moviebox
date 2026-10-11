/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.HomePopupRequestDisplayedEntity;
import com.transsion.bean.HomePopupRequestEntity;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class HomePopupRequestDisplayedEntity$a
implements Parcelable.Creator {
    public final HomePopupRequestDisplayedEntity a(Parcel object) {
        int n8;
        String string2 = "parcel";
        Intrinsics.h(object, string2);
        int n9 = ((Parcel)object).readInt();
        ArrayList<Object> arrayList = new ArrayList<Object>(n9);
        int n10 = 0;
        int n11 = 0;
        ArrayList<Object> arrayList2 = null;
        while (true) {
            Object e9 = null;
            if (n11 == n9) break;
            n8 = ((Parcel)object).readInt();
            if (n8 != 0) {
                e9 = HomePopupRequestEntity.CREATOR.createFromParcel((Parcel)object);
            }
            arrayList.add(e9);
            ++n11;
        }
        n9 = ((Parcel)object).readInt();
        arrayList2 = new ArrayList<Object>(n9);
        while (n10 != n9) {
            Object e10;
            n8 = ((Parcel)object).readInt();
            if (n8 == 0) {
                n8 = 0;
                e10 = null;
            } else {
                e10 = HomePopupRequestEntity.CREATOR.createFromParcel((Parcel)object);
            }
            arrayList2.add(e10);
            ++n10;
        }
        object = new HomePopupRequestDisplayedEntity(arrayList, arrayList2);
        return object;
    }

    public final HomePopupRequestDisplayedEntity[] b(int n8) {
        return new HomePopupRequestDisplayedEntity[n8];
    }
}

