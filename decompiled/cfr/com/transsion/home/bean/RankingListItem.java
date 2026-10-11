/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.RankingListItem$a;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RankingListItem
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private String categoryId;
    private List contentList;
    private List subjects;
    private String title;

    static {
        RankingListItem$a rankingListItem$a = new RankingListItem$a();
        CREATOR = rankingListItem$a;
        $stable = 8;
    }

    public RankingListItem() {
        this(null, null, null, null, 15, null);
    }

    public RankingListItem(String string2, List list2, List list3, String string3) {
        this.title = string2;
        this.subjects = list2;
        this.contentList = list3;
        this.categoryId = string3;
    }

    public /* synthetic */ RankingListItem(String string2, List list2, List list3, String string3, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            list2 = null;
        }
        if ((n9 = n8 & 4) != 0) {
            list3 = null;
        }
        if ((n8 &= 8) != 0) {
            string3 = null;
        }
        this(string2, list2, list3, string3);
    }

    public static /* synthetic */ RankingListItem copy$default(RankingListItem rankingListItem, String string2, List list2, List list3, String string3, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = rankingListItem.title;
        }
        if ((n9 = n8 & 2) != 0) {
            list2 = rankingListItem.subjects;
        }
        if ((n9 = n8 & 4) != 0) {
            list3 = rankingListItem.contentList;
        }
        if ((n8 &= 8) != 0) {
            string3 = rankingListItem.categoryId;
        }
        return rankingListItem.copy(string2, list2, list3, string3);
    }

    public final String component1() {
        return this.title;
    }

    public final List component2() {
        return this.subjects;
    }

    public final List component3() {
        return this.contentList;
    }

    public final String component4() {
        return this.categoryId;
    }

    public final RankingListItem copy(String string2, List list2, List list3, String string3) {
        RankingListItem rankingListItem = new RankingListItem(string2, list2, list3, string3);
        return rankingListItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof RankingListItem;
        if (!bl2) {
            return false;
        }
        object = (RankingListItem)object;
        Object object2 = this.title;
        Object object3 = ((RankingListItem)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subjects;
        object3 = ((RankingListItem)object).subjects;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.contentList;
        object3 = ((RankingListItem)object).contentList;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.categoryId;
        object = ((RankingListItem)object).categoryId;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final List getContentList() {
        return this.contentList;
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
        String string2 = this.title;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.subjects;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.contentList;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.categoryId;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setCategoryId(String string2) {
        this.categoryId = string2;
    }

    public final void setContentList(List list2) {
        this.contentList = list2;
    }

    public final void setSubjects(List list2) {
        this.subjects = list2;
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public String toString() {
        String string2 = this.title;
        List list2 = this.subjects;
        List list3 = this.contentList;
        String string3 = this.categoryId;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("RankingListItem(title=");
        stringBuilder.append(string2);
        stringBuilder.append(", subjects=");
        stringBuilder.append(list2);
        stringBuilder.append(", contentList=");
        stringBuilder.append(list3);
        stringBuilder.append(", categoryId=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.title;
        parcel.writeString((String)((Object)iterator));
        iterator = this.subjects;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = iterator.size();
            parcel.writeInt(n10);
            iterator = iterator.iterator();
            while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                Serializable serializable = (Serializable)iterator.next();
                parcel.writeSerializable(serializable);
            }
        }
        iterator = this.contentList;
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
        String string2 = this.categoryId;
        parcel.writeString(string2);
    }
}

