package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bN\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bõ\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\f\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0014\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f\u0012\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001e\u0010\u001fJ\u000b\u0010V\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\\\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003J\t\u0010]\u001a\u00020\u000eHÆ\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000f\u0010`\u001a\b\u0012\u0004\u0012\u00020\u00120\fHÆ\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0014HÆ\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0017HÆ\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fHÆ\u0003J\u000b\u0010g\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010h\u001a\u0004\u0018\u00010\u001dHÆ\u0003Jû\u0001\u0010i\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\f2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00142\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\f2\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÆ\u0001J\u0006\u0010j\u001a\u00020\u000eJ\u0013\u0010k\u001a\u00020l2\b\u0010m\u001a\u0004\u0018\u00010nHÖ\u0003J\t\u0010o\u001a\u00020\u000eHÖ\u0001J\t\u0010p\u001a\u00020\u0003HÖ\u0001J\u0016\u0010q\u001a\u00020r2\u0006\u0010s\u001a\u00020t2\u0006\u0010u\u001a\u00020\u000eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010!\"\u0004\b%\u0010#R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010!\"\u0004\b'\u0010#R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010!\"\u0004\b1\u0010#R\"\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R\u001a\u0010\r\u001a\u00020\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b:\u0010!\"\u0004\b;\u0010#R\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010!\"\u0004\b=\u0010#R \u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00120\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u00103\"\u0004\b?\u00105R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0014X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bD\u0010!\"\u0004\bE\u0010#R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010G\"\u0004\bH\u0010IR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010!\"\u0004\bK\u0010#R\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010!\"\u0004\bM\u0010#R\"\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bN\u00103\"\u0004\bO\u00105R\u001c\u0010\u001b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bP\u0010!\"\u0004\bQ\u0010#R\u001c\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bR\u0010S\"\u0004\bT\u0010U¨\u0006v"}, d2 = {"Lcom/transsion/room/sub/bean/subscription/FeedItem;", "Landroid/os/Parcelable;", "ugcVideoId", "", "title", "description", "cover", "Lcom/transsion/room/sub/bean/subscription/CoverInfoFeed;", "creator", "Lcom/transsion/room/sub/bean/subscription/CreatorInfoFeed;", "category", "genres", "", "duration", "", "publishTime", "watchNum", "hashTags", "Lcom/transsion/room/sub/bean/subscription/HashTagFeed;", "interactiveInfo", "Lcom/transsion/room/sub/bean/subscription/InteractiveInfoFeed;", "subjectId", "belongToCollection", "Lcom/transsion/room/sub/bean/subscription/CollectionBelongInfoFeed;", "ops", "corner", "country", "releaseDate", "operatingInfo", "Lcom/transsion/room/sub/bean/subscription/OperatingInfoFeed;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/room/sub/bean/subscription/CoverInfoFeed;Lcom/transsion/room/sub/bean/subscription/CreatorInfoFeed;Ljava/lang/String;Ljava/util/List;ILjava/lang/String;Ljava/lang/String;Ljava/util/List;Lcom/transsion/room/sub/bean/subscription/InteractiveInfoFeed;Ljava/lang/String;Lcom/transsion/room/sub/bean/subscription/CollectionBelongInfoFeed;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Lcom/transsion/room/sub/bean/subscription/OperatingInfoFeed;)V", "getUgcVideoId", "()Ljava/lang/String;", "setUgcVideoId", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getDescription", "setDescription", "getCover", "()Lcom/transsion/room/sub/bean/subscription/CoverInfoFeed;", "setCover", "(Lcom/transsion/room/sub/bean/subscription/CoverInfoFeed;)V", "getCreator", "()Lcom/transsion/room/sub/bean/subscription/CreatorInfoFeed;", "setCreator", "(Lcom/transsion/room/sub/bean/subscription/CreatorInfoFeed;)V", "getCategory", "setCategory", "getGenres", "()Ljava/util/List;", "setGenres", "(Ljava/util/List;)V", "getDuration", "()I", "setDuration", "(I)V", "getPublishTime", "setPublishTime", "getWatchNum", "setWatchNum", "getHashTags", "setHashTags", "getInteractiveInfo", "()Lcom/transsion/room/sub/bean/subscription/InteractiveInfoFeed;", "setInteractiveInfo", "(Lcom/transsion/room/sub/bean/subscription/InteractiveInfoFeed;)V", "getSubjectId", "setSubjectId", "getBelongToCollection", "()Lcom/transsion/room/sub/bean/subscription/CollectionBelongInfoFeed;", "setBelongToCollection", "(Lcom/transsion/room/sub/bean/subscription/CollectionBelongInfoFeed;)V", "getOps", "setOps", "getCorner", "setCorner", "getCountry", "setCountry", "getReleaseDate", "setReleaseDate", "getOperatingInfo", "()Lcom/transsion/room/sub/bean/subscription/OperatingInfoFeed;", "setOperatingInfo", "(Lcom/transsion/room/sub/bean/subscription/OperatingInfoFeed;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class FeedItem implements Parcelable {
    public static final Parcelable.Creator<FeedItem> CREATOR = new a();
    private CollectionBelongInfoFeed belongToCollection;
    private String category;
    private String corner;
    private List<String> country;
    private CoverInfoFeed cover;
    private CreatorInfoFeed creator;
    private String description;
    private int duration;
    private List<String> genres;
    private List<HashTagFeed> hashTags;
    private InteractiveInfoFeed interactiveInfo;
    private OperatingInfoFeed operatingInfo;
    private String ops;
    private String publishTime;
    private String releaseDate;
    private String subjectId;
    private String title;
    private String ugcVideoId;
    private String watchNum;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final FeedItem createFromParcel(Parcel parcel) {
            CoverInfoFeed coverInfoFeed;
            CreatorInfoFeed creatorInfoFeed;
            InteractiveInfoFeed interactiveInfoFeed;
            CollectionBelongInfoFeed collectionBelongInfoFeed;
            Parcel parcel2 = parcel;
            Intrinsics.h(parcel2, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            OperatingInfoFeed operatingInfoFeed = null;
            if (parcel.readInt() == 0) {
                coverInfoFeed = null;
            } else {
                coverInfoFeed = CoverInfoFeed.CREATOR.createFromParcel(parcel2);
            }
            CoverInfoFeed coverInfoFeed2 = coverInfoFeed;
            if (parcel.readInt() == 0) {
                creatorInfoFeed = null;
            } else {
                creatorInfoFeed = CreatorInfoFeed.CREATOR.createFromParcel(parcel2);
            }
            CreatorInfoFeed creatorInfoFeed2 = creatorInfoFeed;
            String readString4 = parcel.readString();
            ArrayList<String> createStringArrayList = parcel.createStringArrayList();
            int readInt = parcel.readInt();
            String readString5 = parcel.readString();
            String readString6 = parcel.readString();
            int readInt2 = parcel.readInt();
            ArrayList arrayList = new ArrayList(readInt2);
            for (int i11 = 0; i11 != readInt2; i11++) {
                arrayList.add(HashTagFeed.CREATOR.createFromParcel(parcel2));
            }
            if (parcel.readInt() == 0) {
                interactiveInfoFeed = null;
            } else {
                interactiveInfoFeed = InteractiveInfoFeed.CREATOR.createFromParcel(parcel2);
            }
            InteractiveInfoFeed interactiveInfoFeed2 = interactiveInfoFeed;
            String readString7 = parcel.readString();
            if (parcel.readInt() == 0) {
                collectionBelongInfoFeed = null;
            } else {
                collectionBelongInfoFeed = CollectionBelongInfoFeed.CREATOR.createFromParcel(parcel2);
            }
            CollectionBelongInfoFeed collectionBelongInfoFeed2 = collectionBelongInfoFeed;
            String readString8 = parcel.readString();
            String readString9 = parcel.readString();
            ArrayList<String> createStringArrayList2 = parcel.createStringArrayList();
            String readString10 = parcel.readString();
            if (parcel.readInt() != 0) {
                operatingInfoFeed = OperatingInfoFeed.CREATOR.createFromParcel(parcel2);
            }
            return new FeedItem(readString, readString2, readString3, coverInfoFeed2, creatorInfoFeed2, readString4, createStringArrayList, readInt, readString5, readString6, arrayList, interactiveInfoFeed2, readString7, collectionBelongInfoFeed2, readString8, readString9, createStringArrayList2, readString10, operatingInfoFeed);
        }

        /* renamed from: b */
        public final FeedItem[] newArray(int i11) {
            return new FeedItem[i11];
        }
    }

    public FeedItem(String str, String str2, String str3, CoverInfoFeed coverInfoFeed, CreatorInfoFeed creatorInfoFeed, String str4, List<String> list, int i11, String str5, String str6, List<HashTagFeed> list2, InteractiveInfoFeed interactiveInfoFeed, String str7, CollectionBelongInfoFeed collectionBelongInfoFeed, String str8, String str9, List<String> list3, String str10, OperatingInfoFeed operatingInfoFeed) {
        Intrinsics.h(list2, "hashTags");
        this.ugcVideoId = str;
        this.title = str2;
        this.description = str3;
        this.cover = coverInfoFeed;
        this.creator = creatorInfoFeed;
        this.category = str4;
        this.genres = list;
        this.duration = i11;
        this.publishTime = str5;
        this.watchNum = str6;
        this.hashTags = list2;
        this.interactiveInfo = interactiveInfoFeed;
        this.subjectId = str7;
        this.belongToCollection = collectionBelongInfoFeed;
        this.ops = str8;
        this.corner = str9;
        this.country = list3;
        this.releaseDate = str10;
        this.operatingInfo = operatingInfoFeed;
    }

    public static /* synthetic */ FeedItem copy$default(FeedItem feedItem, String str, String str2, String str3, CoverInfoFeed coverInfoFeed, CreatorInfoFeed creatorInfoFeed, String str4, List list, int i11, String str5, String str6, List list2, InteractiveInfoFeed interactiveInfoFeed, String str7, CollectionBelongInfoFeed collectionBelongInfoFeed, String str8, String str9, List list3, String str10, OperatingInfoFeed operatingInfoFeed, int i12, Object obj) {
        FeedItem feedItem2 = feedItem;
        int i13 = i12;
        return feedItem.copy((i13 & 1) != 0 ? feedItem2.ugcVideoId : str, (i13 & 2) != 0 ? feedItem2.title : str2, (i13 & 4) != 0 ? feedItem2.description : str3, (i13 & 8) != 0 ? feedItem2.cover : coverInfoFeed, (i13 & 16) != 0 ? feedItem2.creator : creatorInfoFeed, (i13 & 32) != 0 ? feedItem2.category : str4, (i13 & 64) != 0 ? feedItem2.genres : list, (i13 & 128) != 0 ? feedItem2.duration : i11, (i13 & 256) != 0 ? feedItem2.publishTime : str5, (i13 & 512) != 0 ? feedItem2.watchNum : str6, (i13 & 1024) != 0 ? feedItem2.hashTags : list2, (i13 & 2048) != 0 ? feedItem2.interactiveInfo : interactiveInfoFeed, (i13 & 4096) != 0 ? feedItem2.subjectId : str7, (i13 & 8192) != 0 ? feedItem2.belongToCollection : collectionBelongInfoFeed, (i13 & 16384) != 0 ? feedItem2.ops : str8, (i13 & 32768) != 0 ? feedItem2.corner : str9, (i13 & 65536) != 0 ? feedItem2.country : list3, (i13 & 131072) != 0 ? feedItem2.releaseDate : str10, (i13 & 262144) != 0 ? feedItem2.operatingInfo : operatingInfoFeed);
    }

    public final String component1() {
        return this.ugcVideoId;
    }

    public final String component10() {
        return this.watchNum;
    }

    public final List<HashTagFeed> component11() {
        return this.hashTags;
    }

    public final InteractiveInfoFeed component12() {
        return this.interactiveInfo;
    }

    public final String component13() {
        return this.subjectId;
    }

    public final CollectionBelongInfoFeed component14() {
        return this.belongToCollection;
    }

    public final String component15() {
        return this.ops;
    }

    public final String component16() {
        return this.corner;
    }

    public final List<String> component17() {
        return this.country;
    }

    public final String component18() {
        return this.releaseDate;
    }

    public final OperatingInfoFeed component19() {
        return this.operatingInfo;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.description;
    }

    public final CoverInfoFeed component4() {
        return this.cover;
    }

    public final CreatorInfoFeed component5() {
        return this.creator;
    }

    public final String component6() {
        return this.category;
    }

    public final List<String> component7() {
        return this.genres;
    }

    public final int component8() {
        return this.duration;
    }

    public final String component9() {
        return this.publishTime;
    }

    public final FeedItem copy(String str, String str2, String str3, CoverInfoFeed coverInfoFeed, CreatorInfoFeed creatorInfoFeed, String str4, List<String> list, int i11, String str5, String str6, List<HashTagFeed> list2, InteractiveInfoFeed interactiveInfoFeed, String str7, CollectionBelongInfoFeed collectionBelongInfoFeed, String str8, String str9, List<String> list3, String str10, OperatingInfoFeed operatingInfoFeed) {
        String str11 = str;
        Intrinsics.h(list2, "hashTags");
        return new FeedItem(str, str2, str3, coverInfoFeed, creatorInfoFeed, str4, list, i11, str5, str6, list2, interactiveInfoFeed, str7, collectionBelongInfoFeed, str8, str9, list3, str10, operatingInfoFeed);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FeedItem)) {
            return false;
        }
        FeedItem feedItem = (FeedItem) obj;
        if (Intrinsics.c(this.ugcVideoId, feedItem.ugcVideoId) && Intrinsics.c(this.title, feedItem.title) && Intrinsics.c(this.description, feedItem.description) && Intrinsics.c(this.cover, feedItem.cover) && Intrinsics.c(this.creator, feedItem.creator) && Intrinsics.c(this.category, feedItem.category) && Intrinsics.c(this.genres, feedItem.genres) && this.duration == feedItem.duration && Intrinsics.c(this.publishTime, feedItem.publishTime) && Intrinsics.c(this.watchNum, feedItem.watchNum) && Intrinsics.c(this.hashTags, feedItem.hashTags) && Intrinsics.c(this.interactiveInfo, feedItem.interactiveInfo) && Intrinsics.c(this.subjectId, feedItem.subjectId) && Intrinsics.c(this.belongToCollection, feedItem.belongToCollection) && Intrinsics.c(this.ops, feedItem.ops) && Intrinsics.c(this.corner, feedItem.corner) && Intrinsics.c(this.country, feedItem.country) && Intrinsics.c(this.releaseDate, feedItem.releaseDate) && Intrinsics.c(this.operatingInfo, feedItem.operatingInfo)) {
            return true;
        }
        return false;
    }

    public final CollectionBelongInfoFeed getBelongToCollection() {
        return this.belongToCollection;
    }

    public final String getCategory() {
        return this.category;
    }

    public final String getCorner() {
        return this.corner;
    }

    public final List<String> getCountry() {
        return this.country;
    }

    public final CoverInfoFeed getCover() {
        return this.cover;
    }

    public final CreatorInfoFeed getCreator() {
        return this.creator;
    }

    public final String getDescription() {
        return this.description;
    }

    public final int getDuration() {
        return this.duration;
    }

    public final List<String> getGenres() {
        return this.genres;
    }

    public final List<HashTagFeed> getHashTags() {
        return this.hashTags;
    }

    public final InteractiveInfoFeed getInteractiveInfo() {
        return this.interactiveInfo;
    }

    public final OperatingInfoFeed getOperatingInfo() {
        return this.operatingInfo;
    }

    public final String getOps() {
        return this.ops;
    }

    public final String getPublishTime() {
        return this.publishTime;
    }

    public final String getReleaseDate() {
        return this.releaseDate;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUgcVideoId() {
        return this.ugcVideoId;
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
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        String str = this.ugcVideoId;
        int i27 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i28 = i11 * 31;
        String str2 = this.title;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i29 = (i28 + i12) * 31;
        String str3 = this.description;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i30 = (i29 + i13) * 31;
        CoverInfoFeed coverInfoFeed = this.cover;
        if (coverInfoFeed == null) {
            i14 = 0;
        } else {
            i14 = coverInfoFeed.hashCode();
        }
        int i31 = (i30 + i14) * 31;
        CreatorInfoFeed creatorInfoFeed = this.creator;
        if (creatorInfoFeed == null) {
            i15 = 0;
        } else {
            i15 = creatorInfoFeed.hashCode();
        }
        int i32 = (i31 + i15) * 31;
        String str4 = this.category;
        if (str4 == null) {
            i16 = 0;
        } else {
            i16 = str4.hashCode();
        }
        int i33 = (i32 + i16) * 31;
        List<String> list = this.genres;
        if (list == null) {
            i17 = 0;
        } else {
            i17 = list.hashCode();
        }
        int i34 = (((i33 + i17) * 31) + this.duration) * 31;
        String str5 = this.publishTime;
        if (str5 == null) {
            i18 = 0;
        } else {
            i18 = str5.hashCode();
        }
        int i35 = (i34 + i18) * 31;
        String str6 = this.watchNum;
        if (str6 == null) {
            i19 = 0;
        } else {
            i19 = str6.hashCode();
        }
        int hashCode = (((i35 + i19) * 31) + this.hashTags.hashCode()) * 31;
        InteractiveInfoFeed interactiveInfoFeed = this.interactiveInfo;
        if (interactiveInfoFeed == null) {
            i20 = 0;
        } else {
            i20 = interactiveInfoFeed.hashCode();
        }
        int i36 = (hashCode + i20) * 31;
        String str7 = this.subjectId;
        if (str7 == null) {
            i21 = 0;
        } else {
            i21 = str7.hashCode();
        }
        int i37 = (i36 + i21) * 31;
        CollectionBelongInfoFeed collectionBelongInfoFeed = this.belongToCollection;
        if (collectionBelongInfoFeed == null) {
            i22 = 0;
        } else {
            i22 = collectionBelongInfoFeed.hashCode();
        }
        int i38 = (i37 + i22) * 31;
        String str8 = this.ops;
        if (str8 == null) {
            i23 = 0;
        } else {
            i23 = str8.hashCode();
        }
        int i39 = (i38 + i23) * 31;
        String str9 = this.corner;
        if (str9 == null) {
            i24 = 0;
        } else {
            i24 = str9.hashCode();
        }
        int i40 = (i39 + i24) * 31;
        List<String> list2 = this.country;
        if (list2 == null) {
            i25 = 0;
        } else {
            i25 = list2.hashCode();
        }
        int i41 = (i40 + i25) * 31;
        String str10 = this.releaseDate;
        if (str10 == null) {
            i26 = 0;
        } else {
            i26 = str10.hashCode();
        }
        int i42 = (i41 + i26) * 31;
        OperatingInfoFeed operatingInfoFeed = this.operatingInfo;
        if (operatingInfoFeed != null) {
            i27 = operatingInfoFeed.hashCode();
        }
        return i42 + i27;
    }

    public final void setBelongToCollection(CollectionBelongInfoFeed collectionBelongInfoFeed) {
        this.belongToCollection = collectionBelongInfoFeed;
    }

    public final void setCategory(String str) {
        this.category = str;
    }

    public final void setCorner(String str) {
        this.corner = str;
    }

    public final void setCountry(List<String> list) {
        this.country = list;
    }

    public final void setCover(CoverInfoFeed coverInfoFeed) {
        this.cover = coverInfoFeed;
    }

    public final void setCreator(CreatorInfoFeed creatorInfoFeed) {
        this.creator = creatorInfoFeed;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setDuration(int i11) {
        this.duration = i11;
    }

    public final void setGenres(List<String> list) {
        this.genres = list;
    }

    public final void setHashTags(List<HashTagFeed> list) {
        Intrinsics.h(list, "<set-?>");
        this.hashTags = list;
    }

    public final void setInteractiveInfo(InteractiveInfoFeed interactiveInfoFeed) {
        this.interactiveInfo = interactiveInfoFeed;
    }

    public final void setOperatingInfo(OperatingInfoFeed operatingInfoFeed) {
        this.operatingInfo = operatingInfoFeed;
    }

    public final void setOps(String str) {
        this.ops = str;
    }

    public final void setPublishTime(String str) {
        this.publishTime = str;
    }

    public final void setReleaseDate(String str) {
        this.releaseDate = str;
    }

    public final void setSubjectId(String str) {
        this.subjectId = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUgcVideoId(String str) {
        this.ugcVideoId = str;
    }

    public final void setWatchNum(String str) {
        this.watchNum = str;
    }

    public String toString() {
        String str = this.ugcVideoId;
        String str2 = this.title;
        String str3 = this.description;
        CoverInfoFeed coverInfoFeed = this.cover;
        CreatorInfoFeed creatorInfoFeed = this.creator;
        String str4 = this.category;
        List<String> list = this.genres;
        int i11 = this.duration;
        String str5 = this.publishTime;
        String str6 = this.watchNum;
        List<HashTagFeed> list2 = this.hashTags;
        InteractiveInfoFeed interactiveInfoFeed = this.interactiveInfo;
        String str7 = this.subjectId;
        CollectionBelongInfoFeed collectionBelongInfoFeed = this.belongToCollection;
        String str8 = this.ops;
        String str9 = this.corner;
        List<String> list3 = this.country;
        String str10 = this.releaseDate;
        OperatingInfoFeed operatingInfoFeed = this.operatingInfo;
        return "FeedItem(ugcVideoId=" + str + ", title=" + str2 + ", description=" + str3 + ", cover=" + coverInfoFeed + ", creator=" + creatorInfoFeed + ", category=" + str4 + ", genres=" + list + ", duration=" + i11 + ", publishTime=" + str5 + ", watchNum=" + str6 + ", hashTags=" + list2 + ", interactiveInfo=" + interactiveInfoFeed + ", subjectId=" + str7 + ", belongToCollection=" + collectionBelongInfoFeed + ", ops=" + str8 + ", corner=" + str9 + ", country=" + list3 + ", releaseDate=" + str10 + ", operatingInfo=" + operatingInfoFeed + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.ugcVideoId);
        parcel.writeString(this.title);
        parcel.writeString(this.description);
        CoverInfoFeed coverInfoFeed = this.cover;
        if (coverInfoFeed == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            coverInfoFeed.writeToParcel(parcel, i11);
        }
        CreatorInfoFeed creatorInfoFeed = this.creator;
        if (creatorInfoFeed == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            creatorInfoFeed.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.category);
        parcel.writeStringList(this.genres);
        parcel.writeInt(this.duration);
        parcel.writeString(this.publishTime);
        parcel.writeString(this.watchNum);
        List<HashTagFeed> list = this.hashTags;
        parcel.writeInt(list.size());
        for (HashTagFeed writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i11);
        }
        InteractiveInfoFeed interactiveInfoFeed = this.interactiveInfo;
        if (interactiveInfoFeed == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            interactiveInfoFeed.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.subjectId);
        CollectionBelongInfoFeed collectionBelongInfoFeed = this.belongToCollection;
        if (collectionBelongInfoFeed == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            collectionBelongInfoFeed.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.ops);
        parcel.writeString(this.corner);
        parcel.writeStringList(this.country);
        parcel.writeString(this.releaseDate);
        OperatingInfoFeed operatingInfoFeed = this.operatingInfo;
        if (operatingInfoFeed == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        operatingInfoFeed.writeToParcel(parcel, i11);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ FeedItem(java.lang.String r24, java.lang.String r25, java.lang.String r26, com.transsion.room.sub.bean.subscription.CoverInfoFeed r27, com.transsion.room.sub.bean.subscription.CreatorInfoFeed r28, java.lang.String r29, java.util.List r30, int r31, java.lang.String r32, java.lang.String r33, java.util.List r34, com.transsion.room.sub.bean.subscription.InteractiveInfoFeed r35, java.lang.String r36, com.transsion.room.sub.bean.subscription.CollectionBelongInfoFeed r37, java.lang.String r38, java.lang.String r39, java.util.List r40, java.lang.String r41, com.transsion.room.sub.bean.subscription.OperatingInfoFeed r42, int r43, kotlin.jvm.internal.DefaultConstructorMarker r44) {
        /*
            r23 = this;
            r0 = r43
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r4 = r2
            goto L_0x000b
        L_0x0009:
            r4 = r24
        L_0x000b:
            r1 = r0 & 2
            if (r1 == 0) goto L_0x0011
            r5 = r2
            goto L_0x0013
        L_0x0011:
            r5 = r25
        L_0x0013:
            r1 = r0 & 4
            if (r1 == 0) goto L_0x0019
            r6 = r2
            goto L_0x001b
        L_0x0019:
            r6 = r26
        L_0x001b:
            r1 = r0 & 8
            if (r1 == 0) goto L_0x0021
            r7 = r2
            goto L_0x0023
        L_0x0021:
            r7 = r27
        L_0x0023:
            r1 = r0 & 16
            if (r1 == 0) goto L_0x0029
            r8 = r2
            goto L_0x002b
        L_0x0029:
            r8 = r28
        L_0x002b:
            r1 = r0 & 32
            if (r1 == 0) goto L_0x0031
            r9 = r2
            goto L_0x0033
        L_0x0031:
            r9 = r29
        L_0x0033:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L_0x003a
            r1 = 0
            r11 = r1
            goto L_0x003c
        L_0x003a:
            r11 = r31
        L_0x003c:
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L_0x0042
            r12 = r2
            goto L_0x0044
        L_0x0042:
            r12 = r32
        L_0x0044:
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L_0x004a
            r13 = r2
            goto L_0x004c
        L_0x004a:
            r13 = r33
        L_0x004c:
            r1 = r0 & 2048(0x800, float:2.87E-42)
            if (r1 == 0) goto L_0x0052
            r15 = r2
            goto L_0x0054
        L_0x0052:
            r15 = r35
        L_0x0054:
            r1 = r0 & 4096(0x1000, float:5.74E-42)
            if (r1 == 0) goto L_0x005b
            r16 = r2
            goto L_0x005d
        L_0x005b:
            r16 = r36
        L_0x005d:
            r1 = r0 & 8192(0x2000, float:1.148E-41)
            if (r1 == 0) goto L_0x0064
            r17 = r2
            goto L_0x0066
        L_0x0064:
            r17 = r37
        L_0x0066:
            r1 = r0 & 16384(0x4000, float:2.2959E-41)
            if (r1 == 0) goto L_0x006d
            r18 = r2
            goto L_0x006f
        L_0x006d:
            r18 = r38
        L_0x006f:
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0078
            r19 = r2
            goto L_0x007a
        L_0x0078:
            r19 = r39
        L_0x007a:
            r1 = 65536(0x10000, float:9.1835E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x0082
            r20 = r2
            goto L_0x0084
        L_0x0082:
            r20 = r40
        L_0x0084:
            r1 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r0
            if (r1 == 0) goto L_0x008c
            r21 = r2
            goto L_0x008e
        L_0x008c:
            r21 = r41
        L_0x008e:
            r1 = 262144(0x40000, float:3.67342E-40)
            r0 = r0 & r1
            if (r0 == 0) goto L_0x0096
            r22 = r2
            goto L_0x0098
        L_0x0096:
            r22 = r42
        L_0x0098:
            r3 = r23
            r10 = r30
            r14 = r34
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.room.sub.bean.subscription.FeedItem.<init>(java.lang.String, java.lang.String, java.lang.String, com.transsion.room.sub.bean.subscription.CoverInfoFeed, com.transsion.room.sub.bean.subscription.CreatorInfoFeed, java.lang.String, java.util.List, int, java.lang.String, java.lang.String, java.util.List, com.transsion.room.sub.bean.subscription.InteractiveInfoFeed, java.lang.String, com.transsion.room.sub.bean.subscription.CollectionBelongInfoFeed, java.lang.String, java.lang.String, java.util.List, java.lang.String, com.transsion.room.sub.bean.subscription.OperatingInfoFeed, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
