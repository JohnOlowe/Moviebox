/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.tv.bean.Pager$a;
import kotlin.jvm.internal.Intrinsics;

public final class Pager
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private Boolean hasMore;
    private String nextPage;
    private String page;
    private Integer perPage;
    private Integer totalCount;

    static {
        Pager$a pager$a = new Pager$a();
        CREATOR = pager$a;
        $stable = 8;
    }

    public Pager(Boolean bl, String string2, String string3, Integer n8, Integer n9) {
        this.hasMore = bl;
        this.nextPage = string2;
        this.page = string3;
        this.perPage = n8;
        this.totalCount = n9;
    }

    public static /* synthetic */ Pager copy$default(Pager pager, Boolean bl, String object, String object2, Integer object3, Integer object4, int n8, Object object5) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = pager.hasMore;
        }
        if ((n9 = n8 & 2) != 0) {
            object = pager.nextPage;
        }
        object5 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object2 = pager.page;
        }
        String string2 = object2;
        n10 = n8 & 8;
        if (n10 != 0) {
            object3 = pager.perPage;
        }
        Integer n11 = object3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object4 = pager.totalCount;
        }
        Integer n12 = object4;
        object = pager;
        object2 = bl;
        object3 = object5;
        object4 = string2;
        object5 = n12;
        return pager.copy(bl, (String)object3, string2, n11, n12);
    }

    public final Boolean component1() {
        return this.hasMore;
    }

    public final String component2() {
        return this.nextPage;
    }

    public final String component3() {
        return this.page;
    }

    public final Integer component4() {
        return this.perPage;
    }

    public final Integer component5() {
        return this.totalCount;
    }

    public final Pager copy(Boolean bl, String string2, String string3, Integer n8, Integer n9) {
        Pager pager = new Pager(bl, string2, string3, n8, n9);
        return pager;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof Pager;
        if (!bl2) {
            return false;
        }
        object = (Pager)object;
        Object object2 = this.hasMore;
        Object object3 = ((Pager)object).hasMore;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.nextPage;
        object3 = ((Pager)object).nextPage;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.page;
        object3 = ((Pager)object).page;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.perPage;
        object3 = ((Pager)object).perPage;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.totalCount;
        object = ((Pager)object).totalCount;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final String getNextPage() {
        return this.nextPage;
    }

    public final String getPage() {
        return this.page;
    }

    public final Integer getPerPage() {
        return this.perPage;
    }

    public final Integer getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        int n8;
        int n9;
        Boolean bl = this.hasMore;
        int n10 = 0;
        if (bl == null) {
            n9 = 0;
            bl = null;
        } else {
            n9 = ((Object)bl).hashCode();
        }
        n9 *= 31;
        Object object = this.nextPage;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.page;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.perPage;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.totalCount;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final void setHasMore(Boolean bl) {
        this.hasMore = bl;
    }

    public final void setNextPage(String string2) {
        this.nextPage = string2;
    }

    public final void setPage(String string2) {
        this.page = string2;
    }

    public final void setPerPage(Integer n8) {
        this.perPage = n8;
    }

    public final void setTotalCount(Integer n8) {
        this.totalCount = n8;
    }

    public String toString() {
        Boolean bl = this.hasMore;
        String string2 = this.nextPage;
        String string3 = this.page;
        Integer n8 = this.perPage;
        Integer n9 = this.totalCount;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Pager(hasMore=");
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
        Object object = this.hasMore;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = ((Boolean)object).booleanValue() ? 1 : 0;
            parcel.writeInt(n8);
        }
        object = this.nextPage;
        parcel.writeString((String)object);
        object = this.page;
        parcel.writeString((String)object);
        object = this.perPage;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
        object = this.totalCount;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n8 = (Integer)object;
            parcel.writeInt(n8);
        }
    }
}

