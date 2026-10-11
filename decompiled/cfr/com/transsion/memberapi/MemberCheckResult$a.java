/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.MemberCheckResult;
import com.transsion.memberapi.MemberRights;
import com.transsion.memberapi.ThreeInOnePopup;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class MemberCheckResult$a
implements Parcelable.Creator {
    public final MemberCheckResult a(Parcel parcel) {
        Object object;
        Object object2;
        Object object3;
        Object object4;
        ArrayList<Object> arrayList;
        Object object5;
        Object object6 = parcel;
        Object object7 = "parcel";
        Intrinsics.h(parcel, (String)object7);
        int n8 = parcel.readInt();
        int n9 = 0;
        int n10 = 1;
        ThreeInOnePopup threeInOnePopup = null;
        if (n8 == 0) {
            object5 = null;
        } else {
            n8 = parcel.readInt();
            if (n8 != 0) {
                n8 = n10;
            } else {
                n8 = 0;
                object7 = null;
            }
            object5 = object7 = Boolean.valueOf(n8 != 0);
        }
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        n8 = parcel.readInt();
        if (n8 == 0) {
            boolean bl = false;
            arrayList = null;
        } else {
            n8 = parcel.readInt();
            object4 = new ArrayList(n8);
            arrayList = null;
            for (int i8 = 0; i8 != n8; ++i8) {
                object3 = MemberRights.CREATOR.createFromParcel((Parcel)object6);
                ((ArrayList)object4).add(object3);
            }
            arrayList = object4;
        }
        n8 = parcel.readInt();
        if (n8 == 0) {
            object3 = null;
        } else {
            n8 = parcel.readInt();
            if (n8 != 0) {
                n8 = n10;
            } else {
                n8 = 0;
                object7 = null;
            }
            object3 = object7 = Boolean.valueOf(n8 != 0);
        }
        n8 = parcel.readInt();
        if (n8 == 0) {
            object2 = null;
        } else {
            n8 = parcel.readInt();
            if (n8 != 0) {
                n9 = n10;
            }
            object2 = object7 = Boolean.valueOf(n9 != 0);
        }
        n8 = parcel.readInt();
        if (n8 == 0) {
            object = null;
        } else {
            n8 = parcel.readInt();
            object = object7 = Integer.valueOf(n8);
        }
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        ArrayList<String> arrayList2 = parcel.createStringArrayList();
        n8 = parcel.readInt();
        if (n8 != 0) {
            object7 = ThreeInOnePopup.CREATOR;
            threeInOnePopup = object7.createFromParcel((Parcel)object6);
        }
        ThreeInOnePopup threeInOnePopup2 = threeInOnePopup;
        threeInOnePopup2 = threeInOnePopup;
        object4 = object6;
        object6 = new MemberCheckResult((Boolean)object5, string2, string3, string4, arrayList, (Boolean)object3, (Boolean)object2, (Integer)object, string5, string6, string7, arrayList2, threeInOnePopup2);
        return object6;
    }

    public final MemberCheckResult[] b(int n8) {
        return new MemberCheckResult[n8];
    }
}

