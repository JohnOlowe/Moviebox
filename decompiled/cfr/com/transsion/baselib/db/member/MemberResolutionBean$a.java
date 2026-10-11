/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baselib.db.member;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.baselib.db.member.MemberResolutionBean;
import kotlin.jvm.internal.Intrinsics;

public final class MemberResolutionBean$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final MemberResolutionBean a(Parcel object) {
        MemberResolutionBean memberResolutionBean;
        Object object2;
        Object object3;
        Boolean bl;
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        int n8 = ((Parcel)object).readInt();
        int n9 = ((Parcel)object).readInt();
        int bl2 = ((Parcel)object).readInt();
        boolean bl3 = false;
        boolean bl4 = true;
        if (bl2 == 0) {
            bl = null;
        } else {
            void var6_10;
            int n10 = ((Parcel)object).readInt();
            if (n10 != 0) {
                boolean bl5 = bl4;
            } else {
                boolean bl6 = false;
                object3 = null;
            }
            object3 = (boolean)var6_10;
            bl = object3;
        }
        int n11 = ((Parcel)object).readInt();
        if (n11 == 0) {
            bl4 = false;
            object2 = null;
        } else {
            int n12 = ((Parcel)object).readInt();
            if (n12 != 0) {
                bl3 = bl4;
            }
            object2 = object = Boolean.valueOf(bl3);
        }
        object3 = memberResolutionBean;
        memberResolutionBean = new MemberResolutionBean(string2, n8, n9, bl, (Boolean)object2);
        return memberResolutionBean;
    }

    public final MemberResolutionBean[] b(int n8) {
        return new MemberResolutionBean[n8];
    }
}

