/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.CategoryType;
import com.transsion.home.bean.RankAllData$a;
import com.transsion.moviedetailapi.bean.Pager;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RankAllData
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private List categoryList;
    private String currentCategoryType;
    private String ops;
    private Pager pager;
    private List subjects;
    private String title;

    static {
        RankAllData$a rankAllData$a = new RankAllData$a();
        CREATOR = rankAllData$a;
        $stable = 8;
    }

    public RankAllData() {
        this(null, null, null, null, null, null, 63, null);
    }

    public RankAllData(List list2, String string2, List list3, Pager pager, String string3, String string4) {
        this.categoryList = list2;
        this.currentCategoryType = string2;
        this.subjects = list3;
        this.pager = pager;
        this.title = string3;
        this.ops = string4;
    }

    public /* synthetic */ RankAllData(List object, String object2, List object3, Pager object4, String object5, String string2, int n8, DefaultConstructorMarker object6) {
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
        this((List)object6, (String)object7, (List)object8, (Pager)object9, (String)object10, string3);
    }

    public static /* synthetic */ RankAllData copy$default(RankAllData rankAllData, List list2, String object, List list3, Pager object2, String object3, String object4, int n8, Object object5) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            list2 = rankAllData.categoryList;
        }
        if ((n9 = n8 & 2) != 0) {
            object = rankAllData.currentCategoryType;
        }
        object5 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            list3 = rankAllData.subjects;
        }
        List list4 = list3;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = rankAllData.pager;
        }
        Pager pager = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object3 = rankAllData.title;
        }
        String string2 = object3;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            object4 = rankAllData.ops;
        }
        String string3 = object4;
        object = rankAllData;
        list3 = list2;
        object2 = object5;
        object3 = list4;
        object4 = pager;
        object5 = string3;
        return rankAllData.copy(list2, (String)object2, list4, pager, string2, string3);
    }

    public final List component1() {
        return this.categoryList;
    }

    public final String component2() {
        return this.currentCategoryType;
    }

    public final List component3() {
        return this.subjects;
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

    public final RankAllData copy(List list2, String string2, List list3, Pager pager, String string3, String string4) {
        RankAllData rankAllData = new RankAllData(list2, string2, list3, pager, string3, string4);
        return rankAllData;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof RankAllData;
        if (!bl2) {
            return false;
        }
        object = (RankAllData)object;
        Object object2 = this.categoryList;
        Object object3 = ((RankAllData)object).categoryList;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.currentCategoryType;
        object3 = ((RankAllData)object).currentCategoryType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subjects;
        object3 = ((RankAllData)object).subjects;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.pager;
        object3 = ((RankAllData)object).pager;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object3 = ((RankAllData)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ops;
        object = ((RankAllData)object).ops;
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

    public final String getOps() {
        return this.ops;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public final List getSubjects() {
        return this.subjects;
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
        Object object = this.currentCategoryType;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.subjects;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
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

    public final void setOps(String string2) {
        this.ops = string2;
    }

    public final void setPager(Pager pager) {
        this.pager = pager;
    }

    public final void setSubjects(List list2) {
        this.subjects = list2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        List list2 = this.categoryList;
        String string2 = this.currentCategoryType;
        List list3 = this.subjects;
        Pager pager = this.pager;
        String string3 = this.title;
        String string4 = this.ops;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RankAllData(categoryList=");
        stringBuilder.append(list2);
        stringBuilder.append(", currentCategoryType=");
        stringBuilder.append(string2);
        stringBuilder.append(", subjects=");
        stringBuilder.append(list3);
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
        Object object = this.categoryList;
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = object.size();
            parcel.writeInt(n10);
            object = object.iterator();
            while ((n10 = (int)(object.hasNext() ? 1 : 0)) != 0) {
                CategoryType categoryType = (CategoryType)object.next();
                categoryType.writeToParcel(parcel, n8);
            }
        }
        Object object2 = this.currentCategoryType;
        parcel.writeString((String)object2);
        object2 = this.subjects;
        if (object2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n11 = object2.size();
            parcel.writeInt(n11);
            object2 = object2.iterator();
            while ((n11 = (int)(object2.hasNext() ? 1 : 0)) != 0) {
                object = (Serializable)object2.next();
                parcel.writeSerializable((Serializable)object);
            }
        }
        object2 = this.pager;
        parcel.writeSerializable((Serializable)object2);
        object2 = this.title;
        parcel.writeString((String)object2);
        object2 = this.ops;
        parcel.writeString((String)object2);
    }
}

