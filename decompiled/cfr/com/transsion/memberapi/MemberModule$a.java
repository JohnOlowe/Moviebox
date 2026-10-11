/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.MemberModule;
import com.transsion.memberapi.ThreeInOnePopupTitle;
import kotlin.jvm.internal.Intrinsics;

public final class MemberModule$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final MemberModule a(Parcel parcel) {
        Boolean bl;
        Intrinsics.h(parcel, "parcel");
        int bl2 = parcel.readInt();
        ThreeInOnePopupTitle threeInOnePopupTitle = null;
        if (bl2 == 0) {
            boolean bl3 = false;
            bl = null;
        } else {
            void var3_8;
            int n8 = parcel.readInt();
            if (n8 != 0) {
                boolean bl4 = true;
            } else {
                boolean bl5 = false;
                bl = null;
            }
            bl = (boolean)var3_8;
        }
        String string2 = parcel.readString();
        int n9 = parcel.readInt();
        if (n9 != 0) {
            threeInOnePopupTitle = ThreeInOnePopupTitle.CREATOR.createFromParcel(parcel);
        }
        threeInOnePopupTitle = threeInOnePopupTitle;
        MemberModule memberModule = new MemberModule(bl, string2, threeInOnePopupTitle);
        return memberModule;
    }

    public final MemberModule[] b(int n8) {
        return new MemberModule[n8];
    }
}

