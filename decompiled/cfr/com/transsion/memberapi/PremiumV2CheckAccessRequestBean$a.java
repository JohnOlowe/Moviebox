/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.PremiumV2CheckAccessRequestBean;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class PremiumV2CheckAccessRequestBean$a
implements Parcelable.Creator {
    public final PremiumV2CheckAccessRequestBean a(Parcel object) {
        int n8;
        Object object2;
        ArrayList<Integer> arrayList;
        Object object3;
        Object object4;
        Object object5 = "parcel";
        Intrinsics.h(object, (String)object5);
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        String string5 = ((Parcel)object).readString();
        int n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            object4 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object4 = object5 = Integer.valueOf(n9);
        }
        n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            object3 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object3 = object5 = Integer.valueOf(n9);
        }
        n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            arrayList = null;
        } else {
            n9 = ((Parcel)object).readInt();
            arrayList = new ArrayList<Integer>(n9);
            object2 = null;
            for (n8 = 0; n8 != n9; ++n8) {
                int n10 = ((Parcel)object).readInt();
                Integer n11 = n10;
                arrayList.add(n11);
            }
        }
        n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            n8 = 0;
            object2 = null;
        } else {
            int n12 = ((Parcel)object).readInt();
            object2 = object = Integer.valueOf(n12);
        }
        object = new PremiumV2CheckAccessRequestBean(string2, string3, string4, string5, (Integer)object4, (Integer)object3, arrayList, (Integer)object2);
        return object;
    }

    public final PremiumV2CheckAccessRequestBean[] b(int n8) {
        return new PremiumV2CheckAccessRequestBean[n8];
    }
}

