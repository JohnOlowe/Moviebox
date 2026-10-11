/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.HomeTabItem;
import com.transsion.home.bean.NameImage;
import kotlin.jvm.internal.Intrinsics;

public final class HomeTabItem$a
implements Parcelable.Creator {
    public final HomeTabItem a(Parcel object) {
        HomeTabItem homeTabItem;
        Object object2;
        Object object3;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        Integer n9 = null;
        if (n8 == 0) {
            object3 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            object3 = object2 = Integer.valueOf(n8);
        }
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        Object object4 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object2 = null;
        } else {
            object2 = NameImage.CREATOR.createFromParcel((Parcel)object);
        }
        Object object5 = object2;
        object5 = (NameImage)object2;
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object2 = null;
        } else {
            object2 = NameImage.CREATOR.createFromParcel((Parcel)object);
        }
        Object object6 = object2;
        object6 = (NameImage)object2;
        Object object7 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            boolean bl = false;
            object = null;
        } else {
            int n10 = ((Parcel)object).readInt();
            if (n10) {
                n10 = 1;
            } else {
                n10 = 0;
                object = null;
            }
            object = n10 != 0;
        }
        object2 = homeTabItem;
        n9 = object3;
        object3 = string3;
        string3 = string4;
        string4 = object4;
        object4 = object5;
        object5 = object6;
        object6 = object7;
        object7 = object;
        homeTabItem = new HomeTabItem(string2, n9, (String)object3, string3, string4, (NameImage)object4, (NameImage)object5, (String)object6, (Boolean)object);
        return homeTabItem;
    }

    public final HomeTabItem[] b(int n8) {
        return new HomeTabItem[n8];
    }
}

