/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean.ugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.ugc.UGCFilterGrade;
import com.transsion.home.bean.ugc.UGCFilterItem;
import com.transsion.home.bean.ugc.UGCFilterResponse$a;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCFilterResponse
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private List grades;
    private List items;

    static {
        UGCFilterResponse$a uGCFilterResponse$a = new UGCFilterResponse$a();
        CREATOR = uGCFilterResponse$a;
        $stable = 8;
    }

    public UGCFilterResponse() {
        this(null, null, 3, null);
    }

    public UGCFilterResponse(List list2, List list3) {
        this.items = list2;
        this.grades = list3;
    }

    public /* synthetic */ UGCFilterResponse(List list2, List list3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = null;
        }
        if ((n8 &= 2) != 0) {
            list3 = null;
        }
        this(list2, list3);
    }

    public static /* synthetic */ UGCFilterResponse copy$default(UGCFilterResponse uGCFilterResponse, List list2, List list3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = uGCFilterResponse.items;
        }
        if ((n8 &= 2) != 0) {
            list3 = uGCFilterResponse.grades;
        }
        return uGCFilterResponse.copy(list2, list3);
    }

    public final List component1() {
        return this.items;
    }

    public final List component2() {
        return this.grades;
    }

    public final UGCFilterResponse copy(List list2, List list3) {
        UGCFilterResponse uGCFilterResponse = new UGCFilterResponse(list2, list3);
        return uGCFilterResponse;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCFilterResponse;
        if (!bl2) {
            return false;
        }
        object = (UGCFilterResponse)object;
        List list2 = this.items;
        List list3 = ((UGCFilterResponse)object).items;
        bl2 = Intrinsics.c(list2, list3);
        if (!bl2) {
            return false;
        }
        list2 = this.grades;
        object = ((UGCFilterResponse)object).grades;
        boolean bl3 = Intrinsics.c(list2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getGrades() {
        return this.grades;
    }

    public final List getItems() {
        return this.items;
    }

    public int hashCode() {
        int n8;
        List list2 = this.items;
        int n9 = 0;
        if (list2 == null) {
            n8 = 0;
            list2 = null;
        } else {
            n8 = ((Object)list2).hashCode();
        }
        n8 *= 31;
        List list3 = this.grades;
        if (list3 != null) {
            n9 = ((Object)list3).hashCode();
        }
        return n8 + n9;
    }

    public final void setGrades(List list2) {
        this.grades = list2;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public String toString() {
        List list2 = this.items;
        List list3 = this.grades;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCFilterResponse(items=");
        stringBuilder.append(list2);
        stringBuilder.append(", grades=");
        stringBuilder.append(list3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.items;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = iterator.size();
            parcel.writeInt(n10);
            iterator = iterator.iterator();
            while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                UGCFilterItem uGCFilterItem = (UGCFilterItem)iterator.next();
                uGCFilterItem.writeToParcel(parcel, n8);
            }
        }
        iterator = this.grades;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                UGCFilterGrade uGCFilterGrade = (UGCFilterGrade)iterator.next();
                uGCFilterGrade.writeToParcel(parcel, n8);
            }
        }
    }
}

