/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.AppTab;
import com.transsion.home.bean.BottomTabItem;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class AppTab$a
implements Parcelable.Creator {
    public final AppTab a(Parcel object) {
        Object object2;
        ArrayList arrayList;
        Object object3 = "parcel";
        Intrinsics.h(object, (String)object3);
        int n8 = ((Parcel)object).readInt();
        boolean bl = false;
        BottomTabItem bottomTabItem = null;
        if (n8 == 0) {
            arrayList = null;
        } else {
            n8 = ((Parcel)object).readInt();
            ArrayList arrayList2 = new ArrayList(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                object2 = BottomTabItem.CREATOR.createFromParcel((Parcel)object);
                arrayList2.add(object2);
            }
            arrayList = arrayList2;
        }
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            bl = true;
        }
        boolean bl2 = bl;
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            object3 = BottomTabItem.CREATOR;
            bottomTabItem = object3.createFromParcel((Parcel)object);
        }
        BottomTabItem bottomTabItem2 = bottomTabItem;
        bottomTabItem2 = bottomTabItem;
        object2 = object;
        object = new AppTab(arrayList, string2, string3, bl2, bottomTabItem2);
        return object;
    }

    public final AppTab[] b(int n8) {
        return new AppTab[n8];
    }
}

