package com.transsion.search_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.collection.s;
import androidx.compose.foundation.e;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\bHÆ\u0003J\t\u0010\u001a\u001a\u00020\nHÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0006\u0010\u001c\u001a\u00020\bJ\u0013\u0010\u001d\u001a\u00020\u00032\b\u0010\u001e\u001a\u0004\u0018\u00010\u001fHÖ\u0003J\t\u0010 \u001a\u00020\bHÖ\u0001J\t\u0010!\u001a\u00020\u0005HÖ\u0001J\u0016\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020\bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0016\u0010\u0007\u001a\u00020\b8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0016\u0010\t\u001a\u00020\n8\u0006X\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015¨\u0006'"}, d2 = {"Lcom/transsion/search_pugc/bean/UGCPager;", "Landroid/os/Parcelable;", "hasMore", "", "nextPage", "", "page", "perPage", "", "totalCount", "", "<init>", "(ZLjava/lang/String;Ljava/lang/String;IJ)V", "getHasMore", "()Z", "getNextPage", "()Ljava/lang/String;", "getPage", "getPerPage", "()I", "getTotalCount", "()J", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Search_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class UGCPager implements Parcelable {
    public static final Parcelable.Creator<UGCPager> CREATOR = new a();
    @SerializedName("hasMore")
    private final boolean hasMore;
    @SerializedName("nextPage")
    private final String nextPage;
    @SerializedName("page")
    private final String page;
    @SerializedName("perPage")
    private final int perPage;
    @SerializedName("totalCount")
    private final long totalCount;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final UGCPager createFromParcel(Parcel parcel) {
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            return new UGCPager(z10, parcel.readString(), parcel.readString(), parcel.readInt(), parcel.readLong());
        }

        /* renamed from: b */
        public final UGCPager[] newArray(int i11) {
            return new UGCPager[i11];
        }
    }

    public UGCPager() {
        this(false, (String) null, (String) null, 0, 0, 31, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ UGCPager copy$default(UGCPager uGCPager, boolean z10, String str, String str2, int i11, long j11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            z10 = uGCPager.hasMore;
        }
        if ((i12 & 2) != 0) {
            str = uGCPager.nextPage;
        }
        String str3 = str;
        if ((i12 & 4) != 0) {
            str2 = uGCPager.page;
        }
        String str4 = str2;
        if ((i12 & 8) != 0) {
            i11 = uGCPager.perPage;
        }
        int i13 = i11;
        if ((i12 & 16) != 0) {
            j11 = uGCPager.totalCount;
        }
        return uGCPager.copy(z10, str3, str4, i13, j11);
    }

    public final boolean component1() {
        return this.hasMore;
    }

    public final String component2() {
        return this.nextPage;
    }

    public final String component3() {
        return this.page;
    }

    public final int component4() {
        return this.perPage;
    }

    public final long component5() {
        return this.totalCount;
    }

    public final UGCPager copy(boolean z10, String str, String str2, int i11, long j11) {
        Intrinsics.h(str, "nextPage");
        Intrinsics.h(str2, "page");
        return new UGCPager(z10, str, str2, i11, j11);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UGCPager)) {
            return false;
        }
        UGCPager uGCPager = (UGCPager) obj;
        if (this.hasMore == uGCPager.hasMore && Intrinsics.c(this.nextPage, uGCPager.nextPage) && Intrinsics.c(this.page, uGCPager.page) && this.perPage == uGCPager.perPage && this.totalCount == uGCPager.totalCount) {
            return true;
        }
        return false;
    }

    public final boolean getHasMore() {
        return this.hasMore;
    }

    public final String getNextPage() {
        return this.nextPage;
    }

    public final String getPage() {
        return this.page;
    }

    public final int getPerPage() {
        return this.perPage;
    }

    public final long getTotalCount() {
        return this.totalCount;
    }

    public int hashCode() {
        return (((((((e.a(this.hasMore) * 31) + this.nextPage.hashCode()) * 31) + this.page.hashCode()) * 31) + this.perPage) * 31) + s.a(this.totalCount);
    }

    public String toString() {
        boolean z10 = this.hasMore;
        String str = this.nextPage;
        String str2 = this.page;
        int i11 = this.perPage;
        long j11 = this.totalCount;
        return "UGCPager(hasMore=" + z10 + ", nextPage=" + str + ", page=" + str2 + ", perPage=" + i11 + ", totalCount=" + j11 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeInt(this.hasMore ? 1 : 0);
        parcel.writeString(this.nextPage);
        parcel.writeString(this.page);
        parcel.writeInt(this.perPage);
        parcel.writeLong(this.totalCount);
    }

    public UGCPager(boolean z10, String str, String str2, int i11, long j11) {
        Intrinsics.h(str, "nextPage");
        Intrinsics.h(str2, "page");
        this.hasMore = z10;
        this.nextPage = str;
        this.page = str2;
        this.perPage = i11;
        this.totalCount = j11;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ UGCPager(boolean r4, java.lang.String r5, java.lang.String r6, int r7, long r8, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
        /*
            r3 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r4
        L_0x0008:
            r4 = r10 & 2
            java.lang.String r1 = ""
            if (r4 == 0) goto L_0x0010
            r2 = r1
            goto L_0x0011
        L_0x0010:
            r2 = r5
        L_0x0011:
            r4 = r10 & 4
            if (r4 == 0) goto L_0x0016
            goto L_0x0017
        L_0x0016:
            r1 = r6
        L_0x0017:
            r4 = r10 & 8
            if (r4 == 0) goto L_0x001c
            goto L_0x001d
        L_0x001c:
            r0 = r7
        L_0x001d:
            r4 = r10 & 16
            if (r4 == 0) goto L_0x0023
            r8 = 0
        L_0x0023:
            r9 = r8
            r4 = r3
            r5 = r11
            r6 = r2
            r7 = r1
            r8 = r0
            r4.<init>(r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.search_pugc.bean.UGCPager.<init>(boolean, java.lang.String, java.lang.String, int, long, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
