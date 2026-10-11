/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.memberapi.MemberRights;
import kotlin.jvm.internal.Intrinsics;

public final class MemberRights$a
implements Parcelable.Creator {
    public final MemberRights a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        MemberRights memberRights = new MemberRights(string2, (String)object);
        return memberRights;
    }

    public final MemberRights[] b(int n8) {
        return new MemberRights[n8];
    }
}

