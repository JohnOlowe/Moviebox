/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.search.bean.HotCover;
import com.transsion.search.bean.HotSubject;
import kotlin.jvm.internal.Intrinsics;

public final class HotSubject$a
implements Parcelable.Creator {
    public final HotSubject a(Parcel object) {
        HotSubject hotSubject;
        Object object2;
        Object object3;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        Object object4 = null;
        if (n8 == 0) {
            object3 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            object3 = object2 = Integer.valueOf(n8);
        }
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        String string5 = ((Parcel)object).readString();
        Object object5 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            object2 = HotCover.CREATOR;
            object4 = object2.createFromParcel((Parcel)object);
        }
        Object object6 = object4;
        object6 = (HotCover)object4;
        String string6 = ((Parcel)object).readString();
        String string7 = ((Parcel)object).readString();
        Object object7 = ((Parcel)object).readString();
        object2 = HotSubject.class.getClassLoader();
        object = (VipInfo)((Parcel)object).readParcelable((ClassLoader)object2);
        object2 = hotSubject;
        object4 = object3;
        object3 = string3;
        string3 = string4;
        string4 = string5;
        string5 = object5;
        object5 = object6;
        object6 = string6;
        string6 = string7;
        string7 = object7;
        object7 = object;
        hotSubject = new HotSubject(string2, (Integer)object4, (String)object3, string3, string4, string5, (HotCover)object5, (String)object6, string6, string7, (VipInfo)object);
        return hotSubject;
    }

    public final HotSubject[] b(int n8) {
        return new HotSubject[n8];
    }
}

