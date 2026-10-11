/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mb.config.download;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.mb.config.download.UserPreferOption;
import kotlin.jvm.internal.Intrinsics;

public final class UserPreferOption$a
implements Parcelable.Creator {
    public final UserPreferOption a(Parcel object) {
        Intrinsics.h(object, "parcel");
        String string2 = ((Parcel)object).readString();
        object = ((Parcel)object).readString();
        UserPreferOption userPreferOption = new UserPreferOption(string2, (String)object);
        return userPreferOption;
    }

    public final UserPreferOption[] b(int n8) {
        return new UserPreferOption[n8];
    }
}

