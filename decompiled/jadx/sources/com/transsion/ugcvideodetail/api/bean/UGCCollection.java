package com.transsion.ugcvideodetail.api.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.transsion.moviedetailapi.bean.Cover;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.apache.tools.zip.UnixStat;

@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b6\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B£\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u000b\u00109\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010@\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\rHÆ\u0003J\u0010\u0010A\u001a\u0004\u0018\u00010\u000fHÆ\u0003¢\u0006\u0002\u0010/J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010C\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\rHÆ\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003HÆ\u0003Jª\u0001\u0010E\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r2\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010FJ\u0006\u0010G\u001a\u00020\u000fJ\u0013\u0010H\u001a\u00020I2\b\u0010J\u001a\u0004\u0018\u00010KHÖ\u0003J\t\u0010L\u001a\u00020\u000fHÖ\u0001J\t\u0010M\u001a\u00020\u0003HÖ\u0001J\u0016\u0010N\u001a\u00020O2\u0006\u0010P\u001a\u00020Q2\u0006\u0010R\u001a\u00020\u000fR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0017\"\u0004\b\u001b\u0010\u0019R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0017\"\u0004\b\u001d\u0010\u0019R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R \u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001f\"\u0004\b#\u0010!R \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R \u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010\u0019R&\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\"\u0010\u000e\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u00102\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R \u0010\u0010\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010\u0017\"\u0004\b4\u0010\u0019R&\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0012\u0018\u00010\r8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010+\"\u0004\b6\u0010-R \u0010\u0013\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0017\"\u0004\b8\u0010\u0019¨\u0006S"}, d2 = {"Lcom/transsion/ugcvideodetail/api/bean/UGCCollection;", "Landroid/os/Parcelable;", "collectionId", "", "title", "description", "cover", "Lcom/transsion/moviedetailapi/bean/Cover;", "coverVerticel", "creator", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideoCreator;", "category", "genres", "", "videoNum", "", "watchNum", "videos", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "ops", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/Cover;Lcom/transsion/moviedetailapi/bean/Cover;Lcom/transsion/ugcvideodetail/api/bean/UGCVideoCreator;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getCollectionId", "()Ljava/lang/String;", "setCollectionId", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getDescription", "setDescription", "getCover", "()Lcom/transsion/moviedetailapi/bean/Cover;", "setCover", "(Lcom/transsion/moviedetailapi/bean/Cover;)V", "getCoverVerticel", "setCoverVerticel", "getCreator", "()Lcom/transsion/ugcvideodetail/api/bean/UGCVideoCreator;", "setCreator", "(Lcom/transsion/ugcvideodetail/api/bean/UGCVideoCreator;)V", "getCategory", "setCategory", "getGenres", "()Ljava/util/List;", "setGenres", "(Ljava/util/List;)V", "getVideoNum", "()Ljava/lang/Integer;", "setVideoNum", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getWatchNum", "setWatchNum", "getVideos", "setVideos", "getOps", "setOps", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/Cover;Lcom/transsion/moviedetailapi/bean/Cover;Lcom/transsion/ugcvideodetail/api/bean/UGCVideoCreator;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/transsion/ugcvideodetail/api/bean/UGCCollection;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "UGCVideoDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UGCCollection implements Parcelable {
    public static final Parcelable.Creator<UGCCollection> CREATOR = new a();
    @SerializedName("category")
    private String category;
    @SerializedName("collectionId")
    private String collectionId;
    @SerializedName("cover")
    private Cover cover;
    @SerializedName("coverVerticel")
    private Cover coverVerticel;
    @SerializedName("creator")
    private UGCVideoCreator creator;
    @SerializedName("description")
    private String description;
    @SerializedName("genres")
    private List<String> genres;
    @SerializedName("ops")
    private String ops;
    @SerializedName("title")
    private String title;
    @SerializedName("videoNum")
    private Integer videoNum;
    @SerializedName("videos")
    private List<? extends UGCVideo> videos;
    @SerializedName("watchNum")
    private String watchNum;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final UGCCollection createFromParcel(Parcel parcel) {
            Integer num;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            Cover cover = (Cover) parcel.readSerializable();
            Cover cover2 = (Cover) parcel.readSerializable();
            UGCVideoCreator uGCVideoCreator = (UGCVideoCreator) parcel.readSerializable();
            String readString4 = parcel.readString();
            ArrayList<String> createStringArrayList = parcel.createStringArrayList();
            ArrayList arrayList = null;
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            String readString5 = parcel.readString();
            if (parcel.readInt() != 0) {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList.add(parcel.readSerializable());
                }
            }
            return new UGCCollection(readString, readString2, readString3, cover, cover2, uGCVideoCreator, readString4, createStringArrayList, num, readString5, arrayList, parcel.readString());
        }

        /* renamed from: b */
        public final UGCCollection[] newArray(int i11) {
            return new UGCCollection[i11];
        }
    }

    public UGCCollection() {
        this((String) null, (String) null, (String) null, (Cover) null, (Cover) null, (UGCVideoCreator) null, (String) null, (List) null, (Integer) null, (String) null, (List) null, (String) null, UnixStat.PERM_MASK, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ UGCCollection copy$default(UGCCollection uGCCollection, String str, String str2, String str3, Cover cover2, Cover cover3, UGCVideoCreator uGCVideoCreator, String str4, List list, Integer num, String str5, List list2, String str6, int i11, Object obj) {
        String str7;
        String str8;
        String str9;
        Cover cover4;
        Cover cover5;
        UGCVideoCreator uGCVideoCreator2;
        String str10;
        List list3;
        Integer num2;
        String str11;
        List list4;
        String str12;
        UGCCollection uGCCollection2 = uGCCollection;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str7 = uGCCollection2.collectionId;
        } else {
            str7 = str;
        }
        if ((i12 & 2) != 0) {
            str8 = uGCCollection2.title;
        } else {
            str8 = str2;
        }
        if ((i12 & 4) != 0) {
            str9 = uGCCollection2.description;
        } else {
            str9 = str3;
        }
        if ((i12 & 8) != 0) {
            cover4 = uGCCollection2.cover;
        } else {
            cover4 = cover2;
        }
        if ((i12 & 16) != 0) {
            cover5 = uGCCollection2.coverVerticel;
        } else {
            cover5 = cover3;
        }
        if ((i12 & 32) != 0) {
            uGCVideoCreator2 = uGCCollection2.creator;
        } else {
            uGCVideoCreator2 = uGCVideoCreator;
        }
        if ((i12 & 64) != 0) {
            str10 = uGCCollection2.category;
        } else {
            str10 = str4;
        }
        if ((i12 & 128) != 0) {
            list3 = uGCCollection2.genres;
        } else {
            list3 = list;
        }
        if ((i12 & 256) != 0) {
            num2 = uGCCollection2.videoNum;
        } else {
            num2 = num;
        }
        if ((i12 & 512) != 0) {
            str11 = uGCCollection2.watchNum;
        } else {
            str11 = str5;
        }
        if ((i12 & 1024) != 0) {
            list4 = uGCCollection2.videos;
        } else {
            list4 = list2;
        }
        if ((i12 & 2048) != 0) {
            str12 = uGCCollection2.ops;
        } else {
            str12 = str6;
        }
        return uGCCollection.copy(str7, str8, str9, cover4, cover5, uGCVideoCreator2, str10, list3, num2, str11, list4, str12);
    }

    public final String component1() {
        return this.collectionId;
    }

    public final String component10() {
        return this.watchNum;
    }

    public final List<UGCVideo> component11() {
        return this.videos;
    }

    public final String component12() {
        return this.ops;
    }

    public final String component2() {
        return this.title;
    }

    public final String component3() {
        return this.description;
    }

    public final Cover component4() {
        return this.cover;
    }

    public final Cover component5() {
        return this.coverVerticel;
    }

    public final UGCVideoCreator component6() {
        return this.creator;
    }

    public final String component7() {
        return this.category;
    }

    public final List<String> component8() {
        return this.genres;
    }

    public final Integer component9() {
        return this.videoNum;
    }

    public final UGCCollection copy(String str, String str2, String str3, Cover cover2, Cover cover3, UGCVideoCreator uGCVideoCreator, String str4, List<String> list, Integer num, String str5, List<? extends UGCVideo> list2, String str6) {
        return new UGCCollection(str, str2, str3, cover2, cover3, uGCVideoCreator, str4, list, num, str5, list2, str6);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UGCCollection)) {
            return false;
        }
        UGCCollection uGCCollection = (UGCCollection) obj;
        if (Intrinsics.c(this.collectionId, uGCCollection.collectionId) && Intrinsics.c(this.title, uGCCollection.title) && Intrinsics.c(this.description, uGCCollection.description) && Intrinsics.c(this.cover, uGCCollection.cover) && Intrinsics.c(this.coverVerticel, uGCCollection.coverVerticel) && Intrinsics.c(this.creator, uGCCollection.creator) && Intrinsics.c(this.category, uGCCollection.category) && Intrinsics.c(this.genres, uGCCollection.genres) && Intrinsics.c(this.videoNum, uGCCollection.videoNum) && Intrinsics.c(this.watchNum, uGCCollection.watchNum) && Intrinsics.c(this.videos, uGCCollection.videos) && Intrinsics.c(this.ops, uGCCollection.ops)) {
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

    public final Cover getCover() {
        return this.cover;
    }

    public final Cover getCoverVerticel() {
        return this.coverVerticel;
    }

    public final UGCVideoCreator getCreator() {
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

    public final Integer getVideoNum() {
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
        int i20;
        int i21;
        String str = this.collectionId;
        int i22 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i23 = i11 * 31;
        String str2 = this.title;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i24 = (i23 + i12) * 31;
        String str3 = this.description;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i25 = (i24 + i13) * 31;
        Cover cover2 = this.cover;
        if (cover2 == null) {
            i14 = 0;
        } else {
            i14 = cover2.hashCode();
        }
        int i26 = (i25 + i14) * 31;
        Cover cover3 = this.coverVerticel;
        if (cover3 == null) {
            i15 = 0;
        } else {
            i15 = cover3.hashCode();
        }
        int i27 = (i26 + i15) * 31;
        UGCVideoCreator uGCVideoCreator = this.creator;
        if (uGCVideoCreator == null) {
            i16 = 0;
        } else {
            i16 = uGCVideoCreator.hashCode();
        }
        int i28 = (i27 + i16) * 31;
        String str4 = this.category;
        if (str4 == null) {
            i17 = 0;
        } else {
            i17 = str4.hashCode();
        }
        int i29 = (i28 + i17) * 31;
        List<String> list = this.genres;
        if (list == null) {
            i18 = 0;
        } else {
            i18 = list.hashCode();
        }
        int i30 = (i29 + i18) * 31;
        Integer num = this.videoNum;
        if (num == null) {
            i19 = 0;
        } else {
            i19 = num.hashCode();
        }
        int i31 = (i30 + i19) * 31;
        String str5 = this.watchNum;
        if (str5 == null) {
            i20 = 0;
        } else {
            i20 = str5.hashCode();
        }
        int i32 = (i31 + i20) * 31;
        List<? extends UGCVideo> list2 = this.videos;
        if (list2 == null) {
            i21 = 0;
        } else {
            i21 = list2.hashCode();
        }
        int i33 = (i32 + i21) * 31;
        String str6 = this.ops;
        if (str6 != null) {
            i22 = str6.hashCode();
        }
        return i33 + i22;
    }

    public final void setCategory(String str) {
        this.category = str;
    }

    public final void setCollectionId(String str) {
        this.collectionId = str;
    }

    public final void setCover(Cover cover2) {
        this.cover = cover2;
    }

    public final void setCoverVerticel(Cover cover2) {
        this.coverVerticel = cover2;
    }

    public final void setCreator(UGCVideoCreator uGCVideoCreator) {
        this.creator = uGCVideoCreator;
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

    public final void setVideoNum(Integer num) {
        this.videoNum = num;
    }

    public final void setVideos(List<? extends UGCVideo> list) {
        this.videos = list;
    }

    public final void setWatchNum(String str) {
        this.watchNum = str;
    }

    public String toString() {
        String str = this.collectionId;
        String str2 = this.title;
        String str3 = this.description;
        Cover cover2 = this.cover;
        Cover cover3 = this.coverVerticel;
        UGCVideoCreator uGCVideoCreator = this.creator;
        String str4 = this.category;
        List<String> list = this.genres;
        Integer num = this.videoNum;
        String str5 = this.watchNum;
        List<? extends UGCVideo> list2 = this.videos;
        String str6 = this.ops;
        return "UGCCollection(collectionId=" + str + ", title=" + str2 + ", description=" + str3 + ", cover=" + cover2 + ", coverVerticel=" + cover3 + ", creator=" + uGCVideoCreator + ", category=" + str4 + ", genres=" + list + ", videoNum=" + num + ", watchNum=" + str5 + ", videos=" + list2 + ", ops=" + str6 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.collectionId);
        parcel.writeString(this.title);
        parcel.writeString(this.description);
        parcel.writeSerializable(this.cover);
        parcel.writeSerializable(this.coverVerticel);
        parcel.writeSerializable(this.creator);
        parcel.writeString(this.category);
        parcel.writeStringList(this.genres);
        Integer num = this.videoNum;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.watchNum);
        List<? extends UGCVideo> list = this.videos;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (Serializable writeSerializable : list) {
                parcel.writeSerializable(writeSerializable);
            }
        }
        parcel.writeString(this.ops);
    }

    public UGCCollection(String str, String str2, String str3, Cover cover2, Cover cover3, UGCVideoCreator uGCVideoCreator, String str4, List<String> list, Integer num, String str5, List<? extends UGCVideo> list2, String str6) {
        this.collectionId = str;
        this.title = str2;
        this.description = str3;
        this.cover = cover2;
        this.coverVerticel = cover3;
        this.creator = uGCVideoCreator;
        this.category = str4;
        this.genres = list;
        this.videoNum = num;
        this.watchNum = str5;
        this.videos = list2;
        this.ops = str6;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ UGCCollection(java.lang.String r14, java.lang.String r15, java.lang.String r16, com.transsion.moviedetailapi.bean.Cover r17, com.transsion.moviedetailapi.bean.Cover r18, com.transsion.ugcvideodetail.api.bean.UGCVideoCreator r19, java.lang.String r20, java.util.List r21, java.lang.Integer r22, java.lang.String r23, java.util.List r24, java.lang.String r25, int r26, kotlin.jvm.internal.DefaultConstructorMarker r27) {
        /*
            r13 = this;
            r0 = r26
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r14
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r15
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0019
        L_0x0017:
            r4 = r16
        L_0x0019:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001f
            r5 = r2
            goto L_0x0021
        L_0x001f:
            r5 = r17
        L_0x0021:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0027
            r6 = r2
            goto L_0x0029
        L_0x0027:
            r6 = r18
        L_0x0029:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002f
            r7 = r2
            goto L_0x0031
        L_0x002f:
            r7 = r19
        L_0x0031:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0037
            r8 = r2
            goto L_0x0039
        L_0x0037:
            r8 = r20
        L_0x0039:
            r9 = r0 & 128(0x80, float:1.8E-43)
            if (r9 == 0) goto L_0x003f
            r9 = r2
            goto L_0x0041
        L_0x003f:
            r9 = r21
        L_0x0041:
            r10 = r0 & 256(0x100, float:3.59E-43)
            if (r10 == 0) goto L_0x0047
            r10 = r2
            goto L_0x0049
        L_0x0047:
            r10 = r22
        L_0x0049:
            r11 = r0 & 512(0x200, float:7.17E-43)
            if (r11 == 0) goto L_0x004f
            r11 = r2
            goto L_0x0051
        L_0x004f:
            r11 = r23
        L_0x0051:
            r12 = r0 & 1024(0x400, float:1.435E-42)
            if (r12 == 0) goto L_0x0057
            r12 = r2
            goto L_0x0059
        L_0x0057:
            r12 = r24
        L_0x0059:
            r0 = r0 & 2048(0x800, float:2.87E-42)
            if (r0 == 0) goto L_0x005e
            goto L_0x0060
        L_0x005e:
            r2 = r25
        L_0x0060:
            r14 = r13
            r15 = r1
            r16 = r3
            r17 = r4
            r18 = r5
            r19 = r6
            r20 = r7
            r21 = r8
            r22 = r9
            r23 = r10
            r24 = r11
            r25 = r12
            r26 = r2
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.api.bean.UGCCollection.<init>(java.lang.String, java.lang.String, java.lang.String, com.transsion.moviedetailapi.bean.Cover, com.transsion.moviedetailapi.bean.Cover, com.transsion.ugcvideodetail.api.bean.UGCVideoCreator, java.lang.String, java.util.List, java.lang.Integer, java.lang.String, java.util.List, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
