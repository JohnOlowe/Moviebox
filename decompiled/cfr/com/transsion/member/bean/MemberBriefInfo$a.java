/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.member.bean.MemberBriefInfo;
import kotlin.jvm.internal.Intrinsics;

public final class MemberBriefInfo$a
implements Parcelable.Creator {
    /*
     * WARNING - void declaration
     */
    public final MemberBriefInfo a(Parcel object) {
        void var3_6;
        Intrinsics.h(object, "parcel");
        int bl = ((Parcel)object).readInt();
        if (bl != 0) {
            boolean bl2 = true;
        } else {
            boolean bl3 = false;
        }
        int n8 = ((Parcel)object).readInt();
        object = ((Parcel)object).readString();
        MemberBriefInfo memberBriefInfo = new MemberBriefInfo((boolean)var3_6, n8, (String)object);
        return memberBriefInfo;
    }

    public final MemberBriefInfo[] b(int n8) {
        return new MemberBriefInfo[n8];
    }
}

