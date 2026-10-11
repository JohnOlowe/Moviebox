/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ad.monopoly.model.AdPlans;
import com.transsion.ad.monopoly.model.CtxAttributeConfig;
import com.transsion.ad.monopoly.model.MbAdPlansBean;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class MbAdPlansBean$a
implements Parcelable.Creator {
    public final MbAdPlansBean a(Parcel object) {
        Object object2;
        Object object3;
        Object object4;
        Object object5;
        ArrayList arrayList;
        Object object6 = "parcel";
        Intrinsics.h(object, (String)object6);
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            arrayList = null;
        } else {
            n8 = ((Parcel)object).readInt();
            arrayList = new ArrayList(n8);
            object5 = null;
            for (int i8 = 0; i8 != n8; ++i8) {
                object4 = AdPlans.CREATOR.createFromParcel((Parcel)object);
                arrayList.add(object4);
            }
        }
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object6 = null;
        } else {
            object6 = CtxAttributeConfig.CREATOR.createFromParcel((Parcel)object);
        }
        object5 = object6;
        object5 = (CtxAttributeConfig)object6;
        object4 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object3 = null;
        } else {
            long l8 = ((Parcel)object).readLong();
            object3 = object6 = Long.valueOf(l8);
        }
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object2 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            object2 = object6 = Integer.valueOf(n8);
        }
        String string5 = ((Parcel)object).readString();
        object = new MbAdPlansBean(string2, arrayList, (CtxAttributeConfig)object5, (String)object4, string3, string4, (Long)object3, (Integer)object2, string5);
        return object;
    }

    public final MbAdPlansBean[] b(int n8) {
        return new MbAdPlansBean[n8];
    }
}

