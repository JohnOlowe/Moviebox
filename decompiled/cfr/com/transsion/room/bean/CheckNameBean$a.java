/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.bean.CheckNameBean;
import kotlin.jvm.internal.Intrinsics;

public final class CheckNameBean$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final CheckNameBean a(Parcel parcel) {
        void var4_7;
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        int bl = parcel.readInt();
        if (bl != 0) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
            parcel = null;
        }
        CheckNameBean checkNameBean = new CheckNameBean(string2, (boolean)var4_7);
        return checkNameBean;
    }

    public final CheckNameBean[] b(int n8) {
        return new CheckNameBean[n8];
    }
}

