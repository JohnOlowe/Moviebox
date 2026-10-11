package com.transsion.ugcvideodetail.api.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001d\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BC\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u000bHÆ\u0003JE\u0010'\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0006\u0010(\u001a\u00020)J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010-HÖ\u0003J\t\u0010.\u001a\u00020)HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001J\u0016\u00100\u001a\u0002012\u0006\u00102\u001a\u0002032\u0006\u00104\u001a\u00020)R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR \u0010\n\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u00065"}, d2 = {"Lcom/transsion/ugcvideodetail/api/bean/UGCContent;", "Landroid/os/Parcelable;", "topicType", "", "video", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "collection", "Lcom/transsion/ugcvideodetail/api/bean/UGCCollection;", "verticalRank", "Lcom/transsion/ugcvideodetail/api/bean/UGCVerticalRank;", "hashTag", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoHashTag;", "<init>", "(Ljava/lang/String;Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;Lcom/transsion/ugcvideodetail/api/bean/UGCCollection;Lcom/transsion/ugcvideodetail/api/bean/UGCVerticalRank;Lcom/transsion/ugcvideodetail/api/bean/UGCVideoHashTag;)V", "getTopicType", "()Ljava/lang/String;", "setTopicType", "(Ljava/lang/String;)V", "getVideo", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "setVideo", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;)V", "getCollection", "()Lcom/transsion/ugcvideodetail/api/bean/UGCCollection;", "setCollection", "(Lcom/transsion/ugcvideodetail/api/bean/UGCCollection;)V", "getVerticalRank", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVerticalRank;", "setVerticalRank", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVerticalRank;)V", "getHashTag", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVideoHashTag;", "setHashTag", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideoHashTag;)V", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "UGCVideoDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UGCContent implements Parcelable {
    public static final Parcelable.Creator<UGCContent> CREATOR = new a();
    @SerializedName("collection")
    private UGCCollection collection;
    @SerializedName("hashTag")
    private UGCVideoHashTag hashTag;
    @SerializedName("topicType")
    private String topicType;
    @SerializedName("verticalRank")
    private UGCVerticalRank verticalRank;
    @SerializedName("video")
    private UGCVideo video;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final UGCContent createFromParcel(Parcel parcel) {
            UGCCollection uGCCollection;
            UGCVerticalRank uGCVerticalRank;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            UGCVideo uGCVideo = (UGCVideo) parcel.readSerializable();
            UGCVideoHashTag uGCVideoHashTag = null;
            if (parcel.readInt() == 0) {
                uGCCollection = null;
            } else {
                uGCCollection = UGCCollection.CREATOR.createFromParcel(parcel);
            }
            UGCCollection uGCCollection2 = uGCCollection;
            if (parcel.readInt() == 0) {
                uGCVerticalRank = null;
            } else {
                uGCVerticalRank = UGCVerticalRank.CREATOR.createFromParcel(parcel);
            }
            UGCVerticalRank uGCVerticalRank2 = uGCVerticalRank;
            if (parcel.readInt() != 0) {
                uGCVideoHashTag = UGCVideoHashTag.CREATOR.createFromParcel(parcel);
            }
            return new UGCContent(readString, uGCVideo, uGCCollection2, uGCVerticalRank2, uGCVideoHashTag);
        }

        /* renamed from: b */
        public final UGCContent[] newArray(int i11) {
            return new UGCContent[i11];
        }
    }

    public UGCContent() {
        this((String) null, (UGCVideo) null, (UGCCollection) null, (UGCVerticalRank) null, (UGCVideoHashTag) null, 31, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ UGCContent copy$default(UGCContent uGCContent, String str, UGCVideo uGCVideo, UGCCollection uGCCollection, UGCVerticalRank uGCVerticalRank, UGCVideoHashTag uGCVideoHashTag, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = uGCContent.topicType;
        }
        if ((i11 & 2) != 0) {
            uGCVideo = uGCContent.video;
        }
        UGCVideo uGCVideo2 = uGCVideo;
        if ((i11 & 4) != 0) {
            uGCCollection = uGCContent.collection;
        }
        UGCCollection uGCCollection2 = uGCCollection;
        if ((i11 & 8) != 0) {
            uGCVerticalRank = uGCContent.verticalRank;
        }
        UGCVerticalRank uGCVerticalRank2 = uGCVerticalRank;
        if ((i11 & 16) != 0) {
            uGCVideoHashTag = uGCContent.hashTag;
        }
        return uGCContent.copy(str, uGCVideo2, uGCCollection2, uGCVerticalRank2, uGCVideoHashTag);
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

    public final UGCContent copy(String str, UGCVideo uGCVideo, UGCCollection uGCCollection, UGCVerticalRank uGCVerticalRank, UGCVideoHashTag uGCVideoHashTag) {
        return new UGCContent(str, uGCVideo, uGCCollection, uGCVerticalRank, uGCVideoHashTag);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UGCContent)) {
            return false;
        }
        UGCContent uGCContent = (UGCContent) obj;
        if (Intrinsics.c(this.topicType, uGCContent.topicType) && Intrinsics.c(this.video, uGCContent.video) && Intrinsics.c(this.collection, uGCContent.collection) && Intrinsics.c(this.verticalRank, uGCContent.verticalRank) && Intrinsics.c(this.hashTag, uGCContent.hashTag)) {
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
        String str = this.topicType;
        int i15 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i16 = i11 * 31;
        UGCVideo uGCVideo = this.video;
        if (uGCVideo == null) {
            i12 = 0;
        } else {
            i12 = uGCVideo.hashCode();
        }
        int i17 = (i16 + i12) * 31;
        UGCCollection uGCCollection = this.collection;
        if (uGCCollection == null) {
            i13 = 0;
        } else {
            i13 = uGCCollection.hashCode();
        }
        int i18 = (i17 + i13) * 31;
        UGCVerticalRank uGCVerticalRank = this.verticalRank;
        if (uGCVerticalRank == null) {
            i14 = 0;
        } else {
            i14 = uGCVerticalRank.hashCode();
        }
        int i19 = (i18 + i14) * 31;
        UGCVideoHashTag uGCVideoHashTag = this.hashTag;
        if (uGCVideoHashTag != null) {
            i15 = uGCVideoHashTag.hashCode();
        }
        return i19 + i15;
    }

    public final void setCollection(UGCCollection uGCCollection) {
        this.collection = uGCCollection;
    }

    public final void setHashTag(UGCVideoHashTag uGCVideoHashTag) {
        this.hashTag = uGCVideoHashTag;
    }

    public final void setTopicType(String str) {
        this.topicType = str;
    }

    public final void setVerticalRank(UGCVerticalRank uGCVerticalRank) {
        this.verticalRank = uGCVerticalRank;
    }

    public final void setVideo(UGCVideo uGCVideo) {
        this.video = uGCVideo;
    }

    public String toString() {
        String str = this.topicType;
        UGCVideo uGCVideo = this.video;
        UGCCollection uGCCollection = this.collection;
        UGCVerticalRank uGCVerticalRank = this.verticalRank;
        UGCVideoHashTag uGCVideoHashTag = this.hashTag;
        return "UGCContent(topicType=" + str + ", video=" + uGCVideo + ", collection=" + uGCCollection + ", verticalRank=" + uGCVerticalRank + ", hashTag=" + uGCVideoHashTag + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.topicType);
        parcel.writeSerializable(this.video);
        UGCCollection uGCCollection = this.collection;
        if (uGCCollection == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            uGCCollection.writeToParcel(parcel, i11);
        }
        UGCVerticalRank uGCVerticalRank = this.verticalRank;
        if (uGCVerticalRank == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            uGCVerticalRank.writeToParcel(parcel, i11);
        }
        UGCVideoHashTag uGCVideoHashTag = this.hashTag;
        if (uGCVideoHashTag == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        uGCVideoHashTag.writeToParcel(parcel, i11);
    }

    public UGCContent(String str, UGCVideo uGCVideo, UGCCollection uGCCollection, UGCVerticalRank uGCVerticalRank, UGCVideoHashTag uGCVideoHashTag) {
        this.topicType = str;
        this.video = uGCVideo;
        this.collection = uGCCollection;
        this.verticalRank = uGCVerticalRank;
        this.hashTag = uGCVideoHashTag;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ UGCContent(java.lang.String r5, com.transsion.ugcvideodetail.api.bean.UGCVideo r6, com.transsion.ugcvideodetail.api.bean.UGCCollection r7, com.transsion.ugcvideodetail.api.bean.UGCVerticalRank r8, com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r5
        L_0x0008:
            r5 = r10 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0023
            r10 = r0
            goto L_0x0024
        L_0x0023:
            r10 = r9
        L_0x0024:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.api.bean.UGCContent.<init>(java.lang.String, com.transsion.ugcvideodetail.api.bean.UGCVideo, com.transsion.ugcvideodetail.api.bean.UGCCollection, com.transsion.ugcvideodetail.api.bean.UGCVerticalRank, com.transsion.ugcvideodetail.api.bean.UGCVideoHashTag, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
