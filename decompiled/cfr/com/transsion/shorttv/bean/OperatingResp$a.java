/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.shorttv.bean.OperateItem;
import com.transsion.shorttv.bean.OperatingResp;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class OperatingResp$a
implements Parcelable.Creator {
    public final OperatingResp a(Parcel object) {
        OperatingResp operatingResp;
        String string2;
        Object object2;
        Object object3 = "parcel";
        Intrinsics.h(object, (String)object3);
        int n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object3 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            object2 = new ArrayList(n8);
            string2 = null;
            for (int i8 = 0; i8 != n8; ++i8) {
                operatingResp = OperateItem.CREATOR.createFromParcel((Parcel)object);
                ((ArrayList)object2).add(operatingResp);
            }
            object3 = object2;
        }
        object2 = ((Parcel)object).readString();
        string2 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        operatingResp = new OperatingResp((List)object3, (String)object2, string2, (String)object);
        return operatingResp;
    }

    public final OperatingResp[] b(int n8) {
        return new OperatingResp[n8];
    }
}

