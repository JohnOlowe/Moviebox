package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\tHÆ\u0003J9\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001J\u0006\u0010!\u001a\u00020\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&HÖ\u0003J\t\u0010'\u001a\u00020\"HÖ\u0001J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\u0016\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\"R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006."}, d2 = {"Lcom/transsion/room/sub/bean/subscription/TopicItemTrending;", "Landroid/os/Parcelable;", "topicType", "", "video", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "collection", "Lcom/transsion/room/sub/bean/subscription/CollectionItemTrending;", "verticalRank", "Lcom/transsion/room/sub/bean/subscription/VerticalRankItemTrending;", "<init>", "(Ljava/lang/String;Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;Lcom/transsion/room/sub/bean/subscription/CollectionItemTrending;Lcom/transsion/room/sub/bean/subscription/VerticalRankItemTrending;)V", "getTopicType", "()Ljava/lang/String;", "setTopicType", "(Ljava/lang/String;)V", "getVideo", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "setVideo", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;)V", "getCollection", "()Lcom/transsion/room/sub/bean/subscription/CollectionItemTrending;", "setCollection", "(Lcom/transsion/room/sub/bean/subscription/CollectionItemTrending;)V", "getVerticalRank", "()Lcom/transsion/room/sub/bean/subscription/VerticalRankItemTrending;", "setVerticalRank", "(Lcom/transsion/room/sub/bean/subscription/VerticalRankItemTrending;)V", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class TopicItemTrending implements Parcelable {
    public static final Parcelable.Creator<TopicItemTrending> CREATOR = new a();
    private CollectionItemTrending collection;
    private String topicType;
    private VerticalRankItemTrending verticalRank;
    private UGCVideo video;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final TopicItemTrending createFromParcel(Parcel parcel) {
            CollectionItemTrending collectionItemTrending;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            UGCVideo uGCVideo = (UGCVideo) parcel.readSerializable();
            VerticalRankItemTrending verticalRankItemTrending = null;
            if (parcel.readInt() == 0) {
                collectionItemTrending = null;
            } else {
                collectionItemTrending = CollectionItemTrending.CREATOR.createFromParcel(parcel);
            }
            CollectionItemTrending collectionItemTrending2 = collectionItemTrending;
            if (parcel.readInt() != 0) {
                verticalRankItemTrending = VerticalRankItemTrending.CREATOR.createFromParcel(parcel);
            }
            return new TopicItemTrending(readString, uGCVideo, collectionItemTrending2, verticalRankItemTrending);
        }

        /* renamed from: b */
        public final TopicItemTrending[] newArray(int i11) {
            return new TopicItemTrending[i11];
        }
    }

    public TopicItemTrending() {
        this((String) null, (UGCVideo) null, (CollectionItemTrending) null, (VerticalRankItemTrending) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ TopicItemTrending copy$default(TopicItemTrending topicItemTrending, String str, UGCVideo uGCVideo, CollectionItemTrending collectionItemTrending, VerticalRankItemTrending verticalRankItemTrending, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = topicItemTrending.topicType;
        }
        if ((i11 & 2) != 0) {
            uGCVideo = topicItemTrending.video;
        }
        if ((i11 & 4) != 0) {
            collectionItemTrending = topicItemTrending.collection;
        }
        if ((i11 & 8) != 0) {
            verticalRankItemTrending = topicItemTrending.verticalRank;
        }
        return topicItemTrending.copy(str, uGCVideo, collectionItemTrending, verticalRankItemTrending);
    }

    public final String component1() {
        return this.topicType;
    }

    public final UGCVideo component2() {
        return this.video;
    }

    public final CollectionItemTrending component3() {
        return this.collection;
    }

    public final VerticalRankItemTrending component4() {
        return this.verticalRank;
    }

    public final TopicItemTrending copy(String str, UGCVideo uGCVideo, CollectionItemTrending collectionItemTrending, VerticalRankItemTrending verticalRankItemTrending) {
        return new TopicItemTrending(str, uGCVideo, collectionItemTrending, verticalRankItemTrending);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TopicItemTrending)) {
            return false;
        }
        TopicItemTrending topicItemTrending = (TopicItemTrending) obj;
        if (Intrinsics.c(this.topicType, topicItemTrending.topicType) && Intrinsics.c(this.video, topicItemTrending.video) && Intrinsics.c(this.collection, topicItemTrending.collection) && Intrinsics.c(this.verticalRank, topicItemTrending.verticalRank)) {
            return true;
        }
        return false;
    }

    public final CollectionItemTrending getCollection() {
        return this.collection;
    }

    public final String getTopicType() {
        return this.topicType;
    }

    public final VerticalRankItemTrending getVerticalRank() {
        return this.verticalRank;
    }

    public final UGCVideo getVideo() {
        return this.video;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        String str = this.topicType;
        int i14 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i15 = i11 * 31;
        UGCVideo uGCVideo = this.video;
        if (uGCVideo == null) {
            i12 = 0;
        } else {
            i12 = uGCVideo.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        CollectionItemTrending collectionItemTrending = this.collection;
        if (collectionItemTrending == null) {
            i13 = 0;
        } else {
            i13 = collectionItemTrending.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        VerticalRankItemTrending verticalRankItemTrending = this.verticalRank;
        if (verticalRankItemTrending != null) {
            i14 = verticalRankItemTrending.hashCode();
        }
        return i17 + i14;
    }

    public final void setCollection(CollectionItemTrending collectionItemTrending) {
        this.collection = collectionItemTrending;
    }

    public final void setTopicType(String str) {
        this.topicType = str;
    }

    public final void setVerticalRank(VerticalRankItemTrending verticalRankItemTrending) {
        this.verticalRank = verticalRankItemTrending;
    }

    public final void setVideo(UGCVideo uGCVideo) {
        this.video = uGCVideo;
    }

    public String toString() {
        String str = this.topicType;
        UGCVideo uGCVideo = this.video;
        CollectionItemTrending collectionItemTrending = this.collection;
        VerticalRankItemTrending verticalRankItemTrending = this.verticalRank;
        return "TopicItemTrending(topicType=" + str + ", video=" + uGCVideo + ", collection=" + collectionItemTrending + ", verticalRank=" + verticalRankItemTrending + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.topicType);
        parcel.writeSerializable(this.video);
        CollectionItemTrending collectionItemTrending = this.collection;
        if (collectionItemTrending == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            collectionItemTrending.writeToParcel(parcel, i11);
        }
        VerticalRankItemTrending verticalRankItemTrending = this.verticalRank;
        if (verticalRankItemTrending == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        verticalRankItemTrending.writeToParcel(parcel, i11);
    }

    public TopicItemTrending(String str, UGCVideo uGCVideo, CollectionItemTrending collectionItemTrending, VerticalRankItemTrending verticalRankItemTrending) {
        this.topicType = str;
        this.video = uGCVideo;
        this.collection = collectionItemTrending;
        this.verticalRank = verticalRankItemTrending;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TopicItemTrending(String str, UGCVideo uGCVideo, CollectionItemTrending collectionItemTrending, VerticalRankItemTrending verticalRankItemTrending, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : uGCVideo, (i11 & 4) != 0 ? null : collectionItemTrending, (i11 & 8) != 0 ? null : verticalRankItemTrending);
    }
}
