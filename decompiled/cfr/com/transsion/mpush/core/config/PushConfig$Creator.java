/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.config;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.mpush.core.config.PushConfig;
import kotlin.jvm.internal.Intrinsics;

public final class PushConfig$Creator
implements Parcelable.Creator {
    public final PushConfig createFromParcel(Parcel object) {
        PushConfig pushConfig;
        Boolean bl;
        Boolean bl2;
        Object object2;
        Object object3;
        Boolean bl3;
        String string2;
        int n8;
        Intrinsics.h(object, "parcel");
        int n9 = ((Parcel)object).readInt();
        int n10 = 0;
        int n11 = 1;
        float f9 = Float.MIN_VALUE;
        if (n9) {
            n8 = n11;
        } else {
            n8 = 0;
            string2 = null;
        }
        String string3 = ((Parcel)object).readString();
        Object object4 = ((Parcel)object).readString();
        Object object5 = ((Parcel)object).readString();
        n9 = ((Parcel)object).readInt();
        if (!n9) {
            bl3 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            if (n9) {
                n9 = n11;
            } else {
                n9 = 0;
                object3 = null;
            }
            object3 = n9 != 0;
            bl3 = object3;
        }
        n9 = ((Parcel)object).readInt();
        if (!n9) {
            object2 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            if (n9) {
                n9 = n11;
            } else {
                n9 = 0;
                object3 = null;
            }
            object2 = object3 = Boolean.valueOf(n9 != 0);
        }
        n9 = ((Parcel)object).readInt();
        if (!n9) {
            bl2 = null;
        } else {
            n9 = ((Parcel)object).readInt();
            if (n9) {
                n9 = n11;
            } else {
                n9 = 0;
                object3 = null;
            }
            object3 = n9 != 0;
            bl2 = object3;
        }
        n9 = ((Parcel)object).readInt();
        if (!n9) {
            bl = null;
        } else {
            n9 = ((Parcel)object).readInt();
            if (n9) {
                n9 = n11;
            } else {
                n9 = 0;
                object3 = null;
            }
            object3 = n9 != 0;
            bl = object3;
        }
        n9 = ((Parcel)object).readInt();
        if (!n9) {
            boolean bl4 = false;
            object = null;
        } else {
            int n12 = ((Parcel)object).readInt();
            if (n12 != 0) {
                n10 = n11;
            }
            object = n10 != 0;
        }
        object3 = pushConfig;
        n10 = n8;
        String string4 = string3;
        string2 = object4;
        string3 = object5;
        object4 = bl3;
        object5 = object2;
        bl3 = bl;
        object2 = object;
        pushConfig = new PushConfig(n8 != 0, string4, string2, string3, (Boolean)object4, (Boolean)object5, bl2, bl, (Boolean)object);
        return pushConfig;
    }

    public final PushConfig[] newArray(int n8) {
        return new PushConfig[n8];
    }
}

