/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.PlayListIcon;
import kotlin.jvm.internal.Intrinsics;

public final class PlayListIcon$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final PlayListIcon a(Parcel object) {
        Boolean bl;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        int bl2 = ((Parcel)object).readInt();
        if (bl2 == 0) {
            boolean bl3 = false;
            bl = null;
        } else {
            void var5_10;
            int n8 = ((Parcel)object).readInt();
            if (n8 != 0) {
                boolean bl4 = true;
            } else {
                boolean bl5 = false;
                bl = null;
            }
            bl = (boolean)var5_10;
        }
        object = ((Parcel)object).readString();
        PlayListIcon playListIcon = new PlayListIcon(string2, string3, bl, (String)object);
        return playListIcon;
    }

    public final PlayListIcon[] b(int n8) {
        return new PlayListIcon[n8];
    }
}

