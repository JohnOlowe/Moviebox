/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.room.sub.bean.subscription.CollectionItemTrending;
import com.transsion.room.sub.bean.subscription.TopicItemTrending$a;
import com.transsion.room.sub.bean.subscription.VerticalRankItemTrending;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class TopicItemTrending
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private CollectionItemTrending collection;
    private String topicType;
    private VerticalRankItemTrending verticalRank;
    private UGCVideo video;

    static {
        TopicItemTrending$a topicItemTrending$a = new TopicItemTrending$a();
        CREATOR = topicItemTrending$a;
    }

    public TopicItemTrending() {
        this(null, null, null, null, 15, null);
    }

    public TopicItemTrending(String string2, UGCVideo uGCVideo, CollectionItemTrending collectionItemTrending, VerticalRankItemTrending verticalRankItemTrending) {
        this.topicType = string2;
        this.video = uGCVideo;
        this.collection = collectionItemTrending;
        this.verticalRank = verticalRankItemTrending;
    }

    public /* synthetic */ TopicItemTrending(String string2, UGCVideo uGCVideo, CollectionItemTrending collectionItemTrending, VerticalRankItemTrending verticalRankItemTrending, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            uGCVideo = null;
        }
        if ((n9 = n8 & 4) != 0) {
            collectionItemTrending = null;
        }
        if ((n8 &= 8) != 0) {
            verticalRankItemTrending = null;
        }
        this(string2, uGCVideo, collectionItemTrending, verticalRankItemTrending);
    }

    public static /* synthetic */ TopicItemTrending copy$default(TopicItemTrending topicItemTrending, String string2, UGCVideo uGCVideo, CollectionItemTrending collectionItemTrending, VerticalRankItemTrending verticalRankItemTrending, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = topicItemTrending.topicType;
        }
        if ((n9 = n8 & 2) != 0) {
            uGCVideo = topicItemTrending.video;
        }
        if ((n9 = n8 & 4) != 0) {
            collectionItemTrending = topicItemTrending.collection;
        }
        if ((n8 &= 8) != 0) {
            verticalRankItemTrending = topicItemTrending.verticalRank;
        }
        return topicItemTrending.copy(string2, uGCVideo, collectionItemTrending, verticalRankItemTrending);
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

    public final TopicItemTrending copy(String string2, UGCVideo uGCVideo, CollectionItemTrending collectionItemTrending, VerticalRankItemTrending verticalRankItemTrending) {
        TopicItemTrending topicItemTrending = new TopicItemTrending(string2, uGCVideo, collectionItemTrending, verticalRankItemTrending);
        return topicItemTrending;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof TopicItemTrending;
        if (!bl2) {
            return false;
        }
        object = (TopicItemTrending)object;
        Object object2 = this.topicType;
        Object object3 = ((TopicItemTrending)object).topicType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.video;
        object3 = ((TopicItemTrending)object).video;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.collection;
        object3 = ((TopicItemTrending)object).collection;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.verticalRank;
        object = ((TopicItemTrending)object).verticalRank;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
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
            n8 = ((CollectionItemTrending)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.verticalRank;
        if (object != null) {
            n10 = ((VerticalRankItemTrending)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setCollection(CollectionItemTrending collectionItemTrending) {
        this.collection = collectionItemTrending;
    }

    public final void setTopicType(String string2) {
        this.topicType = string2;
    }

    public final void setVerticalRank(VerticalRankItemTrending verticalRankItemTrending) {
        this.verticalRank = verticalRankItemTrending;
    }

    public final void setVideo(UGCVideo uGCVideo) {
        this.video = uGCVideo;
    }

    public String toString() {
        String string2 = this.topicType;
        UGCVideo uGCVideo = this.video;
        CollectionItemTrending collectionItemTrending = this.collection;
        VerticalRankItemTrending verticalRankItemTrending = this.verticalRank;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TopicItemTrending(topicType=");
        stringBuilder.append(string2);
        stringBuilder.append(", video=");
        stringBuilder.append(uGCVideo);
        stringBuilder.append(", collection=");
        stringBuilder.append(collectionItemTrending);
        stringBuilder.append(", verticalRank=");
        stringBuilder.append(verticalRankItemTrending);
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
        int n9 = 1;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((CollectionItemTrending)object).writeToParcel(parcel, n8);
        }
        object = this.verticalRank;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((VerticalRankItemTrending)object).writeToParcel(parcel, n8);
        }
    }
}

