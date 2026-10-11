/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search.bean.GroupInfo;
import com.transsion.search.bean.HotRankItem$a;
import com.transsion.search.bean.HotRankItem$b;
import com.transsion.search.bean.HotSubject;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class HotRankItem
implements Parcelable {
    public static final String CATE_GROUP = "Group";
    public static final String CATE_MOVIE = "Movie";
    public static final String CATE_MUSIC = "Music";
    public static final String CATE_TV = "TV";
    public static final Parcelable.Creator CREATOR;
    public static final HotRankItem$a Companion;
    private String category;
    private List groups;
    private int index;
    private List items;
    private String name;

    static {
        Object object = new HotRankItem$a(null);
        Companion = object;
        CREATOR = object = new HotRankItem$b();
    }

    public HotRankItem(String string2, String string3, List list2, List list3, int n8) {
        Intrinsics.h(string2, "category");
        Intrinsics.h(string3, "name");
        this.category = string2;
        this.name = string3;
        this.items = list2;
        this.groups = list3;
        this.index = n8;
    }

    public /* synthetic */ HotRankItem(String string2, String string3, List list2, List list3, int n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n9 &= 0x10) != 0) {
            n8 = 0;
        }
        this(string2, string3, list2, list3, n8);
    }

    public static /* synthetic */ HotRankItem copy$default(HotRankItem hotRankItem, String string2, String object, List object2, List object3, int n8, int n9, Object object4) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = hotRankItem.category;
        }
        if ((n10 = n9 & 2) != 0) {
            object = hotRankItem.name;
        }
        object4 = object;
        int n11 = n9 & 4;
        if (n11 != 0) {
            object2 = hotRankItem.items;
        }
        List list2 = object2;
        n11 = n9 & 8;
        if (n11 != 0) {
            object3 = hotRankItem.groups;
        }
        List list3 = object3;
        n11 = n9 & 0x10;
        if (n11 != 0) {
            n8 = hotRankItem.index;
        }
        object = hotRankItem;
        object2 = string2;
        object3 = object4;
        n10 = n8;
        return hotRankItem.copy(string2, (String)object4, list2, list3, n8);
    }

    public final String component1() {
        return this.category;
    }

    public final String component2() {
        return this.name;
    }

    public final List component3() {
        return this.items;
    }

    public final List component4() {
        return this.groups;
    }

    public final int component5() {
        return this.index;
    }

    public final HotRankItem copy(String string2, String string3, List list2, List list3, int n8) {
        Intrinsics.h(string2, "category");
        Intrinsics.h(string3, "name");
        HotRankItem hotRankItem = new HotRankItem(string2, string3, list2, list3, n8);
        return hotRankItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof HotRankItem;
        if (n8 == 0) {
            return false;
        }
        object = (HotRankItem)object;
        Object object2 = this.category;
        Object object3 = ((HotRankItem)object).category;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.name;
        object3 = ((HotRankItem)object).name;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.items;
        object3 = ((HotRankItem)object).items;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        object2 = this.groups;
        object3 = ((HotRankItem)object).groups;
        n8 = Intrinsics.c(object2, object3);
        if (n8 == 0) {
            return false;
        }
        n8 = this.index;
        int n9 = ((HotRankItem)object).index;
        if (n8 != n9) {
            return false;
        }
        return bl;
    }

    public final String getCategory() {
        return this.category;
    }

    public final List getGroups() {
        return this.groups;
    }

    public final int getIndex() {
        return this.index;
    }

    public final List getItems() {
        return this.items;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        String string2 = this.category;
        int n8 = string2.hashCode() * 31;
        int n9 = this.name.hashCode();
        n8 = (n8 + n9) * 31;
        List list2 = this.items;
        int n10 = 0;
        if (list2 == null) {
            n9 = 0;
            list2 = null;
        } else {
            n9 = ((Object)list2).hashCode();
        }
        n8 = (n8 + n9) * 31;
        list2 = this.groups;
        if (list2 != null) {
            n10 = ((Object)list2).hashCode();
        }
        n8 = (n8 + n10) * 31;
        n9 = this.index;
        return n8 + n9;
    }

    public final void setCategory(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.category = string2;
    }

    public final void setGroups(List list2) {
        this.groups = list2;
    }

    public final void setIndex(int n8) {
        this.index = n8;
    }

    public final void setItems(List list2) {
        this.items = list2;
    }

    public final void setName(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.name = string2;
    }

    public String toString() {
        String string2 = this.category;
        String string3 = this.name;
        List list2 = this.items;
        List list3 = this.groups;
        int n8 = this.index;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HotRankItem(category=");
        stringBuilder.append(string2);
        stringBuilder.append(", name=");
        stringBuilder.append(string3);
        stringBuilder.append(", items=");
        stringBuilder.append(list2);
        stringBuilder.append(", groups=");
        stringBuilder.append(list3);
        stringBuilder.append(", index=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.category;
        parcel.writeString((String)((Object)iterator));
        iterator = this.name;
        parcel.writeString((String)((Object)iterator));
        iterator = this.items;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = iterator.size();
            parcel.writeInt(n10);
            iterator = iterator.iterator();
            while ((n10 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                HotSubject hotSubject = (HotSubject)iterator.next();
                hotSubject.writeToParcel(parcel, n8);
            }
        }
        iterator = this.groups;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                GroupInfo groupInfo = (GroupInfo)iterator.next();
                groupInfo.writeToParcel(parcel, n8);
            }
        }
        n8 = this.index;
        parcel.writeInt(n8);
    }
}

