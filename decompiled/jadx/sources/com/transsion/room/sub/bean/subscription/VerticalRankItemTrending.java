package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b'\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001Bg\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u000b\u0010+\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00100\u001a\u00020\nHÆ\u0003J\t\u00101\u001a\u00020\fHÆ\u0003J\u0011\u00102\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0003Jk\u00103\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\f2\u0010\b\u0002\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eHÆ\u0001J\u0006\u00104\u001a\u00020\nJ\u0013\u00105\u001a\u00020\f2\b\u00106\u001a\u0004\u0018\u000107HÖ\u0003J\t\u00108\u001a\u00020\nHÖ\u0001J\t\u00109\u001a\u00020\u0003HÖ\u0001J\u0016\u0010:\u001a\u00020;2\u0006\u0010<\u001a\u00020=2\u0006\u0010>\u001a\u00020\nR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0013\"\u0004\b\u0019\u0010\u0015R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0013\"\u0004\b\u001f\u0010\u0015R\u001a\u0010\t\u001a\u00020\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001a\u0010\u000b\u001a\u00020\fX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010$\"\u0004\b%\u0010&R\"\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u000eX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*¨\u0006?"}, d2 = {"Lcom/transsion/room/sub/bean/subscription/VerticalRankItemTrending;", "Landroid/os/Parcelable;", "id", "", "title", "description", "cover", "Lcom/transsion/room/sub/bean/subscription/CoverTrending;", "deeplink", "count", "", "isForceInsert", "", "videos", "", "Lcom/transsion/ugcvideodetail/api/bean/UGCVideo;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/room/sub/bean/subscription/CoverTrending;Ljava/lang/String;IZLjava/util/List;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getDescription", "setDescription", "getCover", "()Lcom/transsion/room/sub/bean/subscription/CoverTrending;", "setCover", "(Lcom/transsion/room/sub/bean/subscription/CoverTrending;)V", "getDeeplink", "setDeeplink", "getCount", "()I", "setCount", "(I)V", "()Z", "setForceInsert", "(Z)V", "getVideos", "()Ljava/util/List;", "setVideos", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class VerticalRankItemTrending implements Parcelable {
    public static final Parcelable.Creator<VerticalRankItemTrending> CREATOR = new a();
    private int count;
    private CoverTrending cover;
    private String deeplink;
    private String description;

    /* renamed from: id  reason: collision with root package name */
    private String f60564id;
    private boolean isForceInsert;
    private String title;
    private List<UGCVideo> videos;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final VerticalRankItemTrending createFromParcel(Parcel parcel) {
            CoverTrending coverTrending;
            boolean z10;
            ArrayList arrayList;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            if (parcel.readInt() == 0) {
                coverTrending = null;
            } else {
                coverTrending = CoverTrending.CREATOR.createFromParcel(parcel);
            }
            CoverTrending coverTrending2 = coverTrending;
            String readString4 = parcel.readString();
            int readInt = parcel.readInt();
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt2 = parcel.readInt();
                arrayList = new ArrayList(readInt2);
                for (int i11 = 0; i11 != readInt2; i11++) {
                    arrayList.add(parcel.readSerializable());
                }
            }
            return new VerticalRankItemTrending(readString, readString2, readString3, coverTrending2, readString4, readInt, z10, arrayList);
        }

        /* renamed from: b */
        public final VerticalRankItemTrending[] newArray(int i11) {
            return new VerticalRankItemTrending[i11];
        }
    }

    public VerticalRankItemTrending(String str, String str2, String str3, CoverTrending coverTrending, String str4, int i11, boolean z10, List<UGCVideo> list) {
        this.f60564id = str;
        this.title = str2;
        this.description = str3;
        this.cover = coverTrending;
        this.deeplink = str4;
        this.count = i11;
        this.isForceInsert = z10;
        this.videos = list;
    }

    public static /* synthetic */ VerticalRankItemTrending copy$default(VerticalRankItemTrending verticalRankItemTrending, String str, String str2, String str3, CoverTrending coverTrending, String str4, int i11, boolean z10, List list, int i12, Object obj) {
        String str5;
        String str6;
        String str7;
        CoverTrending coverTrending2;
        String str8;
        int i13;
        boolean z11;
        List list2;
        VerticalRankItemTrending verticalRankItemTrending2 = verticalRankItemTrending;
        int i14 = i12;
        if ((i14 & 1) != 0) {
            str5 = verticalRankItemTrending2.f60564id;
        } else {
            str5 = str;
        }
        if ((i14 & 2) != 0) {
            str6 = verticalRankItemTrending2.title;
        } else {
            str6 = str2;
        }
        if ((i14 & 4) != 0) {
            str7 = verticalRankItemTrending2.description;
        } else {
            str7 = str3;
        }
        if ((i14 & 8) != 0) {
            coverTrending2 = verticalRankItemTrending2.cover;
        } else {
            coverTrending2 = coverTrending;
        }
        if ((i14 & 16) != 0) {
            str8 = verticalRankItemTrending2.deeplink;
        } else {
            str8 = str4;
        }
        if ((i14 & 32) != 0) {
            i13 = verticalRankItemTrending2.count;
        } else {
            i13 = i11;
        }
        if ((i14 & 64) != 0) {
            z11 = verticalRankItemTrending2.isForceInsert;
        } else {
            z11 = z10;
        }
        if ((i14 & 128) != 0) {
            list2 = verticalRankItemTrending2.videos;
        } else {
            list2 = list;
        }
        return verticalRankItemTrending.copy(str5, str6, str7, coverTrending2, str8, i13, z11, list2);
    }

    public final String component1() {
        return this.f60564id;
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

    public final String component5() {
        return this.deeplink;
    }

    public final int component6() {
        return this.count;
    }

    public final boolean component7() {
        return this.isForceInsert;
    }

    public final List<UGCVideo> component8() {
        return this.videos;
    }

    public final VerticalRankItemTrending copy(String str, String str2, String str3, CoverTrending coverTrending, String str4, int i11, boolean z10, List<UGCVideo> list) {
        return new VerticalRankItemTrending(str, str2, str3, coverTrending, str4, i11, z10, list);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VerticalRankItemTrending)) {
            return false;
        }
        VerticalRankItemTrending verticalRankItemTrending = (VerticalRankItemTrending) obj;
        if (Intrinsics.c(this.f60564id, verticalRankItemTrending.f60564id) && Intrinsics.c(this.title, verticalRankItemTrending.title) && Intrinsics.c(this.description, verticalRankItemTrending.description) && Intrinsics.c(this.cover, verticalRankItemTrending.cover) && Intrinsics.c(this.deeplink, verticalRankItemTrending.deeplink) && this.count == verticalRankItemTrending.count && this.isForceInsert == verticalRankItemTrending.isForceInsert && Intrinsics.c(this.videos, verticalRankItemTrending.videos)) {
            return true;
        }
        return false;
    }

    public final int getCount() {
        return this.count;
    }

    public final CoverTrending getCover() {
        return this.cover;
    }

    public final String getDeeplink() {
        return this.deeplink;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getId() {
        return this.f60564id;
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
        String str = this.f60564id;
        int i16 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i17 = i11 * 31;
        String str2 = this.title;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i18 = (i17 + i12) * 31;
        String str3 = this.description;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i19 = (i18 + i13) * 31;
        CoverTrending coverTrending = this.cover;
        if (coverTrending == null) {
            i14 = 0;
        } else {
            i14 = coverTrending.hashCode();
        }
        int i20 = (i19 + i14) * 31;
        String str4 = this.deeplink;
        if (str4 == null) {
            i15 = 0;
        } else {
            i15 = str4.hashCode();
        }
        int a11 = (((((i20 + i15) * 31) + this.count) * 31) + e.a(this.isForceInsert)) * 31;
        List<UGCVideo> list = this.videos;
        if (list != null) {
            i16 = list.hashCode();
        }
        return a11 + i16;
    }

    public final boolean isForceInsert() {
        return this.isForceInsert;
    }

    public final void setCount(int i11) {
        this.count = i11;
    }

    public final void setCover(CoverTrending coverTrending) {
        this.cover = coverTrending;
    }

    public final void setDeeplink(String str) {
        this.deeplink = str;
    }

    public final void setDescription(String str) {
        this.description = str;
    }

    public final void setForceInsert(boolean z10) {
        this.isForceInsert = z10;
    }

    public final void setId(String str) {
        this.f60564id = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setVideos(List<UGCVideo> list) {
        this.videos = list;
    }

    public String toString() {
        String str = this.f60564id;
        String str2 = this.title;
        String str3 = this.description;
        CoverTrending coverTrending = this.cover;
        String str4 = this.deeplink;
        int i11 = this.count;
        boolean z10 = this.isForceInsert;
        List<UGCVideo> list = this.videos;
        return "VerticalRankItemTrending(id=" + str + ", title=" + str2 + ", description=" + str3 + ", cover=" + coverTrending + ", deeplink=" + str4 + ", count=" + i11 + ", isForceInsert=" + z10 + ", videos=" + list + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.f60564id);
        parcel.writeString(this.title);
        parcel.writeString(this.description);
        CoverTrending coverTrending = this.cover;
        if (coverTrending == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            coverTrending.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.deeplink);
        parcel.writeInt(this.count);
        parcel.writeInt(this.isForceInsert ? 1 : 0);
        List<UGCVideo> list = this.videos;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (UGCVideo writeSerializable : list) {
            parcel.writeSerializable(writeSerializable);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ VerticalRankItemTrending(String str, String str2, String str3, CoverTrending coverTrending, String str4, int i11, boolean z10, List list, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : str, (i12 & 2) != 0 ? null : str2, (i12 & 4) != 0 ? null : str3, (i12 & 8) != 0 ? null : coverTrending, (i12 & 16) != 0 ? null : str4, (i12 & 32) != 0 ? 0 : i11, (i12 & 64) != 0 ? false : z10, list);
    }
}
