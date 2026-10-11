/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mb.config.download;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.mb.config.download.UserPrefer;
import com.transsion.mb.config.download.UserPreferOption;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class UserPrefer$a
implements Parcelable.Creator {
    public final UserPrefer a(Parcel object) {
        String string2 = "parcel";
        Intrinsics.h(object, string2);
        int n8 = ((Parcel)object).readInt();
        int n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            object = null;
        } else {
            n9 = ((Parcel)object).readInt();
            ArrayList arrayList = new ArrayList(n9);
            for (int i8 = 0; i8 != n9; ++i8) {
                Object t8 = UserPreferOption.CREATOR.createFromParcel((Parcel)object);
                arrayList.add(t8);
            }
            object = arrayList;
        }
        UserPrefer userPrefer = new UserPrefer(n8, (List)object);
        return userPrefer;
    }

    public final UserPrefer[] b(int n8) {
        return new UserPrefer[n8];
    }
}

