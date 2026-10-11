package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003J)\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0006\u0010\u0012\u001a\u00020\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0013R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u001f"}, d2 = {"Lcom/transsion/search_pugc/bean/SearchSuggestItem;", "Landroid/os/Parcelable;", "topicType", "", "word", "verticalRank", "Lcom/transsion/ugcvideodetail/api/bean/UGCVerticalRank;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/transsion/ugcvideodetail/api/bean/UGCVerticalRank;)V", "getTopicType", "()Ljava/lang/String;", "getWord", "getVerticalRank", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVerticalRank;", "component1", "component2", "component3", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SearchSuggestItem implements Parcelable {
    public static final Parcelable.Creator<SearchSuggestItem> CREATOR = new a();
    @SerializedName("topicType")
    private final String topicType;
    @SerializedName("verticalRank")
    private final UGCVerticalRank verticalRank;
    @SerializedName("word")
    private final String word;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final SearchSuggestItem createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new SearchSuggestItem(parcel.readString(), parcel.readString(), (UGCVerticalRank) parcel.readParcelable(SearchSuggestItem.class.getClassLoader()));
        }

        /* renamed from: b */
        public final SearchSuggestItem[] newArray(int i11) {
            return new SearchSuggestItem[i11];
        }
    }

    public SearchSuggestItem() {
        this((String) null, (String) null, (UGCVerticalRank) null, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ SearchSuggestItem copy$default(SearchSuggestItem searchSuggestItem, String str, String str2, UGCVerticalRank uGCVerticalRank, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = searchSuggestItem.topicType;
        }
        if ((i11 & 2) != 0) {
            str2 = searchSuggestItem.word;
        }
        if ((i11 & 4) != 0) {
            uGCVerticalRank = searchSuggestItem.verticalRank;
        }
        return searchSuggestItem.copy(str, str2, uGCVerticalRank);
    }

    public final String component1() {
        return this.topicType;
    }

    public final String component2() {
        return this.word;
    }

    public final UGCVerticalRank component3() {
        return this.verticalRank;
    }

    public final SearchSuggestItem copy(String str, String str2, UGCVerticalRank uGCVerticalRank) {
        Intrinsics.h(str, "topicType");
        Intrinsics.h(str2, "word");
        return new SearchSuggestItem(str, str2, uGCVerticalRank);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchSuggestItem)) {
            return false;
        }
        SearchSuggestItem searchSuggestItem = (SearchSuggestItem) obj;
        if (Intrinsics.c(this.topicType, searchSuggestItem.topicType) && Intrinsics.c(this.word, searchSuggestItem.word) && Intrinsics.c(this.verticalRank, searchSuggestItem.verticalRank)) {
            return true;
        }
        return false;
    }

    public final String getTopicType() {
        return this.topicType;
    }

    public final UGCVerticalRank getVerticalRank() {
        return this.verticalRank;
    }

    public final String getWord() {
        return this.word;
    }

    public int hashCode() {
        int i11;
        int hashCode = ((this.topicType.hashCode() * 31) + this.word.hashCode()) * 31;
        UGCVerticalRank uGCVerticalRank = this.verticalRank;
        if (uGCVerticalRank == null) {
            i11 = 0;
        } else {
            i11 = uGCVerticalRank.hashCode();
        }
        return hashCode + i11;
    }

    public String toString() {
        String str = this.topicType;
        String str2 = this.word;
        UGCVerticalRank uGCVerticalRank = this.verticalRank;
        return "SearchSuggestItem(topicType=" + str + ", word=" + str2 + ", verticalRank=" + uGCVerticalRank + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.topicType);
        parcel.writeString(this.word);
        parcel.writeParcelable(this.verticalRank, i11);
    }

    public SearchSuggestItem(String str, String str2, UGCVerticalRank uGCVerticalRank) {
        Intrinsics.h(str, "topicType");
        Intrinsics.h(str2, "word");
        this.topicType = str;
        this.word = str2;
        this.verticalRank = uGCVerticalRank;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SearchSuggestItem(String str, String str2, UGCVerticalRank uGCVerticalRank, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? "" : str, (i11 & 2) != 0 ? "" : str2, (i11 & 4) != 0 ? null : uGCVerticalRank);
    }
}
