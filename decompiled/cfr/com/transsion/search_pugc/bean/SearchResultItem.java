/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.search_pugc.bean.SearchResultItem$a;
import com.transsion.search_pugc.constant.SearchType;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SearchResultItem
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final UGCCollection collection;
    private final UGCVideoHashTag hashTag;
    private String ops;
    private final String showType;
    private final String topicType;
    private final UGCVerticalRank verticalRank;
    private final UGCVideo video;

    static {
        SearchResultItem$a searchResultItem$a = new SearchResultItem$a();
        CREATOR = searchResultItem$a;
    }

    public SearchResultItem() {
        this(null, null, null, null, null, null, 63, null);
    }

    public SearchResultItem(String string2, UGCVideo uGCVideo, UGCCollection uGCCollection, UGCVerticalRank uGCVerticalRank, UGCVideoHashTag uGCVideoHashTag, String string3) {
        this.topicType = string2;
        this.video = uGCVideo;
        this.collection = uGCCollection;
        this.verticalRank = uGCVerticalRank;
        this.hashTag = uGCVideoHashTag;
        this.showType = string3;
        this.ops = "";
    }

    public /* synthetic */ SearchResultItem(String object, UGCVideo object2, UGCCollection object3, UGCVerticalRank parcelable, UGCVideoHashTag parcelable2, String object4, int n8, DefaultConstructorMarker object5) {
        String string2;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object5 = null;
        } else {
            object5 = object;
        }
        int n10 = n8 & 2;
        Object object6 = n10 != 0 ? null : object2;
        n10 = n8 & 4;
        Object object7 = n10 != 0 ? null : object3;
        n10 = n8 & 8;
        UGCVerticalRank uGCVerticalRank = n10 != 0 ? null : parcelable;
        n10 = n8 & 0x10;
        UGCVideoHashTag uGCVideoHashTag = n10 != 0 ? null : parcelable2;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            n8 = 0;
            string2 = null;
        } else {
            string2 = object4;
        }
        object = this;
        object2 = object5;
        object3 = object6;
        parcelable = object7;
        parcelable2 = uGCVerticalRank;
        object4 = uGCVideoHashTag;
        this((String)object5, (UGCVideo)object6, (UGCCollection)object7, uGCVerticalRank, uGCVideoHashTag, string2);
    }

    public static /* synthetic */ SearchResultItem copy$default(SearchResultItem searchResultItem, String string2, UGCVideo object, UGCCollection object2, UGCVerticalRank object3, UGCVideoHashTag parcelable, String object4, int n8, Object object5) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = searchResultItem.topicType;
        }
        if ((n9 = n8 & 2) != 0) {
            object = searchResultItem.video;
        }
        object5 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object2 = searchResultItem.collection;
        }
        UGCCollection uGCCollection = object2;
        n10 = n8 & 8;
        if (n10 != 0) {
            object3 = searchResultItem.verticalRank;
        }
        UGCVerticalRank uGCVerticalRank = object3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            parcelable = searchResultItem.hashTag;
        }
        UGCVideoHashTag uGCVideoHashTag = parcelable;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            object4 = searchResultItem.showType;
        }
        String string3 = object4;
        object = searchResultItem;
        object2 = string2;
        object3 = object5;
        parcelable = uGCCollection;
        object4 = uGCVerticalRank;
        object5 = string3;
        return searchResultItem.copy(string2, (UGCVideo)object3, uGCCollection, uGCVerticalRank, uGCVideoHashTag, string3);
    }

    public final String component1() {
        return this.topicType;
    }

    public final UGCVideo component2() {
        return this.video;
    }

    public final UGCCollection component3() {
        return this.collection;
    }

    public final UGCVerticalRank component4() {
        return this.verticalRank;
    }

    public final UGCVideoHashTag component5() {
        return this.hashTag;
    }

    public final String component6() {
        return this.showType;
    }

    public final SearchResultItem copy(String string2, UGCVideo uGCVideo, UGCCollection uGCCollection, UGCVerticalRank uGCVerticalRank, UGCVideoHashTag uGCVideoHashTag, String string3) {
        SearchResultItem searchResultItem = new SearchResultItem(string2, uGCVideo, uGCCollection, uGCVerticalRank, uGCVideoHashTag, string3);
        return searchResultItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SearchResultItem;
        if (!bl2) {
            return false;
        }
        object = (SearchResultItem)object;
        Object object2 = this.topicType;
        Object object3 = ((SearchResultItem)object).topicType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.video;
        object3 = ((SearchResultItem)object).video;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.collection;
        object3 = ((SearchResultItem)object).collection;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.verticalRank;
        object3 = ((SearchResultItem)object).verticalRank;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.hashTag;
        object3 = ((SearchResultItem)object).hashTag;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.showType;
        object = ((SearchResultItem)object).showType;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final UGCCollection getCollection() {
        return this.collection;
    }

    public final UGCVideoHashTag getHashTag() {
        return this.hashTag;
    }

    public final String getOps() {
        return this.ops;
    }

    public final SearchType getSearchType() {
        Object object;
        block7: {
            block6: {
                object = this.topicType;
                if (object == null) break block6;
                int n8 = object.hashCode();
                switch (n8) {
                    default: {
                        break;
                    }
                    case 2033770325: {
                        String string2 = "VERTICAL_RANK";
                        boolean bl = object.equals(string2);
                        if (!bl) break;
                        bl = this.getShowTypeExpand();
                        object = bl ? SearchType.VERTICAL_RANK : SearchType.VERTICAL_RANK_TYPE2;
                        break block7;
                    }
                    case 932115657: {
                        String string3 = "HASH_TAG";
                        boolean bl = object.equals(string3);
                        if (!bl) break;
                        object = SearchType.HASH_TAG;
                        break block7;
                    }
                    case 511113132: {
                        String string4 = "UGC_COLLECTION";
                        boolean bl = object.equals(string4);
                        if (!bl) break;
                        bl = this.getShowTypeExpand();
                        object = bl ? SearchType.UGC_COLLECTION : SearchType.UGC_VIDEO;
                        break block7;
                    }
                    case -1989652851: {
                        String string5 = "UGC_VIDEO";
                        boolean bl = object.equals(string5);
                        if (!bl) break;
                        object = SearchType.UGC_VIDEO;
                        break block7;
                    }
                }
            }
            object = SearchType.UNKNOW;
        }
        return object;
    }

    public final String getShowType() {
        return this.showType;
    }

    public final boolean getShowTypeExpand() {
        boolean bl;
        String string2 = this.showType;
        String string3 = "ShowTypeOne";
        boolean bl2 = Intrinsics.c(string2, string3);
        if (bl2) {
            bl = true;
        } else {
            string3 = "ShowTypeTwo";
            Intrinsics.c(string2, string3);
            bl = false;
            string2 = null;
        }
        return bl;
    }

    public final String getTopicType() {
        return this.topicType;
    }

    public final UGCVerticalRank getVerticalRank() {
        return this.verticalRank;
    }

    public final UGCVideo getVideo() {
        return this.video;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.topicType;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.video;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.collection;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((UGCCollection)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.verticalRank;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((UGCVerticalRank)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.hashTag;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((UGCVideoHashTag)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.showType;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setOps(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.ops = string2;
    }

    public String toString() {
        String string2 = this.topicType;
        UGCVideo uGCVideo = this.video;
        UGCCollection uGCCollection = this.collection;
        UGCVerticalRank uGCVerticalRank = this.verticalRank;
        UGCVideoHashTag uGCVideoHashTag = this.hashTag;
        String string3 = this.showType;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SearchResultItem(topicType=");
        stringBuilder.append(string2);
        stringBuilder.append(", video=");
        stringBuilder.append(uGCVideo);
        stringBuilder.append(", collection=");
        stringBuilder.append(uGCCollection);
        stringBuilder.append(", verticalRank=");
        stringBuilder.append(uGCVerticalRank);
        stringBuilder.append(", hashTag=");
        stringBuilder.append(uGCVideoHashTag);
        stringBuilder.append(", showType=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.topicType;
        parcel.writeString((String)object);
        object = this.video;
        parcel.writeSerializable((Serializable)object);
        object = this.collection;
        parcel.writeParcelable((Parcelable)object, n8);
        object = this.verticalRank;
        parcel.writeParcelable((Parcelable)object, n8);
        object = this.hashTag;
        parcel.writeParcelable((Parcelable)object, n8);
        String string2 = this.showType;
        parcel.writeString(string2);
    }
}

