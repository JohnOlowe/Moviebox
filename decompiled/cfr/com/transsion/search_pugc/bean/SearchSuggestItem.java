/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.SearchSuggestItem$a;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SearchSuggestItem
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final String topicType;
    private final UGCVerticalRank verticalRank;
    private final String word;

    static {
        SearchSuggestItem$a searchSuggestItem$a = new SearchSuggestItem$a();
        CREATOR = searchSuggestItem$a;
    }

    public SearchSuggestItem() {
        this(null, null, null, 7, null);
    }

    public SearchSuggestItem(String string2, String string3, UGCVerticalRank uGCVerticalRank) {
        Intrinsics.h(string2, "topicType");
        Intrinsics.h(string3, "word");
        this.topicType = string2;
        this.word = string3;
        this.verticalRank = uGCVerticalRank;
    }

    public /* synthetic */ SearchSuggestItem(String string2, String string3, UGCVerticalRank uGCVerticalRank, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        String string4 = "";
        if (n9 != 0) {
            string2 = string4;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = string4;
        }
        if ((n8 &= 4) != 0) {
            uGCVerticalRank = null;
        }
        this(string2, string3, uGCVerticalRank);
    }

    public static /* synthetic */ SearchSuggestItem copy$default(SearchSuggestItem searchSuggestItem, String string2, String string3, UGCVerticalRank uGCVerticalRank, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = searchSuggestItem.topicType;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = searchSuggestItem.word;
        }
        if ((n8 &= 4) != 0) {
            uGCVerticalRank = searchSuggestItem.verticalRank;
        }
        return searchSuggestItem.copy(string2, string3, uGCVerticalRank);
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

    public final SearchSuggestItem copy(String string2, String string3, UGCVerticalRank uGCVerticalRank) {
        Intrinsics.h(string2, "topicType");
        Intrinsics.h(string3, "word");
        SearchSuggestItem searchSuggestItem = new SearchSuggestItem(string2, string3, uGCVerticalRank);
        return searchSuggestItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SearchSuggestItem;
        if (!bl2) {
            return false;
        }
        object = (SearchSuggestItem)object;
        Object object2 = this.topicType;
        String string2 = ((SearchSuggestItem)object).topicType;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.word;
        string2 = ((SearchSuggestItem)object).word;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.verticalRank;
        object = ((SearchSuggestItem)object).verticalRank;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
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
        String string2 = this.topicType;
        int n8 = string2.hashCode() * 31;
        int n9 = this.word.hashCode();
        n8 = (n8 + n9) * 31;
        UGCVerticalRank uGCVerticalRank = this.verticalRank;
        if (uGCVerticalRank == null) {
            n9 = 0;
            uGCVerticalRank = null;
        } else {
            n9 = uGCVerticalRank.hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        String string2 = this.topicType;
        String string3 = this.word;
        UGCVerticalRank uGCVerticalRank = this.verticalRank;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SearchSuggestItem(topicType=");
        stringBuilder.append(string2);
        stringBuilder.append(", word=");
        stringBuilder.append(string3);
        stringBuilder.append(", verticalRank=");
        stringBuilder.append(uGCVerticalRank);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.topicType;
        parcel.writeString((String)object);
        object = this.word;
        parcel.writeString((String)object);
        object = this.verticalRank;
        parcel.writeParcelable((Parcelable)object, n8);
    }
}

