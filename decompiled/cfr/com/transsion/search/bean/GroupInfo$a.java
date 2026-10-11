/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.Cover;
import com.transsion.search.bean.GroupInfo;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class GroupInfo$a
implements Parcelable.Creator {
    /*
     * Enabled aggressive block sorting
     */
    public final GroupInfo a(Parcel parcel) {
        GroupInfo groupInfo;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        Object object = parcel.readSerializable();
        Serializable serializable = object;
        serializable = (Cover)object;
        int n8 = parcel.readInt();
        if (n8 == 0) {
            n8 = 0;
            object = null;
        } else {
            long l8 = parcel.readLong();
            object = l8;
        }
        Serializable serializable2 = object;
        String string4 = parcel.readString();
        ArrayList<String> arrayList = parcel.createStringArrayList();
        object = groupInfo;
        return new GroupInfo(string2, string3, (Cover)serializable, (Long)serializable2, string4, arrayList);
    }

    public final GroupInfo[] b(int n8) {
        return new GroupInfo[n8];
    }
}

