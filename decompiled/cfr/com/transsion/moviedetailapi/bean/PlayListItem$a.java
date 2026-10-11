/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.moviedetailapi.bean.PlayListIcon;
import com.transsion.moviedetailapi.bean.PlayListItem;
import java.io.Serializable;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

public final class PlayListItem$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     * Enabled aggressive block sorting
     */
    public final PlayListItem a(Parcel object) {
        Serializable serializable;
        int n8;
        Boolean bl;
        Object object2;
        void var2_5;
        String string2 = "parcel";
        Intrinsics.h(object, string2);
        String string3 = ((Parcel)object).readString();
        String string4 = ((Parcel)object).readString();
        String string5 = ((Parcel)object).readString();
        String string6 = ((Parcel)object).readString();
        int n9 = ((Parcel)object).readInt();
        int n10 = 0;
        Object object3 = null;
        if (n9 == 0) {
            n9 = 0;
            Object var2_3 = null;
        } else {
            Object t8 = PlayListIcon.CREATOR.createFromParcel((Parcel)object);
        }
        PlayListIcon playListIcon = var2_5;
        playListIcon = (PlayListIcon)var2_5;
        String string7 = ((Parcel)object).readString();
        String string8 = ((Parcel)object).readString();
        String string9 = ((Parcel)object).readString();
        n9 = ((Parcel)object).readInt();
        ArrayList<Serializable> arrayList = null;
        if (n9 == 0) {
            object2 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object2 = new ArrayList(n9);
            bl = null;
            for (n8 = 0; n8 != n9; ++n8) {
                serializable = ((Parcel)object).readSerializable();
                ((ArrayList)object2).add(serializable);
            }
        }
        String string10 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        int n11 = 1;
        if (n8 != 0) {
            n10 = ((Parcel)object).readInt();
            if (n10) {
                n10 = n11;
            } else {
                n10 = 0;
                object3 = null;
            }
            object3 = n10 != 0;
        }
        bl = object3;
        int n12 = ((Parcel)object).readInt();
        if (n12 == 0) {
            n11 = 0;
            serializable = null;
        }
        object3 = object;
        arrayList = object2;
        object2 = string10;
        return new PlayListItem(string3, string4, string5, string6, playListIcon, string7, string8, string9, arrayList, string10, bl, n11 != 0);
    }

    public final PlayListItem[] b(int n8) {
        return new PlayListItem[n8];
    }
}

