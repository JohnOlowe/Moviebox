/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.s;
import androidx.compose.foundation.e;
import com.transsion.search_pugc.bean.UGCPager$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCPager
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final boolean hasMore;
    private final String nextPage;
    private final String page;
    private final int perPage;
    private final long totalCount;

    static {
        UGCPager$a uGCPager$a = new UGCPager$a();
        CREATOR = uGCPager$a;
    }

    public UGCPager() {
        this(false, null, null, 0, 0L, 31, null);
    }

    public UGCPager(boolean bl, String string2, String string3, int n8, long l8) {
        Intrinsics.h(string2, "nextPage");
        Intrinsics.h(string3, "page");
        this.hasMore = bl;
        this.nextPage = string2;
        this.page = string3;
        this.perPage = n8;
        this.totalCount = l8;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ UGCPager(boolean bl, String string2, String string3, int n8, long l8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        void var9_15;
        long l9;
        String string4;
        void var2_6;
        void var7_10;
        int n10 = var7_10 & 1;
        int n11 = 0;
        if (n10 != 0) {
            boolean bl2 = false;
        } else {
            boolean bl3 = bl;
        }
        int n12 = var7_10 & 2;
        String string5 = "";
        Object object = n12 != 0 ? string5 : var2_6;
        int n13 = var7_10 & 4;
        if (n13 == 0) {
            string5 = string4;
        }
        int n14 = var7_10 & 8;
        if (n14 == 0) {
            void var4_8;
            n11 = var4_8;
        }
        int n15 = var7_10 & 0x10;
        if (n15 != 0) {
            l9 = 0L;
        }
        string4 = object;
        this((boolean)var9_15, (String)object, string5, n11, l9);
    }

    public static /* synthetic */ UGCPager copy$default(UGCPager uGCPager, boolean bl, String object, String string2, int n8, long l8, int n9, Object object2) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            bl = uGCPager.hasMore;
        }
        if ((n10 = n9 & 2) != 0) {
            object = uGCPager.nextPage;
        }
        object2 = object;
        int n11 = n9 & 4;
        if (n11 != 0) {
            string2 = uGCPager.page;
        }
        String string3 = string2;
        n11 = n9 & 8;
        if (n11 != 0) {
            n8 = uGCPager.perPage;
        }
        int n12 = n8;
        n11 = n9 & 0x10;
        if (n11 != 0) {
            l8 = uGCPager.totalCount;
        }
        object = uGCPager;
        return uGCPager.copy(bl, (String)object2, string3, n12, l8);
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

    public final long component5() {
        return this.totalCount;
    }

    public final UGCPager copy(boolean bl, String string2, String string3, int n8, long l8) {
        Intrinsics.h(string2, "nextPage");
        Intrinsics.h(string3, "page");
        UGCPager uGCPager = new UGCPager(bl, string2, string3, n8, l8);
        return uGCPager;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof UGCPager;
        if (n8 == 0) {
            return false;
        }
        object = (UGCPager)object;
        n8 = this.hasMore;
        int n9 = ((UGCPager)object).hasMore;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.nextPage;
        String string3 = ((UGCPager)object).nextPage;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.page;
        string3 = ((UGCPager)object).page;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.perPage;
        n9 = ((UGCPager)object).perPage;
        if (n8 != n9) {
            return false;
        }
        long l8 = this.totalCount;
        long l9 = ((UGCPager)object).totalCount;
        long l10 = l8 - l9;
        long l11 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (l11 != false) {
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

    public final long getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        int n8 = e.a(this.hasMore) * 31;
        int n9 = this.nextPage.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.page.hashCode();
        n8 = (n8 + n9) * 31;
        n9 = this.perPage;
        n8 = (n8 + n9) * 31;
        n9 = s.a(this.totalCount);
        return n8 + n9;
    }

    public String toString() {
        boolean bl = this.hasMore;
        String string2 = this.nextPage;
        String string3 = this.page;
        int n8 = this.perPage;
        long l8 = this.totalCount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCPager(hasMore=");
        stringBuilder.append(bl);
        stringBuilder.append(", nextPage=");
        stringBuilder.append(string2);
        stringBuilder.append(", page=");
        stringBuilder.append(string3);
        stringBuilder.append(", perPage=");
        stringBuilder.append(n8);
        stringBuilder.append(", totalCount=");
        stringBuilder.append(l8);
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
        long l8 = this.totalCount;
        parcel.writeLong(l8);
    }
}

