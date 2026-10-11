/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.net;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.usercenter.net.CreateModifyUserInfoRequestEntity;
import kotlin.jvm.internal.Intrinsics;

public final class CreateModifyUserInfoRequestEntity$a
implements Parcelable.Creator {
    public final CreateModifyUserInfoRequestEntity a(Parcel parcel) {
        Intrinsics.h(parcel, "parcel");
        String string2 = parcel.readString();
        String string3 = parcel.readString();
        String string4 = parcel.readString();
        int n8 = parcel.readInt();
        String string5 = parcel.readString();
        String string6 = parcel.readString();
        String string7 = parcel.readString();
        String string8 = parcel.readString();
        CreateModifyUserInfoRequestEntity createModifyUserInfoRequestEntity = new CreateModifyUserInfoRequestEntity(string2, string3, string4, n8, string5, string6, string7, string8);
        return createModifyUserInfoRequestEntity;
    }

    public final CreateModifyUserInfoRequestEntity[] b(int n8) {
        return new CreateModifyUserInfoRequestEntity[n8];
    }
}

