/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mb.config.download;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.mb.config.download.UserPreferRequest$a;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class UserPreferRequest
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final List ids;

    static {
        UserPreferRequest$a userPreferRequest$a = new UserPreferRequest$a();
        CREATOR = userPreferRequest$a;
    }

    public UserPreferRequest(List list2) {
        Intrinsics.h(list2, "ids");
        this.ids = list2;
    }

    public static /* synthetic */ UserPreferRequest copy$default(UserPreferRequest userPreferRequest, List list2, int n8, Object object) {
        if ((n8 &= 1) != 0) {
            list2 = userPreferRequest.ids;
        }
        return userPreferRequest.copy(list2);
    }

    public final List component1() {
        return this.ids;
    }

    public final UserPreferRequest copy(List list2) {
        Intrinsics.h(list2, "ids");
        UserPreferRequest userPreferRequest = new UserPreferRequest(list2);
        return userPreferRequest;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UserPreferRequest;
        if (!bl2) {
            return false;
        }
        object = (UserPreferRequest)object;
        List list2 = this.ids;
        object = ((UserPreferRequest)object).ids;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getIds() {
        return this.ids;
    }

    public int hashCode() {
        return ((Object)this.ids).hashCode();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UserPreferRequest(ids=");
        List list2 = this.ids;
        stringBuilder.append(list2);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        List list2 = this.ids;
        parcel.writeStringList(list2);
    }
}

