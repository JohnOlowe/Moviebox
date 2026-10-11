/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.notification;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.db.notification.PermanentMsgBean;
import com.transsion.baselib.db.notification.PermanentMsgResp;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class PermanentMsgResp$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final PermanentMsgResp a(Parcel object) {
        Object object2 = "parcel";
        Intrinsics.h(object, (String)object2);
        int bl = ((Parcel)object).readInt();
        int n8 = 0;
        ArrayList<Object> arrayList = null;
        if (bl == 0) {
            boolean bl2 = false;
            object2 = null;
        } else {
            void var3_8;
            int n9 = ((Parcel)object).readInt();
            if (n9 != 0) {
                boolean bl3 = true;
            } else {
                boolean bl4 = false;
                object2 = null;
            }
            object2 = (boolean)var3_8;
        }
        int n10 = ((Parcel)object).readInt();
        if (n10 != 0) {
            n10 = ((Parcel)object).readInt();
            ArrayList<Object> arrayList2 = new ArrayList<Object>(n10);
            while (n8 != n10) {
                Object e9;
                int n11 = ((Parcel)object).readInt();
                if (n11 == 0) {
                    n11 = 0;
                    e9 = null;
                } else {
                    e9 = PermanentMsgBean.CREATOR.createFromParcel((Parcel)object);
                }
                arrayList2.add(e9);
                ++n8;
            }
            arrayList = arrayList2;
        }
        object = new PermanentMsgResp((Boolean)object2, arrayList);
        return object;
    }

    public final PermanentMsgResp[] b(int n8) {
        return new PermanentMsgResp[n8];
    }
}

