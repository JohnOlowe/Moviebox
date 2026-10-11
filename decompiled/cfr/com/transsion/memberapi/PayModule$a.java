/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.PayModule;
import com.transsion.memberapi.ThreeInOnePopupTitle;
import kotlin.jvm.internal.Intrinsics;

public final class PayModule$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final PayModule a(Parcel object) {
        Boolean bl;
        Intrinsics.h(object, "parcel");
        int bl2 = ((Parcel)object).readInt();
        ThreeInOnePopupTitle threeInOnePopupTitle = null;
        if (bl2 == 0) {
            boolean bl3 = false;
            bl = null;
        } else {
            void var3_8;
            int n8 = ((Parcel)object).readInt();
            if (n8 != 0) {
                boolean bl4 = true;
            } else {
                boolean bl5 = false;
                bl = null;
            }
            bl = (boolean)var3_8;
        }
        String string2 = ((Parcel)object).readString();
        int n9 = ((Parcel)object).readInt();
        if (n9 != 0) {
            threeInOnePopupTitle = ThreeInOnePopupTitle.CREATOR.createFromParcel((Parcel)object);
        }
        threeInOnePopupTitle = threeInOnePopupTitle;
        object = ((Parcel)object).readString();
        PayModule payModule = new PayModule(bl, string2, threeInOnePopupTitle, (String)object);
        return payModule;
    }

    public final PayModule[] b(int n8) {
        return new PayModule[n8];
    }
}

