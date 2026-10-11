package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.transsion.search_pugc.constant.SearchType;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010)\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003JQ\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010-\u001a\u00020.J\u0013\u0010/\u001a\u00020\u001b2\b\u00100\u001a\u0004\u0018\u000101HÖ\u0003J\t\u00102\u001a\u00020.HÖ\u0001J\t\u00103\u001a\u00020\u0003HÖ\u0001J\u0016\u00104\u001a\u0002052\u0006\u00106\u001a\u0002072\u0006\u00108\u001a\u00020.R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0018\u0010\b\u001a\u0004\u0018\u00010\t8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0018\u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010R\u0011\u0010\u001a\u001a\u00020\u001b8F¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u001e\u001a\u00020\u001f8F¢\u0006\u0006\u001a\u0004\b \u0010!R\u001a\u0010\"\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010%¨\u00069"}, d2 = {"Lcom/transsion/search_pugc/bean/SearchResultItem;", "Landroid/os/Parcelable;", "topicType", "", "video", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "collection", "Lcom/transsion/ugcvideodetail/api/bean/UGCCollection;", "verticalRank", "Lcom/transsion/ugcvideodetail/api/bean/UGCVerticalRank;", "hashTag", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoHashTag;", "showType", "<init>", "(Ljava/lang/String;Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;Lcom/transsion/ugcvideodetail/api/bean/UGCCollection;Lcom/transsion/ugcvideodetail/api/bean/UGCVerticalRank;Lcom/transsion/ugcvideodetail/api/bean/UGCVideoHashTag;Ljava/lang/String;)V", "getTopicType", "()Ljava/lang/String;", "getVideo", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "getCollection", "()Lcom/transsion/ugcvideodetail/api/bean/UGCCollection;", "getVerticalRank", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVerticalRank;", "getHashTag", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVideoHashTag;", "getShowType", "showTypeExpand", "", "getShowTypeExpand", "()Z", "searchType", "Lcom/transsion/search_pugc/constant/SearchType;", "getSearchType", "()Lcom/transsion/search_pugc/constant/SearchType;", "ops", "getOps", "setOps", "(Ljava/lang/String;)V", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SearchResultItem implements Parcelable {
    public static final Parcelable.Creator<SearchResultItem> CREATOR = new a();
    @SerializedName("collection")
    private final UGCCollection collection;
    @SerializedName("hashTag")
    private final UGCVideoHashTag hashTag;
    private String ops;
    @SerializedName("showType")
    private final String showType;
    @SerializedName("topicType")
    private final String topicType;
    @SerializedName("verticalRank")
    private final UGCVerticalRank verticalRank;
    @SerializedName("video")
    private final UGCVideo video;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final SearchResultItem createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            Class<SearchResultItem> cls = SearchResultItem.class;
            return new SearchResultItem(parcel.readString(), (UGCVideo) parcel.readSerializable(), (UGCCollection) parcel.readParcelable(cls.getClassLoader()), (UGCVerticalRank) parcel.readParcelable(cls.getClassLoader()), (UGCVideoHashTag) parcel.readParcelable(cls.getClassLoader()), parcel.readString());
        }

        /* renamed from: b */
        public final SearchResultItem[] newArray(int i11) {
            return new SearchResultItem[i11];
        }
    }

    public SearchResultItem() {
        this((String) null, (UGCVideo) null, (UGCCollection) null, (UGCVerticalRank) null, (UGCVideoHashTag) null, (String) null, 63, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ SearchResultItem copy$default(SearchResultItem searchResultItem, String str, UGCVideo uGCVideo, UGCCollection uGCCollection, UGCVerticalRank uGCVerticalRank, UGCVideoHashTag uGCVideoHashTag, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = searchResultItem.topicType;
        }
        if ((i11 & 2) != 0) {
            uGCVideo = searchResultItem.video;
        }
        UGCVideo uGCVideo2 = uGCVideo;
        if ((i11 & 4) != 0) {
            uGCCollection = searchResultItem.collection;
        }
        UGCCollection uGCCollection2 = uGCCollection;
        if ((i11 & 8) != 0) {
            uGCVerticalRank = searchResultItem.verticalRank;
        }
        UGCVerticalRank uGCVerticalRank2 = uGCVerticalRank;
        if ((i11 & 16) != 0) {
            uGCVideoHashTag = searchResultItem.hashTag;
        }
        UGCVideoHashTag uGCVideoHashTag2 = uGCVideoHashTag;
        if ((i11 & 32) != 0) {
            str2 = searchResultItem.showType;
        }
        return searchResultItem.copy(str, uGCVideo2, uGCCollection2, uGCVerticalRank2, uGCVideoHashTag2, str2);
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

    public final SearchResultItem copy(String str, UGCVideo uGCVideo, UGCCollection uGCCollection, UGCVerticalRank uGCVerticalRank, UGCVideoHashTag uGCVideoHashTag, String str2) {
        return new SearchResultItem(str, uGCVideo, uGCCollection, uGCVerticalRank, uGCVideoHashTag, str2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SearchResultItem)) {
            return false;
        }
        SearchResultItem searchResultItem = (SearchResultItem) obj;
        if (Intrinsics.c(this.topicType, searchResultItem.topicType) && Intrinsics.c(this.video, searchResultItem.video) && Intrinsics.c(this.collection, searchResultItem.collection) && Intrinsics.c(this.verticalRank, searchResultItem.verticalRank) && Intrinsics.c(this.hashTag, searchResultItem.hashTag) && Intrinsics.c(this.showType, searchResultItem.showType)) {
            return true;
        }
        return false;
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
        String str = this.topicType;
        if (str != null) {
            switch (str.hashCode()) {
                case -1989652851:
                    if (str.equals("UGC_VIDEO")) {
                        return SearchType.UGC_VIDEO;
                    }
                    break;
                case 511113132:
                    if (str.equals("UGC_COLLECTION")) {
                        if (getShowTypeExpand()) {
                            return SearchType.UGC_COLLECTION;
                        }
                        return SearchType.UGC_VIDEO;
                    }
                    break;
                case 932115657:
                    if (str.equals("HASH_TAG")) {
                        return SearchType.HASH_TAG;
                    }
                    break;
                case 2033770325:
                    if (str.equals("VERTICAL_RANK")) {
                        if (getShowTypeExpand()) {
                            return SearchType.VERTICAL_RANK;
                        }
                        return SearchType.VERTICAL_RANK_TYPE2;
                    }
                    break;
            }
        }
        return SearchType.UNKNOW;
    }

    public final String getShowType() {
        return this.showType;
    }

    public final boolean getShowTypeExpand() {
        String str = this.showType;
        if (Intrinsics.c(str, "ShowTypeOne")) {
            return true;
        }
        Intrinsics.c(str, "ShowTypeTwo");
        return false;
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
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        String str = this.topicType;
        int i16 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i17 = i11 * 31;
        UGCVideo uGCVideo = this.video;
        if (uGCVideo == null) {
            i12 = 0;
        } else {
            i12 = uGCVideo.hashCode();
        }
        int i18 = (i17 + i12) * 31;
        UGCCollection uGCCollection = this.collection;
        if (uGCCollection == null) {
            i13 = 0;
        } else {
            i13 = uGCCollection.hashCode();
        }
        int i19 = (i18 + i13) * 31;
        UGCVerticalRank uGCVerticalRank = this.verticalRank;
        if (uGCVerticalRank == null) {
            i14 = 0;
        } else {
            i14 = uGCVerticalRank.hashCode();
        }
        int i20 = (i19 + i14) * 31;
        UGCVideoHashTag uGCVideoHashTag = this.hashTag;
        if (uGCVideoHashTag == null) {
            i15 = 0;
        } else {
            i15 = uGCVideoHashTag.hashCode();
        }
        int i21 = (i20 + i15) * 31;
        String str2 = this.showType;
        if (str2 != null) {
            i16 = str2.hashCode();
        }
        return i21 + i16;
    }

    public final void setOps(String str) {
        Intrinsics.h(str, "<set-?>");
        this.ops = str;
    }

    public String toString() {
        String str = this.topicType;
        UGCVideo uGCVideo = this.video;
        UGCCollection uGCCollection = this.collection;
        UGCVerticalRank uGCVerticalRank = this.verticalRank;
        UGCVideoHashTag uGCVideoHashTag = this.hashTag;
        String str2 = this.showType;
        return "SearchResultItem(topicType=" + str + ", video=" + uGCVideo + ", collection=" + uGCCollection + ", verticalRank=" + uGCVerticalRank + ", hashTag=" + uGCVideoHashTag + ", showType=" + str2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.topicType);
        parcel.writeSerializable(this.video);
        parcel.writeParcelable(this.collection, i11);
        parcel.writeParcelable(this.verticalRank, i11);
        parcel.writeParcelable(this.hashTag, i11);
        parcel.writeString(this.showType);
    }

    public SearchResultItem(String str, UGCVideo uGCVideo, UGCCollection uGCCollection, UGCVerticalRank uGCVerticalRank, UGCVideoHashTag uGCVideoHashTag, String str2) {
        this.topicType = str;
        this.video = uGCVideo;
        this.collection = uGCCollection;
        this.verticalRank = uGCVerticalRank;
        this.hashTag = uGCVideoHashTag;
        this.showType = str2;
        this.ops = "";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ SearchResultItem(java.lang.String r6, com.transsion.ugcvideodetail.api.bean.UGCVideo r7, com.transsion.ugcvideodetail.api.bean.UGCCollection r8, com.transsion.ugcvideodetail.api.bean.UGCVerticalRank r9, com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag r10, java.lang.String r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
        /*
            r5 = this;
            r13 = r12 & 1
            r0 = 0
            if (r13 == 0) goto L_0x0007
            r13 = r0
            goto L_0x0008
        L_0x0007:
            r13 = r6
        L_0x0008:
            r6 = r12 & 2
            if (r6 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r7
        L_0x000f:
            r6 = r12 & 4
            if (r6 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r8
        L_0x0016:
            r6 = r12 & 8
            if (r6 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r9
        L_0x001d:
            r6 = r12 & 16
            if (r6 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r10
        L_0x0024:
            r6 = r12 & 32
            if (r6 == 0) goto L_0x002a
            r12 = r0
            goto L_0x002b
        L_0x002a:
            r12 = r11
        L_0x002b:
            r6 = r5
            r7 = r13
            r8 = r1
            r9 = r2
            r10 = r3
            r11 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search_pugc.bean.SearchResultItem.<init>(java.lang.String, com.transsion.ugcvideodetail.api.bean.UGCVideo, com.transsion.ugcvideodetail.api.bean.UGCCollection, com.transsion.ugcvideodetail.api.bean.UGCVerticalRank, com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
