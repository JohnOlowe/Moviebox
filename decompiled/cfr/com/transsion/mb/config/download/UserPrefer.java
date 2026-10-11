/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mb.config.download;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.mb.config.download.UserPrefer$a;
import com.transsion.mb.config.download.UserPreferOption;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UserPrefer
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final int days;
    private final List options;

    static {
        UserPrefer$a userPrefer$a = new UserPrefer$a();
        CREATOR = userPrefer$a;
    }

    public UserPrefer(int n8, List list2) {
        this.days = n8;
        this.options = list2;
    }

    public /* synthetic */ UserPrefer(int n8, List list2, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 1) != 0) {
            n8 = 0;
        }
        this(n8, list2);
    }

    public static /* synthetic */ UserPrefer copy$default(UserPrefer userPrefer, int n8, List list2, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = userPrefer.days;
        }
        if ((n9 &= 2) != 0) {
            list2 = userPrefer.options;
        }
        return userPrefer.copy(n8, list2);
    }

    public final int component1() {
        return this.days;
    }

    public final List component2() {
        return this.options;
    }

    public final UserPrefer copy(int n8, List list2) {
        UserPrefer userPrefer = new UserPrefer(n8, list2);
        return userPrefer;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof UserPrefer;
        if (n8 == 0) {
            return false;
        }
        object = (UserPrefer)object;
        n8 = this.days;
        int n9 = ((UserPrefer)object).days;
        if (n8 != n9) {
            return false;
        }
        List list2 = this.options;
        object = ((UserPrefer)object).options;
        boolean bl2 = Intrinsics.c(list2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final int getDays() {
        return this.days;
    }

    public final List getOptions() {
        return this.options;
    }

    public int hashCode() {
        int n8;
        int n9 = this.days * 31;
        List list2 = this.options;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        return n9 + n8;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UserPrefer(days=");
        int n8 = this.days;
        stringBuilder.append(n8);
        stringBuilder.append(", options=");
        List list2 = this.options;
        stringBuilder.append(list2);
        stringBuilder.append(')');
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        int n9 = this.days;
        parcel.writeInt(n9);
        Object object = this.options;
        if (object == null) {
            n8 = 0;
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            int n10 = object.size();
            parcel.writeInt(n10);
            object = object.iterator();
            while ((n10 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                UserPreferOption userPreferOption = (UserPreferOption)object.next();
                userPreferOption.writeToParcel(parcel, n8);
            }
        }
    }
}

