/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.OperatingResp;
import com.transsion.moviedetailapi.bean.PlayListItemBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class OperatingResp$a
implements Parcelable.Creator {
    public final OperatingResp a(Parcel object) {
        Object object2;
        Object object3;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object3 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            object2 = new ArrayList(n8);
            for (int i8 = 0; i8 != n8; ++i8) {
                Object t8 = PlayListItemBean.CREATOR.createFromParcel((Parcel)object);
                ((ArrayList)object2).add(t8);
            }
            object3 = object2;
        }
        object = ((Parcel)object).readString();
        object2 = new OperatingResp(string2, (List)object3, (String)object);
        return object2;
    }

    public final OperatingResp[] b(int n8) {
        return new OperatingResp[n8];
    }
}

