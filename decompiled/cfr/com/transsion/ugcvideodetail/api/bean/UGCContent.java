/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.api.bean;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.ugcvideodetail.api.bean.UGCCollection;
import com.transsion.ugcvideodetail.api.bean.UGCContent$a;
import com.transsion.ugcvideodetail.api.bean.UGCVerticalRank;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UGCContent
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private UGCCollection collection;
    private UGCVideoHashTag hashTag;
    private String topicType;
    private UGCVerticalRank verticalRank;
    private UGCVideo video;

    static {
        UGCContent$a uGCContent$a = new UGCContent$a();
        CREATOR = uGCContent$a;
    }

    public UGCContent() {
        this(null, null, null, null, null, 31, null);
    }

    public UGCContent(String string2, UGCVideo uGCVideo, UGCCollection uGCCollection, UGCVerticalRank uGCVerticalRank, UGCVideoHashTag uGCVideoHashTag) {
        this.topicType = string2;
        this.video = uGCVideo;
        this.collection = uGCCollection;
        this.verticalRank = uGCVerticalRank;
        this.hashTag = uGCVideoHashTag;
    }

    public /* synthetic */ UGCContent(String object, UGCVideo object2, UGCCollection object3, UGCVerticalRank parcelable, UGCVideoHashTag parcelable2, int n8, DefaultConstructorMarker object4) {
        UGCVideoHashTag uGCVideoHashTag;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object4 = null;
        } else {
            object4 = object;
        }
        int n10 = n8 & 2;
        Object object5 = n10 != 0 ? null : object2;
        n10 = n8 & 4;
        Object object6 = n10 != 0 ? null : object3;
        n10 = n8 & 8;
        UGCVerticalRank uGCVerticalRank = n10 != 0 ? null : parcelable;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            n8 = 0;
            uGCVideoHashTag = null;
        } else {
            uGCVideoHashTag = parcelable2;
        }
        object = this;
        object2 = object4;
        object3 = object5;
        parcelable = object6;
        parcelable2 = uGCVerticalRank;
        this((String)object4, (UGCVideo)object5, (UGCCollection)object6, uGCVerticalRank, uGCVideoHashTag);
    }

    public static /* synthetic */ UGCContent copy$default(UGCContent uGCContent, String string2, UGCVideo object, UGCCollection object2, UGCVerticalRank object3, UGCVideoHashTag parcelable, int n8, Object object4) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = uGCContent.topicType;
        }
        if ((n9 = n8 & 2) != 0) {
            object = uGCContent.video;
        }
        object4 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object2 = uGCContent.collection;
        }
        UGCCollection uGCCollection = object2;
        n10 = n8 & 8;
        if (n10 != 0) {
            object3 = uGCContent.verticalRank;
        }
        UGCVerticalRank uGCVerticalRank = object3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            parcelable = uGCContent.hashTag;
        }
        UGCVideoHashTag uGCVideoHashTag = parcelable;
        object = uGCContent;
        object2 = string2;
        object3 = object4;
        parcelable = uGCCollection;
        object4 = uGCVideoHashTag;
        return uGCContent.copy(string2, (UGCVideo)object3, uGCCollection, uGCVerticalRank, uGCVideoHashTag);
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

    public final UGCContent copy(String string2, UGCVideo uGCVideo, UGCCollection uGCCollection, UGCVerticalRank uGCVerticalRank, UGCVideoHashTag uGCVideoHashTag) {
        UGCContent uGCContent = new UGCContent(string2, uGCVideo, uGCCollection, uGCVerticalRank, uGCVideoHashTag);
        return uGCContent;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof UGCContent;
        if (!bl2) {
            return false;
        }
        object = (UGCContent)object;
        Object object2 = this.topicType;
        Object object3 = ((UGCContent)object).topicType;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.video;
        object3 = ((UGCContent)object).video;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.collection;
        object3 = ((UGCContent)object).collection;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.verticalRank;
        object3 = ((UGCContent)object).verticalRank;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.hashTag;
        object = ((UGCContent)object).hashTag;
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
        if (object != null) {
            n10 = ((UGCVideoHashTag)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setCollection(UGCCollection uGCCollection) {
        this.collection = uGCCollection;
    }

    public final void setHashTag(UGCVideoHashTag uGCVideoHashTag) {
        this.hashTag = uGCVideoHashTag;
    }

    public final void setTopicType(String string2) {
        this.topicType = string2;
    }

    public final void setVerticalRank(UGCVerticalRank uGCVerticalRank) {
        this.verticalRank = uGCVerticalRank;
    }

    public final void setVideo(UGCVideo uGCVideo) {
        this.video = uGCVideo;
    }

    public String toString() {
        String string2 = this.topicType;
        UGCVideo uGCVideo = this.video;
        UGCCollection uGCCollection = this.collection;
        UGCVerticalRank uGCVerticalRank = this.verticalRank;
        UGCVideoHashTag uGCVideoHashTag = this.hashTag;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("UGCContent(topicType=");
        stringBuilder.append(string2);
        stringBuilder.append(", video=");
        stringBuilder.append(uGCVideo);
        stringBuilder.append(", collection=");
        stringBuilder.append(uGCCollection);
        stringBuilder.append(", verticalRank=");
        stringBuilder.append(uGCVerticalRank);
        stringBuilder.append(", hashTag=");
        stringBuilder.append(uGCVideoHashTag);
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
            ((UGCCollection)object).writeToParcel(parcel, n8);
        }
        object = this.verticalRank;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((UGCVerticalRank)object).writeToParcel(parcel, n8);
        }
        object = this.hashTag;
        if (object == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((UGCVideoHashTag)object).writeToParcel(parcel, n8);
        }
    }
}

