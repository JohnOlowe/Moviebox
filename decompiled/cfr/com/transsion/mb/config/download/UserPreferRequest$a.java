/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mb.config.download;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.mb.config.download.UserPreferRequest;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class UserPreferRequest$a
implements Parcelable.Creator {
    public final UserPreferRequest a(Parcel object) {
        Intrinsics.h(object, "parcel");
        object = ((Parcel)object).createStringArrayList();
        UserPreferRequest userPreferRequest = new UserPreferRequest((List)object);
        return userPreferRequest;
    }

    public final UserPreferRequest[] b(int n8) {
        return new UserPreferRequest[n8];
    }
}

