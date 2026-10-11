package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import com.transsion.moviedetailapi.bean.Cover;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\bHÆ\u0003J\t\u0010\u001f\u001a\u00020\bHÆ\u0003JA\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001J\u0006\u0010!\u001a\u00020\"J\u0013\u0010#\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0003J\t\u0010&\u001a\u00020\"HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001J\u0016\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\"R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0007\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001a\u0010\t\u001a\u00020\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0016\"\u0004\b\u001a\u0010\u0018¨\u0006-"}, d2 = {"Lcom/transsion/home/bean/FilterItem;", "Landroid/os/Parcelable;", "title", "", "deepLink", "image", "Lcom/transsion/moviedetailapi/bean/Cover;", "isAll", "", "builtIn", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/transsion/moviedetailapi/bean/Cover;ZZ)V", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "getDeepLink", "setDeepLink", "getImage", "()Lcom/transsion/moviedetailapi/bean/Cover;", "setImage", "(Lcom/transsion/moviedetailapi/bean/Cover;)V", "()Z", "setAll", "(Z)V", "getBuiltIn", "setBuiltIn", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class FilterItem implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<FilterItem> CREATOR = new a();
    private boolean builtIn;
    private String deepLink;
    private Cover image;
    private boolean isAll;
    private String title;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final FilterItem createFromParcel(Parcel parcel) {
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            String readString2 = parcel.readString();
            Cover cover = (Cover) parcel.readSerializable();
            boolean z11 = true;
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (parcel.readInt() == 0) {
                z11 = false;
            }
            return new FilterItem(readString, readString2, cover, z10, z11);
        }

        /* renamed from: b */
        public final FilterItem[] newArray(int i11) {
            return new FilterItem[i11];
        }
    }

    public FilterItem(String str, String str2, Cover cover, boolean z10, boolean z11) {
        this.title = str;
        this.deepLink = str2;
        this.image = cover;
        this.isAll = z10;
        this.builtIn = z11;
    }

    public static /* synthetic */ FilterItem copy$default(FilterItem filterItem, String str, String str2, Cover cover, boolean z10, boolean z11, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = filterItem.title;
        }
        if ((i11 & 2) != 0) {
            str2 = filterItem.deepLink;
        }
        String str3 = str2;
        if ((i11 & 4) != 0) {
            cover = filterItem.image;
        }
        Cover cover2 = cover;
        if ((i11 & 8) != 0) {
            z10 = filterItem.isAll;
        }
        boolean z12 = z10;
        if ((i11 & 16) != 0) {
            z11 = filterItem.builtIn;
        }
        return filterItem.copy(str, str3, cover2, z12, z11);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.deepLink;
    }

    public final Cover component3() {
        return this.image;
    }

    public final boolean component4() {
        return this.isAll;
    }

    public final boolean component5() {
        return this.builtIn;
    }

    public final FilterItem copy(String str, String str2, Cover cover, boolean z10, boolean z11) {
        return new FilterItem(str, str2, cover, z10, z11);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FilterItem)) {
            return false;
        }
        FilterItem filterItem = (FilterItem) obj;
        if (Intrinsics.c(this.title, filterItem.title) && Intrinsics.c(this.deepLink, filterItem.deepLink) && Intrinsics.c(this.image, filterItem.image) && this.isAll == filterItem.isAll && this.builtIn == filterItem.builtIn) {
            return true;
        }
        return false;
    }

    public final boolean getBuiltIn() {
        return this.builtIn;
    }

    public final String getDeepLink() {
        return this.deepLink;
    }

    public final Cover getImage() {
        return this.image;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int i11;
        int i12;
        String str = this.title;
        int i13 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i14 = i11 * 31;
        String str2 = this.deepLink;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i15 = (i14 + i12) * 31;
        Cover cover = this.image;
        if (cover != null) {
            i13 = cover.hashCode();
        }
        return ((((i15 + i13) * 31) + e.a(this.isAll)) * 31) + e.a(this.builtIn);
    }

    public final boolean isAll() {
        return this.isAll;
    }

    public final void setAll(boolean z10) {
        this.isAll = z10;
    }

    public final void setBuiltIn(boolean z10) {
        this.builtIn = z10;
    }

    public final void setDeepLink(String str) {
        this.deepLink = str;
    }

    public final void setImage(Cover cover) {
        this.image = cover;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        String str = this.title;
        String str2 = this.deepLink;
        Cover cover = this.image;
        boolean z10 = this.isAll;
        boolean z11 = this.builtIn;
        return "FilterItem(title=" + str + ", deepLink=" + str2 + ", image=" + cover + ", isAll=" + z10 + ", builtIn=" + z11 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.title);
        parcel.writeString(this.deepLink);
        parcel.writeSerializable(this.image);
        parcel.writeInt(this.isAll ? 1 : 0);
        parcel.writeInt(this.builtIn ? 1 : 0);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ FilterItem(String str, String str2, Cover cover, boolean z10, boolean z11, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, cover, (i11 & 8) != 0 ? false : z10, (i11 & 16) != 0 ? false : z11);
    }
}
