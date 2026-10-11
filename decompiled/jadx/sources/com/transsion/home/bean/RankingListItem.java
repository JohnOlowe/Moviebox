package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.transsion.moviedetailapi.bean.Subject;
import com.transsion.ugcvideodetail.api.bean.UGCContent;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003JE\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u001d\u001a\u00020\u001eJ\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u001eHÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u001eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0011\"\u0004\b\u0015\u0010\u0013R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u000f¨\u0006*"}, d2 = {"Lcom/transsion/home/bean/RankingListItem;", "Landroid/os/Parcelable;", "title", "", "subjects", "", "Lcom/transsion/moviedetailapi/bean/Subject;", "contentList", "Lcom/transsion/ugcvideodetail/api/bean/UGCContent;", "categoryId", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getSubjects", "()Ljava/util/List;", "setSubjects", "(Ljava/util/List;)V", "getContentList", "setContentList", "getCategoryId", "setCategoryId", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class RankingListItem implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<RankingListItem> CREATOR = new a();
    private String categoryId;
    private List<UGCContent> contentList;
    private List<? extends Subject> subjects;
    private String title;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final RankingListItem createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            ArrayList arrayList2 = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList.add(parcel.readSerializable());
                }
            }
            if (parcel.readInt() != 0) {
                int readInt2 = parcel.readInt();
                arrayList2 = new ArrayList(readInt2);
                for (int i12 = 0; i12 != readInt2; i12++) {
                    arrayList2.add(parcel.readParcelable(RankingListItem.class.getClassLoader()));
                }
            }
            return new RankingListItem(readString, arrayList, arrayList2, parcel.readString());
        }

        /* renamed from: b */
        public final RankingListItem[] newArray(int i11) {
            return new RankingListItem[i11];
        }
    }

    public RankingListItem() {
        this((String) null, (List) null, (List) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ RankingListItem copy$default(RankingListItem rankingListItem, String str, List<? extends Subject> list, List<UGCContent> list2, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = rankingListItem.title;
        }
        if ((i11 & 2) != 0) {
            list = rankingListItem.subjects;
        }
        if ((i11 & 4) != 0) {
            list2 = rankingListItem.contentList;
        }
        if ((i11 & 8) != 0) {
            str2 = rankingListItem.categoryId;
        }
        return rankingListItem.copy(str, list, list2, str2);
    }

    public final String component1() {
        return this.title;
    }

    public final List<Subject> component2() {
        return this.subjects;
    }

    public final List<UGCContent> component3() {
        return this.contentList;
    }

    public final String component4() {
        return this.categoryId;
    }

    public final RankingListItem copy(String str, List<? extends Subject> list, List<UGCContent> list2, String str2) {
        return new RankingListItem(str, list, list2, str2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RankingListItem)) {
            return false;
        }
        RankingListItem rankingListItem = (RankingListItem) obj;
        if (Intrinsics.c(this.title, rankingListItem.title) && Intrinsics.c(this.subjects, rankingListItem.subjects) && Intrinsics.c(this.contentList, rankingListItem.contentList) && Intrinsics.c(this.categoryId, rankingListItem.categoryId)) {
            return true;
        }
        return false;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final List<UGCContent> getContentList() {
        return this.contentList;
    }

    public final List<Subject> getSubjects() {
        return this.subjects;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        String str = this.title;
        int i14 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i15 = i11 * 31;
        List<? extends Subject> list = this.subjects;
        if (list == null) {
            i12 = 0;
        } else {
            i12 = list.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        List<UGCContent> list2 = this.contentList;
        if (list2 == null) {
            i13 = 0;
        } else {
            i13 = list2.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        String str2 = this.categoryId;
        if (str2 != null) {
            i14 = str2.hashCode();
        }
        return i17 + i14;
    }

    public final void setCategoryId(String str) {
        this.categoryId = str;
    }

    public final void setContentList(List<UGCContent> list) {
        this.contentList = list;
    }

    public final void setSubjects(List<? extends Subject> list) {
        this.subjects = list;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        String str = this.title;
        List<? extends Subject> list = this.subjects;
        List<UGCContent> list2 = this.contentList;
        String str2 = this.categoryId;
        return "RankingListItem(title=" + str + ", subjects=" + list + ", contentList=" + list2 + ", categoryId=" + str2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.title);
        List<? extends Subject> list = this.subjects;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (Serializable writeSerializable : list) {
                parcel.writeSerializable(writeSerializable);
            }
        }
        List<UGCContent> list2 = this.contentList;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            for (UGCContent writeParcelable : list2) {
                parcel.writeParcelable(writeParcelable, i11);
            }
        }
        parcel.writeString(this.categoryId);
    }

    public RankingListItem(String str, List<? extends Subject> list, List<UGCContent> list2, String str2) {
        this.title = str;
        this.subjects = list;
        this.contentList = list2;
        this.categoryId = str2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ RankingListItem(String str, List list, List list2, String str2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : list, (i11 & 4) != 0 ? null : list2, (i11 & 8) != 0 ? null : str2);
    }
}
