/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.kids;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.kids.KidsProfile;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class KidsProfile$a
implements Parcelable.Creator {
    public final KidsProfile a(Parcel object) {
        KidsProfile kidsProfile;
        Object object2;
        Object object3;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        String string3 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        int n9 = ((Parcel)object).readInt();
        Integer n10 = null;
        if (n9 == 0) {
            object3 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            object3 = object2 = Integer.valueOf(n9);
        }
        String string4 = ((Parcel)object).readString();
        String string5 = ((Parcel)object).readString();
        Object object4 = ((Parcel)object).readString();
        Object object5 = ((Parcel)object).createStringArrayList();
        n9 = ((Parcel)object).readInt();
        if (n9 == 0) {
            boolean bl = false;
            object = null;
        } else {
            int n11 = ((Parcel)object).readInt();
            object = n11;
        }
        object2 = kidsProfile;
        n10 = object3;
        object3 = string4;
        string4 = string5;
        string5 = object4;
        object4 = object5;
        object5 = object;
        kidsProfile = new KidsProfile(string2, string3, n8, n10, (String)object3, string4, string5, (List)object4, (Integer)object);
        return kidsProfile;
    }

    public final KidsProfile[] b(int n8) {
        return new KidsProfile[n8];
    }
}

