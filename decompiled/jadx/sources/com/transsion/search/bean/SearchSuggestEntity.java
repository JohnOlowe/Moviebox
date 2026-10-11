package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B+\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003J3\u0010\u0017\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0006\u0010\u0018\u001a\u00020\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u0019HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0006HÖ\u0001J\u0016\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0019R\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000f\"\u0004\b\u0013\u0010\u0011¨\u0006%"}, d2 = {"Lcom/transsion/search/bean/SearchSuggestEntity;", "Landroid/os/Parcelable;", "items", "", "Lcom/transsion/search/bean/SuggestEntity;", "keyword", "", "ops", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getKeyword", "()Ljava/lang/String;", "setKeyword", "(Ljava/lang/String;)V", "getOps", "setOps", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SearchSuggestEntity implements Parcelable {
    public static final Parcelable.Creator<SearchSuggestEntity> CREATOR = new a();
    private List<SuggestEntity> items;
    private String keyword;
    private String ops;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final SearchSuggestEntity createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.h(parcel, "parcel");
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList2.add(SuggestEntity.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new SearchSuggestEntity(arrayList, parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final SearchSuggestEntity[] newArray(int i11) {
            return new SearchSuggestEntity[i11];
        }
    }

    public SearchSuggestEntity(List<SuggestEntity> list, String str, String str2) {
        this.items = list;
        this.keyword = str;
        this.ops = str2;
    }

    public static /* synthetic */ SearchSuggestEntity copy$default(SearchSuggestEntity searchSuggestEntity, List<SuggestEntity> list, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = searchSuggestEntity.items;
        }
        if ((i11 & 2) != 0) {
            str = searchSuggestEntity.keyword;
        }
        if ((i11 & 4) != 0) {
            str2 = searchSuggestEntity.ops;
        }
        return searchSuggestEntity.copy(list, str, str2);
    }

    public final List<SuggestEntity> component1() {
        return this.items;
    }

    public final String component2() {
        return this.keyword;
    }

    public final String component3() {
        return this.ops;
    }

    public final SearchSuggestEntity copy(List<SuggestEntity> list, String str, String str2) {
        return new SearchSuggestEntity(list, str, str2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchSuggestEntity)) {
            return false;
        }
        SearchSuggestEntity searchSuggestEntity = (SearchSuggestEntity) obj;
        if (Intrinsics.c(this.items, searchSuggestEntity.items) && Intrinsics.c(this.keyword, searchSuggestEntity.keyword) && Intrinsics.c(this.ops, searchSuggestEntity.ops)) {
            return true;
        }
        return false;
    }

    public final List<SuggestEntity> getItems() {
        return this.items;
    }

    public final String getKeyword() {
        return this.keyword;
    }

    public final String getOps() {
        return this.ops;
    }

    public int hashCode() {
        int i11;
        int i12;
        List<SuggestEntity> list = this.items;
        int i13 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i14 = i11 * 31;
        String str = this.keyword;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i15 = (i14 + i12) * 31;
        String str2 = this.ops;
        if (str2 != null) {
            i13 = str2.hashCode();
        }
        return i15 + i13;
    }

    public final void setItems(List<SuggestEntity> list) {
        this.items = list;
    }

    public final void setKeyword(String str) {
        this.keyword = str;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public String toString() {
        List<SuggestEntity> list = this.items;
        String str = this.keyword;
        String str2 = this.ops;
        return "SearchSuggestEntity(items=" + list + ", keyword=" + str + ", ops=" + str2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        List<SuggestEntity> list = this.items;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (SuggestEntity writeToParcel : list) {
                writeToParcel.writeToParcel(parcel, i11);
            }
        }
        parcel.writeString(this.keyword);
        parcel.writeString(this.ops);
    }
}
