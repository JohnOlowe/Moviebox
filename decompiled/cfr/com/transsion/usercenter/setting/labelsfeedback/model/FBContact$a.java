/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.labelsfeedback.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.usercenter.setting.labelsfeedback.model.FBContact;
import com.transsnet.loginapi.bean.Country;
import kotlin.jvm.internal.Intrinsics;

public final class FBContact$a
implements Parcelable.Creator {
    public final FBContact a(Parcel object) {
        Intrinsics.h(object, "parcel");
        Country country = (Country)((Parcel)object).readSerializable();
        object = ((Parcel)object).readString();
        FBContact fBContact = new FBContact(country, (String)object);
        return fBContact;
    }

    public final FBContact[] b(int n8) {
        return new FBContact[n8];
    }
}

