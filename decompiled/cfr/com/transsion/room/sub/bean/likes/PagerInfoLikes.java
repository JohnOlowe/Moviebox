/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.likes;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.room.sub.bean.likes.PagerInfoLikes$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class PagerInfoLikes
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private boolean hasMore;
    private String nextPage;
    private String page;
    private int perPage;
    private int totalCount;

    static {
        PagerInfoLikes$a pagerInfoLikes$a = new PagerInfoLikes$a();
        CREATOR = pagerInfoLikes$a;
    }

    public PagerInfoLikes() {
        this(false, null, null, 0, 0, 31, null);
    }

    public PagerInfoLikes(boolean bl, String string2, String string3, int n8, int n9) {
        this.hasMore = bl;
        this.nextPage = string2;
        this.page = string3;
        this.perPage = n8;
        this.totalCount = n9;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ PagerInfoLikes(boolean bl, String string2, String string3, int n8, int n9, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        int n11;
        void var4_8;
        String string4;
        void var2_6;
        int n12;
        int n13 = n12 & 1;
        n13 = n13 != 0 ? 0 : (int)(bl ? 1 : 0);
        int n14 = n12 & 2;
        String string5 = null;
        Object object = n14 != 0 ? null : var2_6;
        int n15 = n12 & 4;
        if (n15 == 0) {
            string5 = string4;
        }
        int n16 = n12 & 8;
        int n17 = n16 != 0 ? 0 : var4_8;
        int n18 = n12 & 0x10;
        n12 = n18 != 0 ? 0 : n11;
        string4 = object;
        n11 = n17;
        this(n13 != 0, (String)object, string5, n17, n12);
    }

    public static /* synthetic */ PagerInfoLikes copy$default(PagerInfoLikes pagerInfoLikes, boolean bl, String object, String string2, int n8, int n9, int n10, Object object2) {
        int n11 = n10 & 1;
        if (n11 != 0) {
            bl = pagerInfoLikes.hasMore;
        }
        if ((n11 = n10 & 2) != 0) {
            object = pagerInfoLikes.nextPage;
        }
        object2 = object;
        int n12 = n10 & 4;
        if (n12 != 0) {
            string2 = pagerInfoLikes.page;
        }
        String string3 = string2;
        n12 = n10 & 8;
        if (n12 != 0) {
            n8 = pagerInfoLikes.perPage;
        }
        int n13 = n8;
        n12 = n10 & 0x10;
        if (n12 != 0) {
            n9 = pagerInfoLikes.totalCount;
        }
        object = pagerInfoLikes;
        n10 = n13;
        n11 = n9;
        return pagerInfoLikes.copy(bl, (String)object2, string3, n13, n9);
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

    public final PagerInfoLikes copy(boolean bl, String string2, String string3, int n8, int n9) {
        PagerInfoLikes pagerInfoLikes = new PagerInfoLikes(bl, string2, string3, n8, n9);
        return pagerInfoLikes;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof PagerInfoLikes;
        if (n8 == 0) {
            return false;
        }
        object = (PagerInfoLikes)object;
        n8 = this.hasMore;
        int n9 = ((PagerInfoLikes)object).hasMore;
        if (n8 != n9) {
            return false;
        }
        String string2 = this.nextPage;
        String string3 = ((PagerInfoLikes)object).nextPage;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        string2 = this.page;
        string3 = ((PagerInfoLikes)object).page;
        n8 = Intrinsics.c(string2, string3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.perPage;
        n9 = ((PagerInfoLikes)object).perPage;
        if (n8 != n9) {
            return false;
        }
        n8 = this.totalCount;
        int n10 = ((PagerInfoLikes)object).totalCount;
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

    public final void setHasMore(boolean bl) {
        this.hasMore = bl;
    }

    public final void setNextPage(String string2) {
        this.nextPage = string2;
    }

    public final void setPage(String string2) {
        this.page = string2;
    }

    public final void setPerPage(int n8) {
        this.perPage = n8;
    }

    public final void setTotalCount(int n8) {
        this.totalCount = n8;
    }

    public String toString() {
        boolean bl = this.hasMore;
        String string2 = this.nextPage;
        String string3 = this.page;
        int n8 = this.perPage;
        int n9 = this.totalCount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("PagerInfoLikes(hasMore=");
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

