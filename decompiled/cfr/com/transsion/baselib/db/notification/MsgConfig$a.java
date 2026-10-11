/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.notification;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.db.notification.MsgConfig;
import kotlin.jvm.internal.Intrinsics;

public final class MsgConfig$a
implements Parcelable.Creator {
    public final MsgConfig a(Parcel object) {
        MsgConfig msgConfig;
        Boolean bl;
        Object object2;
        Boolean bl2;
        Object object3;
        Object object4;
        Boolean bl3;
        Intrinsics.h(object, "parcel");
        int n8 = ((Parcel)object).readInt();
        int n9 = 0;
        Boolean bl4 = null;
        int n10 = 1;
        String string2 = null;
        if (!n8) {
            bl3 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            if (n8) {
                n8 = n10;
            } else {
                n8 = 0;
                object4 = null;
            }
            object4 = n8 != 0;
            bl3 = object4;
        }
        n8 = ((Parcel)object).readInt();
        if (!n8) {
            object3 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            if (n8) {
                n8 = n10;
            } else {
                n8 = 0;
                object4 = null;
            }
            object3 = object4 = Boolean.valueOf(n8 != 0);
        }
        Object object5 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        if (!n8) {
            bl2 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            if (n8) {
                n8 = n10;
            } else {
                n8 = 0;
                object4 = null;
            }
            object4 = n8 != 0;
            bl2 = object4;
        }
        String string3 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        if (!n8) {
            object2 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            if (n8) {
                n8 = n10;
            } else {
                n8 = 0;
                object4 = null;
            }
            object2 = object4 = Boolean.valueOf(n8 != 0);
        }
        n8 = ((Parcel)object).readInt();
        if (!n8) {
            bl = null;
        } else {
            n8 = ((Parcel)object).readInt();
            if (n8) {
                n8 = n10;
            } else {
                n8 = 0;
                object4 = null;
            }
            object4 = n8 != 0;
            bl = object4;
        }
        String string4 = ((Parcel)object).readString();
        n8 = ((Parcel)object).readInt();
        if (!n8) {
            boolean bl5 = false;
            object = null;
        } else {
            int n11 = ((Parcel)object).readInt();
            if (n11 != 0) {
                n9 = n10;
            }
            object = n9 != 0;
        }
        object4 = msgConfig;
        bl4 = bl3;
        Boolean bl6 = object3;
        string2 = object5;
        bl3 = bl2;
        object3 = string3;
        object5 = object2;
        bl2 = bl;
        string3 = string4;
        object2 = object;
        msgConfig = new MsgConfig(bl4, bl6, string2, bl3, (String)object3, (Boolean)object5, bl, string4, (Boolean)object);
        return msgConfig;
    }

    public final MsgConfig[] b(int n8) {
        return new MsgConfig[n8];
    }
}

