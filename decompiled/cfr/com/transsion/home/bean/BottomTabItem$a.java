/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.Badge;
import com.transsion.home.bean.BottomTabItem;
import com.transsion.home.bean.GradeBean;
import com.transsion.home.bean.HomeTabItem;
import com.transsion.home.bean.Icon;
import com.transsion.home.bean.Text;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class BottomTabItem$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final BottomTabItem a(Parcel parcel) {
        void var7_12;
        Object object;
        Parcelable parcelable;
        Icon icon;
        ArrayList<Icon> arrayList;
        Object object2 = parcel;
        String string2 = "parcel";
        Intrinsics.h(parcel, string2);
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        String string5 = parcel.readString();
        int bl = parcel.readInt();
        int n8 = 0;
        Object object3 = null;
        Object object4 = null;
        if (bl == 0) {
            arrayList = null;
        } else {
            int n9 = parcel.readInt();
            arrayList = new ArrayList<Icon>(n9);
            icon = null;
            for (int i8 = 0; i8 != n9; ++i8) {
                int n10 = parcel.readInt();
                if (n10 == 0) {
                    n10 = 0;
                    parcelable = null;
                } else {
                    parcelable = (Parcelable)HomeTabItem.CREATOR.createFromParcel((Parcel)object2);
                }
                arrayList.add((Icon)parcelable);
            }
        }
        int n11 = parcel.readInt();
        if (n11 != 0) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
            string2 = null;
        }
        n8 = parcel.readInt();
        if (n8 == 0) {
            n8 = 0;
            object3 = null;
        } else {
            object3 = Icon.CREATOR.createFromParcel((Parcel)object2);
        }
        icon = object3;
        icon = (Icon)object3;
        n8 = parcel.readInt();
        if (n8 == 0) {
            n8 = 0;
            object3 = null;
        } else {
            object3 = Text.CREATOR.createFromParcel((Parcel)object2);
        }
        parcelable = object3;
        parcelable = (Text)object3;
        n8 = parcel.readInt();
        if (n8 == 0) {
            object = null;
        } else {
            n8 = parcel.readInt();
            object = object3 = Integer.valueOf(n8);
        }
        String string6 = parcel.readString();
        n8 = parcel.readInt();
        if (n8 == 0) {
            n8 = 0;
            object3 = null;
        } else {
            object3 = Badge.CREATOR.createFromParcel((Parcel)object2);
        }
        Object object5 = object3;
        object5 = (Badge)object3;
        String string7 = parcel.readString();
        n8 = parcel.readInt();
        if (n8 != 0) {
            object3 = GradeBean.CREATOR;
            object4 = object3.createFromParcel((Parcel)object2);
        }
        GradeBean gradeBean = object4;
        gradeBean = (GradeBean)object4;
        String string8 = parcel.readString();
        object3 = object2;
        object4 = arrayList;
        object2 = new BottomTabItem(string3, string4, string5, arrayList, (boolean)var7_12, icon, (Text)parcelable, (Integer)object, string6, (Badge)object5, string7, gradeBean, string8);
        return object2;
    }

    public final BottomTabItem[] b(int n8) {
        return new BottomTabItem[n8];
    }
}

