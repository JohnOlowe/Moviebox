/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mpush.core.config;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.mpush.core.config.PagerConfig$Creator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PagerConfig
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final boolean hasMore;
    private final String nextPage;
    private final String page;
    private final int perPage;
    private final int totalCount;

    static {
        PagerConfig$Creator pagerConfig$Creator = new PagerConfig$Creator();
        CREATOR = pagerConfig$Creator;
    }

    public PagerConfig(boolean bl, String string2, String string3, int n8, int n9) {
        this.hasMore = bl;
        this.nextPage = string2;
        this.page = string3;
        this.perPage = n8;
        this.totalCount = n9;
    }

    public /* synthetic */ PagerConfig(boolean bl, String string2, String string3, int n8, int n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11 = n10 & 2;
        String string4 = n11 != 0 ? null : string2;
        int n12 = n10 & 4;
        String string5 = n12 != 0 ? null : string3;
        n12 = n10 & 8;
        string3 = null;
        int n13 = n12 != 0 ? 0 : n8;
        n12 = n10 & 0x10;
        int n14 = n12 != 0 ? 0 : n9;
        this(bl, string4, string5, n13, n14);
    }

    public static /* synthetic */ PagerConfig copy$default(PagerConfig pagerConfig, boolean bl, String object, String string2, int n8, int n9, int n10, Object object2) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            bl = pagerConfig.hasMore;
        }
        if ((n11 = n10 & 2) != 0) {
            object = pagerConfig.nextPage;
        }
        object2 = object;
        int n12 = n10 & 4;
        if (n12 != 0) {
            string2 = pagerConfig.page;
        }
        String string3 = string2;
        n12 = n10 & 8;
        if (n12 != 0) {
            n8 = pagerConfig.perPage;
        }
        int n13 = n8;
        n12 = n10 & 0x10;
        if (n12 != 0) {
            n9 = pagerConfig.totalCount;
        }
        object = pagerConfig;
        n10 = n13;
        n11 = n9;
        return pagerConfig.copy(bl, (String)object2, string3, n13, n9);
    }

    public final boolean component1() {
        return this.hasMore;
    }

    public final String component2() {
        return this.nextPage;
    }

    public final String component3() {
        return this.page;
    }

    public final int component4() {
        return this.perPage;
    }

    public final int component5() {
        return this.totalCount;
    }

    public final PagerConfig copy(boolean bl, String string2, String string3, int n8, int n9) {
        PagerConfig pagerConfig = new PagerConfig(bl, string2, string3, n8, n9);
        return pagerConfig;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof PagerConfig;
        if (n8 == 0) {
            return false;
        }
        object = (PagerConfig)object;
        n8 = this.hasMore;
        int n9 = ((PagerConfig)object).hasMore;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.nextPage;
        String string3 = ((PagerConfig)object).nextPage;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.page;
        string3 = ((PagerConfig)object).page;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.perPage;
        n9 = ((PagerConfig)object).perPage;
        if (n8 != n9) {
            return false;
        }
        n8 = this.totalCount;
        int n10 = ((PagerConfig)object).totalCount;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getNextPage() {
        return this.nextPage;
    }

    public final String getPage() {
        return this.page;
    }

    public final int getPerPage() {
        return this.perPage;
    }

    public final int getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        int n8;
        int n9 = e.a(this.hasMore) * 31;
        String string2 = this.nextPage;
        int n10 = 0;
        if (string2 == null) {
            n8 = 0;
            string2 = null;
        } else {
            n8 = string2.hashCode();
        }
        n9 = (n9 + n8) * 31;
        string2 = this.page;
        if (string2 != null) {
            n10 = string2.hashCode();
        }
        n9 = (n9 + n10) * 31;
        n8 = this.perPage;
        n9 = (n9 + n8) * 31;
        n8 = this.totalCount;
        return n9 + n8;
    }

    public String toString() {
        boolean bl = this.hasMore;
        String string2 = this.nextPage;
        String string3 = this.page;
        int n8 = this.perPage;
        int n9 = this.totalCount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PagerConfig(hasMore=");
        stringBuilder.append(bl);
        stringBuilder.append(", nextPage=");
        stringBuilder.append(string2);
        stringBuilder.append(", page=");
        stringBuilder.append(string3);
        stringBuilder.append(", perPage=");
        stringBuilder.append(n8);
        stringBuilder.append(", totalCount=");
        stringBuilder.append(n9);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        n8 = this.hasMore ? 1 : 0;
        parcel.writeInt(n8);
        String string2 = this.nextPage;
        parcel.writeString(string2);
        string2 = this.page;
        parcel.writeString(string2);
        n8 = this.perPage;
        parcel.writeInt(n8);
        n8 = this.totalCount;
        parcel.writeInt(n8);
    }
}

