package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\b\u0018\u0000 62\u00020\u0001:\u00017BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\n¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\n¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0018\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b\u001c\u0010\u0015JR\u0010\u001d\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\b\b\u0002\u0010\u000b\u001a\u00020\nHÆ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010\u0017J\u0010\u0010 \u001a\u00020\nHÖ\u0001¢\u0006\u0004\b \u0010\u0015J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010&\u001a\u0004\b'\u0010\u0017\"\u0004\b(\u0010)R\"\u0010\u0004\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010&\u001a\u0004\b*\u0010\u0017\"\u0004\b+\u0010)R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010,\u001a\u0004\b-\u0010\u001a\"\u0004\b.\u0010/R*\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u0010,\u001a\u0004\b0\u0010\u001a\"\u0004\b1\u0010/R\"\u0010\u000b\u001a\u00020\n8\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u000b\u00102\u001a\u0004\b3\u0010\u0015\"\u0004\b4\u00105¨\u00068"}, d2 = {"Lcom/transsion/search/bean/HotRankItem;", "Landroid/os/Parcelable;", "", "category", "name", "", "Lcom/transsion/search/bean/HotSubject;", "items", "Lcom/transsion/search/bean/GroupInfo;", "groups", "", "index", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;I)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "()Ljava/util/List;", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;I)Lcom/transsion/search/bean/HotRankItem;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getCategory", "setCategory", "(Ljava/lang/String;)V", "getName", "setName", "Ljava/util/List;", "getItems", "setItems", "(Ljava/util/List;)V", "getGroups", "setGroups", "I", "getIndex", "setIndex", "(I)V", "Companion", "a", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class HotRankItem implements Parcelable {
    public static final String CATE_GROUP = "Group";
    public static final String CATE_MOVIE = "Movie";
    public static final String CATE_MUSIC = "Music";
    public static final String CATE_TV = "TV";
    public static final Parcelable.Creator<HotRankItem> CREATOR = new b();
    public static final a Companion = new a((DefaultConstructorMarker) null);
    private String category;
    private List<GroupInfo> groups;
    private int index;
    private List<HotSubject> items;
    private String name;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements Parcelable.Creator {
        /* renamed from: a */
        public final HotRankItem createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            ArrayList arrayList2 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList.add(HotSubject.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() != 0) {
                int readInt2 = parcel.readInt();
                arrayList2 = new ArrayList(readInt2);
                for (int i12 = 0; i12 != readInt2; i12++) {
                    arrayList2.add(GroupInfo.CREATOR.createFromParcel(parcel));
                }
            }
            return new HotRankItem(readString, readString2, arrayList, arrayList2, parcel.readInt());
        }

        /* renamed from: b */
        public final HotRankItem[] newArray(int i11) {
            return new HotRankItem[i11];
        }
    }

    public HotRankItem(String str, String str2, List<HotSubject> list, List<GroupInfo> list2, int i11) {
        Intrinsics.h(str, "category");
        Intrinsics.h(str2, "name");
        this.category = str;
        this.name = str2;
        this.items = list;
        this.groups = list2;
        this.index = i11;
    }

    public static /* synthetic */ HotRankItem copy$default(HotRankItem hotRankItem, String str, String str2, List<HotSubject> list, List<GroupInfo> list2, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = hotRankItem.category;
        }
        if ((i12 & 2) != 0) {
            str2 = hotRankItem.name;
        }
        String str3 = str2;
        if ((i12 & 4) != 0) {
            list = hotRankItem.items;
        }
        List<HotSubject> list3 = list;
        if ((i12 & 8) != 0) {
            list2 = hotRankItem.groups;
        }
        List<GroupInfo> list4 = list2;
        if ((i12 & 16) != 0) {
            i11 = hotRankItem.index;
        }
        return hotRankItem.copy(str, str3, list3, list4, i11);
    }

    public final String component1() {
        return this.category;
    }

    public final String component2() {
        return this.name;
    }

    public final List<HotSubject> component3() {
        return this.items;
    }

    public final List<GroupInfo> component4() {
        return this.groups;
    }

    public final int component5() {
        return this.index;
    }

    public final HotRankItem copy(String str, String str2, List<HotSubject> list, List<GroupInfo> list2, int i11) {
        Intrinsics.h(str, "category");
        Intrinsics.h(str2, "name");
        return new HotRankItem(str, str2, list, list2, i11);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HotRankItem)) {
            return false;
        }
        HotRankItem hotRankItem = (HotRankItem) obj;
        if (Intrinsics.c(this.category, hotRankItem.category) && Intrinsics.c(this.name, hotRankItem.name) && Intrinsics.c(this.items, hotRankItem.items) && Intrinsics.c(this.groups, hotRankItem.groups) && this.index == hotRankItem.index) {
            return true;
        }
        return false;
    }

    public final String getCategory() {
        return this.category;
    }

    public final List<GroupInfo> getGroups() {
        return this.groups;
    }

    public final int getIndex() {
        return this.index;
    }

    public final List<HotSubject> getItems() {
        return this.items;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int i11;
        int hashCode = ((this.category.hashCode() * 31) + this.name.hashCode()) * 31;
        List<HotSubject> list = this.items;
        int i12 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i13 = (hashCode + i11) * 31;
        List<GroupInfo> list2 = this.groups;
        if (list2 != null) {
            i12 = list2.hashCode();
        }
        return ((i13 + i12) * 31) + this.index;
    }

    public final void setCategory(String str) {
        Intrinsics.h(str, "<set-?>");
        this.category = str;
    }

    public final void setGroups(List<GroupInfo> list) {
        this.groups = list;
    }

    public final void setIndex(int i11) {
        this.index = i11;
    }

    public final void setItems(List<HotSubject> list) {
        this.items = list;
    }

    public final void setName(String str) {
        Intrinsics.h(str, "<set-?>");
        this.name = str;
    }

    public String toString() {
        String str = this.category;
        String str2 = this.name;
        List<HotSubject> list = this.items;
        List<GroupInfo> list2 = this.groups;
        int i11 = this.index;
        return "HotRankItem(category=" + str + ", name=" + str2 + ", items=" + list + ", groups=" + list2 + ", index=" + i11 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.category);
        parcel.writeString(this.name);
        List<HotSubject> list = this.items;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (HotSubject writeToParcel : list) {
                writeToParcel.writeToParcel(parcel, i11);
            }
        }
        List<GroupInfo> list2 = this.groups;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            for (GroupInfo writeToParcel2 : list2) {
                writeToParcel2.writeToParcel(parcel, i11);
            }
        }
        parcel.writeInt(this.index);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ HotRankItem(String str, String str2, List list, List list2, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, list, list2, (i12 & 16) != 0 ? 0 : i11);
    }
}
