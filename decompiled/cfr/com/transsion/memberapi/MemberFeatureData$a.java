/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.MemberFeatureData;
import kotlin.jvm.internal.Intrinsics;

public final class MemberFeatureData$a
implements Parcelable.Creator {
    public final MemberFeatureData a(Parcel object) {
        MemberFeatureData memberFeatureData;
        Object object2;
        Object object3;
        Integer n8;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        int n9 = ((Parcel)object).readInt();
        Integer n10 = null;
        if (n9 == 0) {
            n8 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object3 = n9;
            n8 = object3;
        }
        n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            object2 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object2 = object3 = Integer.valueOf(n9);
        }
        object = ((Parcel)object).readString();
        object3 = memberFeatureData;
        n10 = n8;
        n8 = object2;
        object2 = object;
        memberFeatureData = new MemberFeatureData(string2, string3, string4, n10, n8, (String)object);
        return memberFeatureData;
    }

    public final MemberFeatureData[] b(int n8) {
        return new MemberFeatureData[n8];
    }
}

