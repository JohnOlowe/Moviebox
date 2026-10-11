/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.notification;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.db.notification.MsgBean;
import com.transsion.baselib.db.notification.MsgConfig;
import com.transsion.baselib.db.notification.PullMsgResp;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class PullMsgResp$a
implements Parcelable.Creator {
    public final PullMsgResp a(Parcel object) {
        ArrayList<Object> arrayList;
        int n8;
        ArrayList arrayList2;
        Object object2 = "parcel";
        Intrinsics.h(object, (String)object2);
        int n9 = ((Parcel)object).readInt();
        int n10 = 0;
        ArrayList<Object> arrayList3 = null;
        if (n9 == 0) {
            arrayList2 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            arrayList2 = new ArrayList(n9);
            for (n8 = 0; n8 != n9; ++n8) {
                int n11 = ((Parcel)object).readInt();
                if (n11 == 0) {
                    n11 = 0;
                    arrayList = null;
                } else {
                    arrayList = (ArrayList<Object>)MsgBean.CREATOR.createFromParcel((Parcel)object);
                }
                arrayList2.add(arrayList);
            }
        }
        n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            n9 = 0;
            object2 = null;
        } else {
            object2 = MsgConfig.CREATOR.createFromParcel((Parcel)object);
        }
        object2 = (MsgConfig)object2;
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            n8 = ((Parcel)object).readInt();
            arrayList = new ArrayList<Object>(n8);
            while (n10 != n8) {
                Object e9;
                int n12 = ((Parcel)object).readInt();
                if (n12 == 0) {
                    n12 = 0;
                    e9 = null;
                } else {
                    e9 = MsgBean.CREATOR.createFromParcel((Parcel)object);
                }
                arrayList.add(e9);
                ++n10;
            }
            arrayList3 = arrayList;
        }
        object = new PullMsgResp(arrayList2, (MsgConfig)object2, arrayList3);
        return object;
    }

    public final PullMsgResp[] b(int n8) {
        return new PullMsgResp[n8];
    }
}

