/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.AllMemberRightsData;
import com.transsion.memberapi.RightsMapData;
import kotlin.jvm.internal.Intrinsics;

public final class AllMemberRightsData$a
implements Parcelable.Creator {
    public final AllMemberRightsData a(Parcel object) {
        Intrinsics.h(object, "parcel");
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object = null;
        } else {
            Parcelable.Creator creator = RightsMapData.CREATOR;
            object = creator.createFromParcel((Parcel)object);
        }
        object = (RightsMapData)object;
        AllMemberRightsData allMemberRightsData = new AllMemberRightsData((RightsMapData)object);
        return allMemberRightsData;
    }

    public final AllMemberRightsData[] b(int n8) {
        return new AllMemberRightsData[n8];
    }
}

