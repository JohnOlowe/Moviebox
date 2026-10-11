/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv_pugc.bean.BannerBean;
import com.transsion.shorttv_pugc.bean.BannerData;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class BannerBean$b
implements Parcelable.Creator {
    public final BannerBean a(Parcel object) {
        String string2;
        Object object2;
        ArrayList arrayList;
        Object object3;
        Object object4 = "parcel";
        Intrinsics.h(object, (String)object4);
        int n8 = ((Parcel)object).readInt();
        int n9 = 1;
        if (n8 == 0) {
            object3 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            if (n8 != 0) {
                n8 = n9;
            } else {
                n8 = 0;
                object4 = null;
            }
            object3 = object4 = Boolean.valueOf(n8 != 0);
        }
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            boolean bl = false;
            arrayList = null;
        } else {
            n8 = ((Parcel)object).readInt();
            object2 = new ArrayList(n8);
            arrayList = null;
            for (int i8 = 0; i8 != n8; ++i8) {
                int n10 = ((Parcel)object).readInt();
                if (n10 == 0) {
                    n10 = 0;
                    string2 = null;
                } else {
                    string2 = BannerData.CREATOR.createFromParcel((Parcel)object);
                }
                ((ArrayList)object2).add(string2);
            }
            arrayList = object2;
        }
        string2 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        int n11 = n8 != 0 ? n9 : 0;
        String string3 = ((Parcel)object).readString();
        object2 = object;
        object = new BannerBean((Boolean)object3, arrayList, string2, n11 != 0, string3);
        return object;
    }

    public final BannerBean[] b(int n8) {
        return new BannerBean[n8];
    }
}

