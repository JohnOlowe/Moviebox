/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.FeatureRights;
import com.transsion.memberapi.MemberFeatureData;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class FeatureRights$a
implements Parcelable.Creator {
    public final FeatureRights a(Parcel object) {
        Object object2 = "parcel";
        Intrinsics.h(object, (String)object2);
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object = null;
        } else {
            n8 = ((Parcel)object).readInt();
            ArrayList arrayList = new ArrayList(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                Object t8 = MemberFeatureData.CREATOR.createFromParcel((Parcel)object);
                arrayList.add(t8);
            }
            object = arrayList;
        }
        object2 = new FeatureRights((List)object);
        return object2;
    }

    public final FeatureRights[] b(int n8) {
        return new FeatureRights[n8];
    }
}

