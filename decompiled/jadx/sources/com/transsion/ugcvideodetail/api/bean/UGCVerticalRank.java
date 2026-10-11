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

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b*\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bm\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010!J\u0010\u00103\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0002\u0010%J\u0011\u00104\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003Jt\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u00106J\u0006\u00107\u001a\u00020\nJ\u0013\u00108\u001a\u00020\f2\b\u00109\u001a\u0004\u0018\u00010:HÖ\u0003J\t\u0010;\u001a\u00020\nHÖ\u0001J\t\u0010<\u001a\u00020\u0003HÖ\u0001J\u0016\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020\nR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\"\u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010$\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\"\u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010(\u001a\u0004\b\u000b\u0010%\"\u0004\b&\u0010'R&\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e8\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010*\"\u0004\b+\u0010,¨\u0006B"}, d2 = {"Lcom/transsion/ugcvideodetail/api/bean/UGCVerticalRank;", "Landroid/os/Parcelable;", "id", "", "title", "description", "cover", "Lcom/transsion/moviedetailapi/bean/Cover;", "deeplink", "count", "", "isForceInsert", "", "videos", "", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/Cover;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getDescription", "setDescription", "getCover", "()Lcom/transsion/moviedetailapi/bean/Cover;", "setCover", "(Lcom/transsion/moviedetailapi/bean/Cover;)V", "getDeeplink", "setDeeplink", "getCount", "()Ljava/lang/Integer;", "setCount", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "()Ljava/lang/Boolean;", "setForceInsert", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getVideos", "()Ljava/util/List;", "setVideos", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/Cover;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;)Lcom/transsion/ugcvideodetail/api/bean/UGCVerticalRank;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "UGCVideoDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UGCVerticalRank implements Parcelable {
    public static final Parcelable.Creator<UGCVerticalRank> CREATOR = new a();
    @SerializedName("count")
    private Integer count;
    @SerializedName("cover")
    private Cover cover;
    @SerializedName("deeplink")
    private String deeplink;
    @SerializedName("description")
    private String description;
    @SerializedName("id")

    /* renamed from: id  reason: collision with root package name */
    private String f68144id;
    @SerializedName("isForceInsert")
    private Boolean isForceInsert;
    @SerializedName("title")
    private String title;
    @SerializedName("videos")
    private List<? extends UGCVideo> videos;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final UGCVerticalRank createFromParcel(Parcel parcel) {
            Integer num;
            Boolean bool;
            ArrayList arrayList;
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            Cover cover = (Cover) parcel.readSerializable();
            String readString4 = parcel.readString();
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                if (parcel.readInt() != 0) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                bool = Boolean.valueOf(z10);
            }
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList.add(parcel.readSerializable());
                }
            }
            return new UGCVerticalRank(readString, readString2, readString3, cover, readString4, num, bool, arrayList);
        }

        /* renamed from: b */
        public final UGCVerticalRank[] newArray(int i11) {
            return new UGCVerticalRank[i11];
        }
    }

    public UGCVerticalRank() {
        this((String) null, (String) null, (String) null, (Cover) null, (String) null, (Integer) null, (Boolean) null, (List) null, 255, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ UGCVerticalRank copy$default(UGCVerticalRank uGCVerticalRank, String str, String str2, String str3, Cover cover2, String str4, Integer num, Boolean bool, List list, int i11, Object obj) {
        String str5;
        String str6;
        String str7;
        Cover cover3;
        String str8;
        Integer num2;
        Boolean bool2;
        List list2;
        UGCVerticalRank uGCVerticalRank2 = uGCVerticalRank;
        int i12 = i11;
        if ((i12 & 1) != 0) {
            str5 = uGCVerticalRank2.f68144id;
        } else {
            str5 = str;
        }
        if ((i12 & 2) != 0) {
            str6 = uGCVerticalRank2.title;
        } else {
            str6 = str2;
        }
        if ((i12 & 4) != 0) {
            str7 = uGCVerticalRank2.description;
        } else {
            str7 = str3;
        }
        if ((i12 & 8) != 0) {
            cover3 = uGCVerticalRank2.cover;
        } else {
            cover3 = cover2;
        }
        if ((i12 & 16) != 0) {
            str8 = uGCVerticalRank2.deeplink;
        } else {
            str8 = str4;
        }
        if ((i12 & 32) != 0) {
            num2 = uGCVerticalRank2.count;
        } else {
            num2 = num;
        }
        if ((i12 & 64) != 0) {
            bool2 = uGCVerticalRank2.isForceInsert;
        } else {
            bool2 = bool;
        }
        if ((i12 & 128) != 0) {
            list2 = uGCVerticalRank2.videos;
        } else {
            list2 = list;
        }
        return uGCVerticalRank.copy(str5, str6, str7, cover3, str8, num2, bool2, list2);
    }

    public final String component1() {
        return this.f68144id;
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

    public final String component5() {
        return this.deeplink;
    }

    public final Integer component6() {
        return this.count;
    }

    public final Boolean component7() {
        return this.isForceInsert;
    }

    public final List<UGCVideo> component8() {
        return this.videos;
    }

    public final UGCVerticalRank copy(String str, String str2, String str3, Cover cover2, String str4, Integer num, Boolean bool, List<? extends UGCVideo> list) {
        return new UGCVerticalRank(str, str2, str3, cover2, str4, num, bool, list);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UGCVerticalRank)) {
            return false;
        }
        UGCVerticalRank uGCVerticalRank = (UGCVerticalRank) obj;
        if (Intrinsics.c(this.f68144id, uGCVerticalRank.f68144id) && Intrinsics.c(this.title, uGCVerticalRank.title) && Intrinsics.c(this.description, uGCVerticalRank.description) && Intrinsics.c(this.cover, uGCVerticalRank.cover) && Intrinsics.c(this.deeplink, uGCVerticalRank.deeplink) && Intrinsics.c(this.count, uGCVerticalRank.count) && Intrinsics.c(this.isForceInsert, uGCVerticalRank.isForceInsert) && Intrinsics.c(this.videos, uGCVerticalRank.videos)) {
            return true;
        }
        return false;
    }

    public final Integer getCount() {
        return this.count;
    }

    public final Cover getCover() {
        return this.cover;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getId() {
        return this.f68144id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final List<UGCVideo> getVideos() {
        return this.videos;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        String str = this.f68144id;
        int i18 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i19 = i11 * 31;
        String str2 = this.title;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i20 = (i19 + i12) * 31;
        String str3 = this.description;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i21 = (i20 + i13) * 31;
        Cover cover2 = this.cover;
        if (cover2 == null) {
            i14 = 0;
        } else {
            i14 = cover2.hashCode();
        }
        int i22 = (i21 + i14) * 31;
        String str4 = this.deeplink;
        if (str4 == null) {
            i15 = 0;
        } else {
            i15 = str4.hashCode();
        }
        int i23 = (i22 + i15) * 31;
        Integer num = this.count;
        if (num == null) {
            i16 = 0;
        } else {
            i16 = num.hashCode();
        }
        int i24 = (i23 + i16) * 31;
        Boolean bool = this.isForceInsert;
        if (bool == null) {
            i17 = 0;
        } else {
            i17 = bool.hashCode();
        }
        int i25 = (i24 + i17) * 31;
        List<? extends UGCVideo> list = this.videos;
        if (list != null) {
            i18 = list.hashCode();
        }
        return i25 + i18;
    }

    public final Boolean isForceInsert() {
        return this.isForceInsert;
    }

    public final void setCount(Integer num) {
        this.count = num;
    }

    public final void setCover(Cover cover2) {
        this.cover = cover2;
    }

    public final void setDeeplink(String str) {
        this.deeplink = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setForceInsert(Boolean bool) {
        this.isForceInsert = bool;
    }

    public final void setId(String str) {
        this.f68144id = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setVideos(List<? extends UGCVideo> list) {
        this.videos = list;
    }

    public String toString() {
        String str = this.f68144id;
        String str2 = this.title;
        String str3 = this.description;
        Cover cover2 = this.cover;
        String str4 = this.deeplink;
        Integer num = this.count;
        Boolean bool = this.isForceInsert;
        List<? extends UGCVideo> list = this.videos;
        return "UGCVerticalRank(id=" + str + ", title=" + str2 + ", description=" + str3 + ", cover=" + cover2 + ", deeplink=" + str4 + ", count=" + num + ", isForceInsert=" + bool + ", videos=" + list + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.f68144id);
        parcel.writeString(this.title);
        parcel.writeString(this.description);
        parcel.writeSerializable(this.cover);
        parcel.writeString(this.deeplink);
        Integer num = this.count;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        Boolean bool = this.isForceInsert;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        List<? extends UGCVideo> list = this.videos;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (Serializable writeSerializable : list) {
            parcel.writeSerializable(writeSerializable);
        }
    }

    public UGCVerticalRank(String str, String str2, String str3, Cover cover2, String str4, Integer num, Boolean bool, List<? extends UGCVideo> list) {
        this.f68144id = str;
        this.title = str2;
        this.description = str3;
        this.cover = cover2;
        this.deeplink = str4;
        this.count = num;
        this.isForceInsert = bool;
        this.videos = list;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ UGCVerticalRank(java.lang.String r10, java.lang.String r11, java.lang.String r12, com.transsion.moviedetailapi.bean.Cover r13, java.lang.String r14, java.lang.Integer r15, java.lang.Boolean r16, java.util.List r17, int r18, kotlin.jvm.internal.DefaultConstructorMarker r19) {
        /*
            r9 = this;
            r0 = r18
            r1 = r0 & 1
            r2 = 0
            if (r1 == 0) goto L_0x0009
            r1 = r2
            goto L_0x000a
        L_0x0009:
            r1 = r10
        L_0x000a:
            r3 = r0 & 2
            if (r3 == 0) goto L_0x0010
            r3 = r2
            goto L_0x0011
        L_0x0010:
            r3 = r11
        L_0x0011:
            r4 = r0 & 4
            if (r4 == 0) goto L_0x0017
            r4 = r2
            goto L_0x0018
        L_0x0017:
            r4 = r12
        L_0x0018:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x001e
            r5 = r2
            goto L_0x001f
        L_0x001e:
            r5 = r13
        L_0x001f:
            r6 = r0 & 16
            if (r6 == 0) goto L_0x0025
            r6 = r2
            goto L_0x0026
        L_0x0025:
            r6 = r14
        L_0x0026:
            r7 = r0 & 32
            if (r7 == 0) goto L_0x002c
            r7 = r2
            goto L_0x002d
        L_0x002c:
            r7 = r15
        L_0x002d:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0033
            r8 = r2
            goto L_0x0035
        L_0x0033:
            r8 = r16
        L_0x0035:
            r0 = r0 & 128(0x80, float:1.8E-43)
            if (r0 == 0) goto L_0x003a
            goto L_0x003c
        L_0x003a:
            r2 = r17
        L_0x003c:
            r10 = r9
            r11 = r1
            r12 = r3
            r13 = r4
            r14 = r5
            r15 = r6
            r16 = r7
            r17 = r8
            r18 = r2
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.ugcvideodetail.api.bean.UGCVerticalRank.<init>(java.lang.String, java.lang.String, java.lang.String, com.transsion.moviedetailapi.bean.Cover, java.lang.String, java.lang.Integer, java.lang.Boolean, java.util.List, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
