package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\f\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u000b\u00105\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010;\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003J\t\u0010<\u001a\u00020\u000eHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010>\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\fHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0001\u0010@\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010A\u001a\u00020\u000eJ\u0013\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010EHÖ\u0003J\t\u0010F\u001a\u00020\u000eHÖ\u0001J\t\u0010G\u001a\u00020\u0003HÖ\u0001J\u0016\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020K2\u0006\u0010L\u001a\u00020\u000eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u0016\"\u0004\b\u001c\u0010\u0018R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b%\u0010\u0016\"\u0004\b&\u0010\u0018R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0016\"\u0004\b0\u0010\u0018R\"\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010(\"\u0004\b2\u0010*R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0016\"\u0004\b4\u0010\u0018¨\u0006M"}, d2 = {"Lcom/transsion/room/sub/bean/subscription/CollectionItemTrending;", "Landroid/os/Parcelable;", "collectionId", "", "title", "description", "cover", "Lcom/transsion/room/sub/bean/subscription/CoverTrending;", "creator", "Lcom/transsion/room/sub/bean/subscription/CreatorTrending;", "category", "genres", "", "videoNum", "", "watchNum", "videos", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "ops", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/room/sub/bean/subscription/CoverTrending;Lcom/transsion/room/sub/bean/subscription/CreatorTrending;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getCollectionId", "()Ljava/lang/String;", "setCollectionId", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getDescription", "setDescription", "getCover", "()Lcom/transsion/room/sub/bean/subscription/CoverTrending;", "setCover", "(Lcom/transsion/room/sub/bean/subscription/CoverTrending;)V", "getCreator", "()Lcom/transsion/room/sub/bean/subscription/CreatorTrending;", "setCreator", "(Lcom/transsion/room/sub/bean/subscription/CreatorTrending;)V", "getCategory", "setCategory", "getGenres", "()Ljava/util/List;", "setGenres", "(Ljava/util/List;)V", "getVideoNum", "()I", "setVideoNum", "(I)V", "getWatchNum", "setWatchNum", "getVideos", "setVideos", "getOps", "setOps", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class CollectionItemTrending implements Parcelable {
    public static final Parcelable.Creator<CollectionItemTrending> CREATOR = new a();
    private String category;
    private String collectionId;
    private CoverTrending cover;
    private CreatorTrending creator;
    private String description;
    private List<String> genres;
    private String ops;
    private String title;
    private int videoNum;
    private List<UGCVideo> videos;
    private String watchNum;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final CollectionItemTrending createFromParcel(Parcel parcel) {
            CoverTrending coverTrending;
            CreatorTrending creatorTrending;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            ArrayList arrayList = null;
            if (parcel.readInt() == 0) {
                coverTrending = null;
            } else {
                coverTrending = CoverTrending.CREATOR.createFromParcel(parcel);
            }
            CoverTrending coverTrending2 = coverTrending;
            if (parcel.readInt() == 0) {
                creatorTrending = null;
            } else {
                creatorTrending = CreatorTrending.CREATOR.createFromParcel(parcel);
            }
            CreatorTrending creatorTrending2 = creatorTrending;
            String readString4 = parcel.readString();
            ArrayList<String> createStringArrayList = parcel.createStringArrayList();
            int readInt = parcel.readInt();
            String readString5 = parcel.readString();
            if (parcel.readInt() != 0) {
                int readInt2 = parcel.readInt();
                arrayList = new ArrayList(readInt2);
                for (int i11 = 0; i11 != readInt2; i11++) {
                    arrayList.add(parcel.readSerializable());
                }
            }
            return new CollectionItemTrending(readString, readString2, readString3, coverTrending2, creatorTrending2, readString4, createStringArrayList, readInt, readString5, arrayList, parcel.readString());
        }

        /* renamed from: b */
        public final CollectionItemTrending[] newArray(int i11) {
            return new CollectionItemTrending[i11];
        }
    }

    public CollectionItemTrending(String str, String str2, String str3, CoverTrending coverTrending, CreatorTrending creatorTrending, String str4, List<String> list, int i11, String str5, List<UGCVideo> list2, String str6) {
        this.collectionId = str;
        this.title = str2;
        this.description = str3;
        this.cover = coverTrending;
        this.creator = creatorTrending;
        this.category = str4;
        this.genres = list;
        this.videoNum = i11;
        this.watchNum = str5;
        this.videos = list2;
        this.ops = str6;
    }

    public static /* synthetic */ CollectionItemTrending copy$default(CollectionItemTrending collectionItemTrending, String str, String str2, String str3, CoverTrending coverTrending, CreatorTrending creatorTrending, String str4, List list, int i11, String str5, List list2, String str6, int i12, Object obj) {
        String str7;
        String str8;
        String str9;
        CoverTrending coverTrending2;
        CreatorTrending creatorTrending2;
        String str10;
        List list3;
        int i13;
        String str11;
        List list4;
        String str12;
        CollectionItemTrending collectionItemTrending2 = collectionItemTrending;
        int i14 = i12;
        if ((i14 & 1) != 0) {
            str7 = collectionItemTrending2.collectionId;
        } else {
            str7 = str;
        }
        if ((i14 & 2) != 0) {
            str8 = collectionItemTrending2.title;
        } else {
            str8 = str2;
        }
        if ((i14 & 4) != 0) {
            str9 = collectionItemTrending2.description;
        } else {
            str9 = str3;
        }
        if ((i14 & 8) != 0) {
            coverTrending2 = collectionItemTrending2.cover;
        } else {
            coverTrending2 = coverTrending;
        }
        if ((i14 & 16) != 0) {
            creatorTrending2 = collectionItemTrending2.creator;
        } else {
            creatorTrending2 = creatorTrending;
        }
        if ((i14 & 32) != 0) {
            str10 = collectionItemTrending2.category;
        } else {
            str10 = str4;
        }
        if ((i14 & 64) != 0) {
            list3 = collectionItemTrending2.genres;
        } else {
            list3 = list;
        }
        if ((i14 & 128) != 0) {
            i13 = collectionItemTrending2.videoNum;
        } else {
            i13 = i11;
        }
        if ((i14 & 256) != 0) {
            str11 = collectionItemTrending2.watchNum;
        } else {
            str11 = str5;
        }
        if ((i14 & 512) != 0) {
            list4 = collectionItemTrending2.videos;
        } else {
            list4 = list2;
        }
        if ((i14 & 1024) != 0) {
            str12 = collectionItemTrending2.ops;
        } else {
            str12 = str6;
        }
        return collectionItemTrending.copy(str7, str8, str9, coverTrending2, creatorTrending2, str10, list3, i13, str11, list4, str12);
    }

    public final String component1() {
        return this.collectionId;
    }

    public final List<UGCVideo> component10() {
        return this.videos;
    }

    public final String component11() {
        return this.ops;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.description;
    }

    public final CoverTrending component4() {
        return this.cover;
    }

    public final CreatorTrending component5() {
        return this.creator;
    }

    public final String component6() {
        return this.category;
    }

    public final List<String> component7() {
        return this.genres;
    }

    public final int component8() {
        return this.videoNum;
    }

    public final String component9() {
        return this.watchNum;
    }

    public final CollectionItemTrending copy(String str, String str2, String str3, CoverTrending coverTrending, CreatorTrending creatorTrending, String str4, List<String> list, int i11, String str5, List<UGCVideo> list2, String str6) {
        return new CollectionItemTrending(str, str2, str3, coverTrending, creatorTrending, str4, list, i11, str5, list2, str6);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CollectionItemTrending)) {
            return false;
        }
        CollectionItemTrending collectionItemTrending = (CollectionItemTrending) obj;
        if (Intrinsics.c(this.collectionId, collectionItemTrending.collectionId) && Intrinsics.c(this.title, collectionItemTrending.title) && Intrinsics.c(this.description, collectionItemTrending.description) && Intrinsics.c(this.cover, collectionItemTrending.cover) && Intrinsics.c(this.creator, collectionItemTrending.creator) && Intrinsics.c(this.category, collectionItemTrending.category) && Intrinsics.c(this.genres, collectionItemTrending.genres) && this.videoNum == collectionItemTrending.videoNum && Intrinsics.c(this.watchNum, collectionItemTrending.watchNum) && Intrinsics.c(this.videos, collectionItemTrending.videos) && Intrinsics.c(this.ops, collectionItemTrending.ops)) {
            return true;
        }
        return false;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getCollectionId() {
        return this.collectionId;
    }

    public final CoverTrending getCover() {
        return this.cover;
    }

    public final CreatorTrending getCreator() {
        return this.creator;
    }

    public final String getDescription() {
        return this.description;
    }

    public final List<String> getGenres() {
        return this.genres;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getVideoNum() {
        return this.videoNum;
    }

    public final List<UGCVideo> getVideos() {
        return this.videos;
    }

    public final String getWatchNum() {
        return this.watchNum;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        String str = this.collectionId;
        int i20 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i21 = i11 * 31;
        String str2 = this.title;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i22 = (i21 + i12) * 31;
        String str3 = this.description;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i23 = (i22 + i13) * 31;
        CoverTrending coverTrending = this.cover;
        if (coverTrending == null) {
            i14 = 0;
        } else {
            i14 = coverTrending.hashCode();
        }
        int i24 = (i23 + i14) * 31;
        CreatorTrending creatorTrending = this.creator;
        if (creatorTrending == null) {
            i15 = 0;
        } else {
            i15 = creatorTrending.hashCode();
        }
        int i25 = (i24 + i15) * 31;
        String str4 = this.category;
        if (str4 == null) {
            i16 = 0;
        } else {
            i16 = str4.hashCode();
        }
        int i26 = (i25 + i16) * 31;
        List<String> list = this.genres;
        if (list == null) {
            i17 = 0;
        } else {
            i17 = list.hashCode();
        }
        int i27 = (((i26 + i17) * 31) + this.videoNum) * 31;
        String str5 = this.watchNum;
        if (str5 == null) {
            i18 = 0;
        } else {
            i18 = str5.hashCode();
        }
        int i28 = (i27 + i18) * 31;
        List<UGCVideo> list2 = this.videos;
        if (list2 == null) {
            i19 = 0;
        } else {
            i19 = list2.hashCode();
        }
        int i29 = (i28 + i19) * 31;
        String str6 = this.ops;
        if (str6 != null) {
            i20 = str6.hashCode();
        }
        return i29 + i20;
    }

    public final void setCategory(String str) {
        this.category = str;
    }

    public final void setCollectionId(String str) {
        this.collectionId = str;
    }

    public final void setCover(CoverTrending coverTrending) {
        this.cover = coverTrending;
    }

    public final void setCreator(CreatorTrending creatorTrending) {
        this.creator = creatorTrending;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setGenres(List<String> list) {
        this.genres = list;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setVideoNum(int i11) {
        this.videoNum = i11;
    }

    public final void setVideos(List<UGCVideo> list) {
        this.videos = list;
    }

    public final void setWatchNum(String str) {
        this.watchNum = str;
    }

    public String toString() {
        String str = this.collectionId;
        String str2 = this.title;
        String str3 = this.description;
        CoverTrending coverTrending = this.cover;
        CreatorTrending creatorTrending = this.creator;
        String str4 = this.category;
        List<String> list = this.genres;
        int i11 = this.videoNum;
        String str5 = this.watchNum;
        List<UGCVideo> list2 = this.videos;
        String str6 = this.ops;
        return "CollectionItemTrending(collectionId=" + str + ", title=" + str2 + ", description=" + str3 + ", cover=" + coverTrending + ", creator=" + creatorTrending + ", category=" + str4 + ", genres=" + list + ", videoNum=" + i11 + ", watchNum=" + str5 + ", videos=" + list2 + ", ops=" + str6 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.collectionId);
        parcel.writeString(this.title);
        parcel.writeString(this.description);
        CoverTrending coverTrending = this.cover;
        if (coverTrending == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            coverTrending.writeToParcel(parcel, i11);
        }
        CreatorTrending creatorTrending = this.creator;
        if (creatorTrending == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            creatorTrending.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.category);
        parcel.writeStringList(this.genres);
        parcel.writeInt(this.videoNum);
        parcel.writeString(this.watchNum);
        List<UGCVideo> list = this.videos;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (UGCVideo writeSerializable : list) {
                parcel.writeSerializable(writeSerializable);
            }
        }
        parcel.writeString(this.ops);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ CollectionItemTrending(java.lang.String r16, java.lang.String r17, java.lang.String r18, com.transsion.room.sub.bean.subscription.CoverTrending r19, com.transsion.room.sub.bean.subscription.CreatorTrending r20, java.lang.String r21, java.util.List r22, int r23, java.lang.String r24, java.util.List r25, java.lang.String r26, int r27, kotlin.jvm.internal.DefaultConstructorMarker r28) {
        /*
            r15 = this;
            r0 = r27
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r4 = r2
            goto L_0x000b
        L_0x0009:
            r4 = r16
        L_0x000b:
            r1 = r0 & 2
            if (r1 == 0) goto L_0x0011
            r5 = r2
            goto L_0x0013
        L_0x0011:
            r5 = r17
        L_0x0013:
            r1 = r0 & 4
            if (r1 == 0) goto L_0x0019
            r6 = r2
            goto L_0x001b
        L_0x0019:
            r6 = r18
        L_0x001b:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x0021
            r7 = r2
            goto L_0x0023
        L_0x0021:
            r7 = r19
        L_0x0023:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x0029
            r8 = r2
            goto L_0x002b
        L_0x0029:
            r8 = r20
        L_0x002b:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0031
            r9 = r2
            goto L_0x0033
        L_0x0031:
            r9 = r21
        L_0x0033:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L_0x003a
            r1 = 0
            r11 = r1
            goto L_0x003c
        L_0x003a:
            r11 = r23
        L_0x003c:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0042
            r12 = r2
            goto L_0x0044
        L_0x0042:
            r12 = r24
        L_0x0044:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L_0x004a
            r14 = r2
            goto L_0x004c
        L_0x004a:
            r14 = r26
        L_0x004c:
            r3 = r15
            r10 = r22
            r13 = r25
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.sub.bean.subscription.CollectionItemTrending.<init>(java.lang.String, java.lang.String, java.lang.String, com.transsion.room.sub.bean.subscription.CoverTrending, com.transsion.room.sub.bean.subscription.CreatorTrending, java.lang.String, java.util.List, int, java.lang.String, java.util.List, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
