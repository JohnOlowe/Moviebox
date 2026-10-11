package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.collection.s;
import androidx.compose.foundation.e;
import com.transsion.baselib.db.download.VipInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\nHÆ\u0003J=\u0010#\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0006\u0010$\u001a\u00020\u0003J\u0013\u0010%\u001a\u00020\u00072\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0003R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\b\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000e\"\u0004\b\u0019\u0010\u0010R\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u00060"}, d2 = {"Lcom/transsion/moviedetailapi/bean/DownloadResolutionItem;", "Landroid/os/Parcelable;", "resolution", "", "averageSize", "", "isSelected", "", "requireMemberType", "vipInfo", "Lcom/transsion/baselib/db/download/VipInfo;", "<init>", "(IJZILcom/transsion/baselib/db/download/VipInfo;)V", "getResolution", "()I", "setResolution", "(I)V", "getAverageSize", "()J", "setAverageSize", "(J)V", "()Z", "setSelected", "(Z)V", "getRequireMemberType", "setRequireMemberType", "getVipInfo", "()Lcom/transsion/baselib/db/download/VipInfo;", "setVipInfo", "(Lcom/transsion/baselib/db/download/VipInfo;)V", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "MovieDetailApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class DownloadResolutionItem implements Parcelable {
    public static final Parcelable.Creator<DownloadResolutionItem> CREATOR = new a();
    private long averageSize;
    private transient boolean isSelected;
    private int requireMemberType;
    private int resolution;
    private VipInfo vipInfo;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final DownloadResolutionItem createFromParcel(Parcel parcel) {
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            int readInt = parcel.readInt();
            long readLong = parcel.readLong();
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            return new DownloadResolutionItem(readInt, readLong, z10, parcel.readInt(), (VipInfo) parcel.readParcelable(DownloadResolutionItem.class.getClassLoader()));
        }

        /* renamed from: b */
        public final DownloadResolutionItem[] newArray(int i11) {
            return new DownloadResolutionItem[i11];
        }
    }

    public DownloadResolutionItem(int i11, long j11, boolean z10, int i12, VipInfo vipInfo2) {
        this.resolution = i11;
        this.averageSize = j11;
        this.isSelected = z10;
        this.requireMemberType = i12;
        this.vipInfo = vipInfo2;
    }

    public static /* synthetic */ DownloadResolutionItem copy$default(DownloadResolutionItem downloadResolutionItem, int i11, long j11, boolean z10, int i12, VipInfo vipInfo2, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = downloadResolutionItem.resolution;
        }
        if ((i13 & 2) != 0) {
            j11 = downloadResolutionItem.averageSize;
        }
        long j12 = j11;
        if ((i13 & 4) != 0) {
            z10 = downloadResolutionItem.isSelected;
        }
        boolean z11 = z10;
        if ((i13 & 8) != 0) {
            i12 = downloadResolutionItem.requireMemberType;
        }
        int i14 = i12;
        if ((i13 & 16) != 0) {
            vipInfo2 = downloadResolutionItem.vipInfo;
        }
        return downloadResolutionItem.copy(i11, j12, z11, i14, vipInfo2);
    }

    public final int component1() {
        return this.resolution;
    }

    public final long component2() {
        return this.averageSize;
    }

    public final boolean component3() {
        return this.isSelected;
    }

    public final int component4() {
        return this.requireMemberType;
    }

    public final VipInfo component5() {
        return this.vipInfo;
    }

    public final DownloadResolutionItem copy(int i11, long j11, boolean z10, int i12, VipInfo vipInfo2) {
        return new DownloadResolutionItem(i11, j11, z10, i12, vipInfo2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DownloadResolutionItem)) {
            return false;
        }
        DownloadResolutionItem downloadResolutionItem = (DownloadResolutionItem) obj;
        if (this.resolution == downloadResolutionItem.resolution && this.averageSize == downloadResolutionItem.averageSize && this.isSelected == downloadResolutionItem.isSelected && this.requireMemberType == downloadResolutionItem.requireMemberType && Intrinsics.c(this.vipInfo, downloadResolutionItem.vipInfo)) {
            return true;
        }
        return false;
    }

    public final long getAverageSize() {
        return this.averageSize;
    }

    public final int getRequireMemberType() {
        return this.requireMemberType;
    }

    public final int getResolution() {
        return this.resolution;
    }

    public final VipInfo getVipInfo() {
        return this.vipInfo;
    }

    public int hashCode() {
        int i11;
        int a11 = ((((((this.resolution * 31) + s.a(this.averageSize)) * 31) + e.a(this.isSelected)) * 31) + this.requireMemberType) * 31;
        VipInfo vipInfo2 = this.vipInfo;
        if (vipInfo2 == null) {
            i11 = 0;
        } else {
            i11 = vipInfo2.hashCode();
        }
        return a11 + i11;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setAverageSize(long j11) {
        this.averageSize = j11;
    }

    public final void setRequireMemberType(int i11) {
        this.requireMemberType = i11;
    }

    public final void setResolution(int i11) {
        this.resolution = i11;
    }

    public final void setSelected(boolean z10) {
        this.isSelected = z10;
    }

    public final void setVipInfo(VipInfo vipInfo2) {
        this.vipInfo = vipInfo2;
    }

    public String toString() {
        int i11 = this.resolution;
        long j11 = this.averageSize;
        boolean z10 = this.isSelected;
        int i12 = this.requireMemberType;
        VipInfo vipInfo2 = this.vipInfo;
        return "DownloadResolutionItem(resolution=" + i11 + ", averageSize=" + j11 + ", isSelected=" + z10 + ", requireMemberType=" + i12 + ", vipInfo=" + vipInfo2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeInt(this.resolution);
        parcel.writeLong(this.averageSize);
        parcel.writeInt(this.isSelected ? 1 : 0);
        parcel.writeInt(this.requireMemberType);
        parcel.writeParcelable(this.vipInfo, i11);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ DownloadResolutionItem(int i11, long j11, boolean z10, int i12, VipInfo vipInfo2, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, j11, (i13 & 4) != 0 ? false : z10, i12, (i13 & 16) != 0 ? null : vipInfo2);
    }
}
