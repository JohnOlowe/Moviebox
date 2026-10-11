package com.transsion.search.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.transsion.moviedetailapi.bean.Cover;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u001aJJ\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010$J\u0006\u0010%\u001a\u00020\nJ\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020\nHÖ\u0001J\t\u0010+\u001a\u00020\u0004HÖ\u0001J\u0016\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u00061"}, d2 = {"Lcom/transsion/search/bean/VerticalRank;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "title", "", "description", "deeplink", "cover", "Lcom/transsion/moviedetailapi/bean/Cover;", "count", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/Cover;Ljava/lang/Integer;)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getDescription", "setDescription", "getDeeplink", "setDeeplink", "getCover", "()Lcom/transsion/moviedetailapi/bean/Cover;", "setCover", "(Lcom/transsion/moviedetailapi/bean/Cover;)V", "getCount", "()Ljava/lang/Integer;", "setCount", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/Cover;Ljava/lang/Integer;)Lcom/transsion/search/bean/VerticalRank;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class VerticalRank implements Parcelable, Serializable {
    public static final Parcelable.Creator<VerticalRank> CREATOR = new a();
    private Integer count;
    private Cover cover;
    private String deeplink;
    private String description;
    private String title;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final VerticalRank createFromParcel(Parcel parcel) {
            Integer valueOf;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            String readString3 = parcel.readString();
            Cover cover = (Cover) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                valueOf = null;
            } else {
                valueOf = Integer.valueOf(parcel.readInt());
            }
            return new VerticalRank(readString, readString2, readString3, cover, valueOf);
        }

        /* renamed from: b */
        public final VerticalRank[] newArray(int i11) {
            return new VerticalRank[i11];
        }
    }

    public VerticalRank(String str, String str2, String str3, Cover cover2, Integer num) {
        this.title = str;
        this.description = str2;
        this.deeplink = str3;
        this.cover = cover2;
        this.count = num;
    }

    public static /* synthetic */ VerticalRank copy$default(VerticalRank verticalRank, String str, String str2, String str3, Cover cover2, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = verticalRank.title;
        }
        if ((i11 & 2) != 0) {
            str2 = verticalRank.description;
        }
        String str4 = str2;
        if ((i11 & 4) != 0) {
            str3 = verticalRank.deeplink;
        }
        String str5 = str3;
        if ((i11 & 8) != 0) {
            cover2 = verticalRank.cover;
        }
        Cover cover3 = cover2;
        if ((i11 & 16) != 0) {
            num = verticalRank.count;
        }
        return verticalRank.copy(str, str4, str5, cover3, num);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.description;
    }

    public final String component3() {
        return this.deeplink;
    }

    public final Cover component4() {
        return this.cover;
    }

    public final Integer component5() {
        return this.count;
    }

    public final VerticalRank copy(String str, String str2, String str3, Cover cover2, Integer num) {
        return new VerticalRank(str, str2, str3, cover2, num);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VerticalRank)) {
            return false;
        }
        VerticalRank verticalRank = (VerticalRank) obj;
        if (Intrinsics.c(this.title, verticalRank.title) && Intrinsics.c(this.description, verticalRank.description) && Intrinsics.c(this.deeplink, verticalRank.deeplink) && Intrinsics.c(this.cover, verticalRank.cover) && Intrinsics.c(this.count, verticalRank.count)) {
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

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        String str = this.title;
        int i15 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i16 = i11 * 31;
        String str2 = this.description;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i17 = (i16 + i12) * 31;
        String str3 = this.deeplink;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i18 = (i17 + i13) * 31;
        Cover cover2 = this.cover;
        if (cover2 == null) {
            i14 = 0;
        } else {
            i14 = cover2.hashCode();
        }
        int i19 = (i18 + i14) * 31;
        Integer num = this.count;
        if (num != null) {
            i15 = num.hashCode();
        }
        return i19 + i15;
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

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        String str = this.title;
        String str2 = this.description;
        String str3 = this.deeplink;
        Cover cover2 = this.cover;
        Integer num = this.count;
        return "VerticalRank(title=" + str + ", description=" + str2 + ", deeplink=" + str3 + ", cover=" + cover2 + ", count=" + num + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        int intValue;
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.title);
        parcel.writeString(this.description);
        parcel.writeString(this.deeplink);
        parcel.writeSerializable(this.cover);
        Integer num = this.count;
        if (num == null) {
            intValue = 0;
        } else {
            parcel.writeInt(1);
            intValue = num.intValue();
        }
        parcel.writeInt(intValue);
    }
}
