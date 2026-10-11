/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.CategoryType;
import com.transsion.home.bean.UGCRankAllData$a;
import com.transsion.moviedetailapi.bean.Pager;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCRankAllData
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private List categoryList;
    private String currentCategoryType;
    private List items;
    private String ops;
    private Pager pager;
    private String title;

    static {
        UGCRankAllData$a uGCRankAllData$a = new UGCRankAllData$a();
        CREATOR = uGCRankAllData$a;
        $stable = 8;
    }

    public UGCRankAllData() {
        this(null, null, null, null, null, null, 63, null);
    }

    public UGCRankAllData(List list2, List list3, String string2, Pager pager, String string3, String string4) {
        this.categoryList = list2;
        this.items = list3;
        this.currentCategoryType = string2;
        this.pager = pager;
        this.title = string3;
        this.ops = string4;
    }

    public /* synthetic */ UGCRankAllData(List object, List object2, String object3, Pager object4, String object5, String string2, int n8, DefaultConstructorMarker object6) {
        String string3;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object6 = null;
        } else {
            object6 = object;
        }
        int n10 = n8 & 2;
        Object object7 = n10 != 0 ? null : object2;
        n10 = n8 & 4;
        Object object8 = n10 != 0 ? null : object3;
        n10 = n8 & 8;
        Object object9 = n10 != 0 ? null : object4;
        n10 = n8 & 0x10;
        Object object10 = n10 != 0 ? null : object5;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            n8 = 0;
            string3 = null;
        } else {
            string3 = string2;
        }
        object = this;
        object2 = object6;
        object3 = object7;
        object4 = object8;
        object5 = object9;
        string2 = object10;
        this((List)object6, (List)object7, (String)object8, (Pager)object9, (String)object10, string3);
    }

    public static /* synthetic */ UGCRankAllData copy$default(UGCRankAllData uGCRankAllData, List list2, List object, String object2, Pager object3, String string2, String object4, int n8, Object object5) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = uGCRankAllData.categoryList;
        }
        if ((n9 = n8 & 2) != 0) {
            object = uGCRankAllData.items;
        }
        object5 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object2 = uGCRankAllData.currentCategoryType;
        }
        String string3 = object2;
        n10 = n8 & 8;
        if (n10 != 0) {
            object3 = uGCRankAllData.pager;
        }
        Pager pager = object3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string2 = uGCRankAllData.title;
        }
        String string4 = string2;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            object4 = uGCRankAllData.ops;
        }
        String string5 = object4;
        object = uGCRankAllData;
        object2 = list2;
        object3 = object5;
        string2 = string3;
        object4 = pager;
        object5 = string5;
        return uGCRankAllData.copy(list2, (List)object3, string3, pager, string4, string5);
    }

    public final List component1() {
        return this.categoryList;
    }

    public final List component2() {
        return this.items;
    }

    public final String component3() {
        return this.currentCategoryType;
    }

    public final Pager component4() {
        return this.pager;
    }

    public final String component5() {
        return this.title;
    }

    public final String component6() {
        return this.ops;
    }

    public final UGCRankAllData copy(List list2, List list3, String string2, Pager pager, String string3, String string4) {
        UGCRankAllData uGCRankAllData = new UGCRankAllData(list2, list3, string2, pager, string3, string4);
        return uGCRankAllData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCRankAllData;
        if (!bl2) {
            return false;
        }
        object = (UGCRankAllData)object;
        Object object2 = this.categoryList;
        Object object3 = ((UGCRankAllData)object).categoryList;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.items;
        object3 = ((UGCRankAllData)object).items;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.currentCategoryType;
        object3 = ((UGCRankAllData)object).currentCategoryType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.pager;
        object3 = ((UGCRankAllData)object).pager;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((UGCRankAllData)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object = ((UGCRankAllData)object).ops;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final List getCategoryList() {
        return this.categoryList;
    }

    public final String getCurrentCategoryType() {
        return this.currentCategoryType;
    }

    public final List getItems() {
        return this.items;
    }

    public final String getOps() {
        return this.ops;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9;
        List list2 = this.categoryList;
        int n10 = 0;
        if (list2 == null) {
            n9 = 0;
            list2 = null;
        } else {
            n9 = ((Object)list2).hashCode();
        }
        n9 *= 31;
        Object object = this.items;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.currentCategoryType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.pager;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((Pager)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.title;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.ops;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setCategoryList(List list2) {
        this.categoryList = list2;
    }

    public final void setCurrentCategoryType(String string2) {
        this.currentCategoryType = string2;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setPager(Pager pager) {
        this.pager = pager;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        List list2 = this.categoryList;
        List list3 = this.items;
        String string2 = this.currentCategoryType;
        Pager pager = this.pager;
        String string3 = this.title;
        String string4 = this.ops;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCRankAllData(categoryList=");
        stringBuilder.append(list2);
        stringBuilder.append(", items=");
        stringBuilder.append(list3);
        stringBuilder.append(", currentCategoryType=");
        stringBuilder.append(string2);
        stringBuilder.append(", pager=");
        stringBuilder.append(pager);
        stringBuilder.append(", title=");
        stringBuilder.append(string3);
        stringBuilder.append(", ops=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.categoryList;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = iterator.size();
            parcel.writeInt(n10);
            iterator = iterator.iterator();
            while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                CategoryType categoryType = (CategoryType)iterator.next();
                categoryType.writeToParcel(parcel, n8);
            }
        }
        iterator = this.items;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                Parcelable parcelable = (Parcelable)iterator.next();
                parcel.writeParcelable(parcelable, n8);
            }
        }
        Object object = this.currentCategoryType;
        parcel.writeString((String)object);
        object = this.pager;
        parcel.writeSerializable((Serializable)object);
        object = this.title;
        parcel.writeString((String)object);
        object = this.ops;
        parcel.writeString((String)object);
    }
}

