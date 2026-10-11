/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.s;
import androidx.compose.foundation.e;
import com.transsion.baselib.db.download.VipInfo;
import com.transsion.moviedetailapi.bean.DownloadResolutionItem$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadResolutionItem
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private long averageSize;
    private transient boolean isSelected;
    private int requireMemberType;
    private int resolution;
    private VipInfo vipInfo;

    static {
        DownloadResolutionItem$a downloadResolutionItem$a = new DownloadResolutionItem$a();
        CREATOR = downloadResolutionItem$a;
    }

    public DownloadResolutionItem(int n8, long l8, boolean bl, int n9, VipInfo vipInfo) {
        this.resolution = n8;
        this.averageSize = l8;
        this.isSelected = bl;
        this.requireMemberType = n9;
        this.vipInfo = vipInfo;
    }

    /*
     * WARNING - void declaration
     */
    public /* synthetic */ DownloadResolutionItem(int n8, long l8, boolean bl, int n9, VipInfo vipInfo, int n10, DefaultConstructorMarker defaultConstructorMarker) {
        void var5_6;
        VipInfo vipInfo2;
        boolean bl2;
        void var7_8;
        int n11 = var7_8 & 4;
        if (n11 != 0) {
            bl2 = false;
        }
        void var10_11 = bl2;
        int n12 = var7_8 & 0x10;
        if (n12 != 0) {
            vipInfo2 = null;
        }
        this(n8, l8, (boolean)var10_11, (int)var5_6, vipInfo2);
    }

    public static /* synthetic */ DownloadResolutionItem copy$default(DownloadResolutionItem downloadResolutionItem, int n8, long l8, boolean bl, int n9, VipInfo vipInfo, int n10, Object object) {
        int n11 = n10 & 1;
        if (n11) {
            n8 = downloadResolutionItem.resolution;
        }
        if (n11 = n10 & 2) {
            l8 = downloadResolutionItem.averageSize;
        }
        long l9 = l8;
        int n12 = n10 & 4;
        if (n12 != 0) {
            bl = downloadResolutionItem.isSelected;
        }
        n11 = bl ? 1 : 0;
        n12 = n10 & 8;
        if (n12 != 0) {
            n9 = downloadResolutionItem.requireMemberType;
        }
        int n13 = n9;
        n12 = n10 & 0x10;
        if (n12 != 0) {
            vipInfo = downloadResolutionItem.vipInfo;
        }
        n10 = n13;
        return downloadResolutionItem.copy(n8, l9, n11 != 0, n13, vipInfo);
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

    public final DownloadResolutionItem copy(int n8, long l8, boolean bl, int n9, VipInfo vipInfo) {
        DownloadResolutionItem downloadResolutionItem = new DownloadResolutionItem(n8, l8, bl, n9, vipInfo);
        return downloadResolutionItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof DownloadResolutionItem;
        if (n8 == 0) {
            return false;
        }
        object = (DownloadResolutionItem)object;
        n8 = this.resolution;
        int n9 = ((DownloadResolutionItem)object).resolution;
        if (n8 != n9) {
            return false;
        }
        long l8 = this.averageSize;
        long l9 = ((DownloadResolutionItem)object).averageSize;
        long l10 = l8 - l9;
        n8 = l10 == 0L ? 0 : (l10 < 0L ? -1 : 1);
        if (n8 != 0) {
            return false;
        }
        n8 = this.isSelected ? 1 : 0;
        n9 = ((DownloadResolutionItem)object).isSelected ? 1 : 0;
        if (n8 != n9) {
            return false;
        }
        n8 = this.requireMemberType;
        n9 = ((DownloadResolutionItem)object).requireMemberType;
        if (n8 != n9) {
            return false;
        }
        VipInfo vipInfo = this.vipInfo;
        object = ((DownloadResolutionItem)object).vipInfo;
        boolean bl2 = Intrinsics.c(vipInfo, object);
        if (!bl2) {
            return false;
        }
        return bl;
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
        int n8 = this.resolution * 31;
        long l8 = this.averageSize;
        int n9 = s.a(l8);
        n8 = (n8 + n9) * 31;
        n9 = e.a(this.isSelected);
        n8 = (n8 + n9) * 31;
        n9 = this.requireMemberType;
        n8 = (n8 + n9) * 31;
        VipInfo vipInfo = this.vipInfo;
        if (vipInfo == null) {
            n9 = 0;
            vipInfo = null;
        } else {
            n9 = vipInfo.hashCode();
        }
        return n8 + n9;
    }

    public final boolean isSelected() {
        return this.isSelected;
    }

    public final void setAverageSize(long l8) {
        this.averageSize = l8;
    }

    public final void setRequireMemberType(int n8) {
        this.requireMemberType = n8;
    }

    public final void setResolution(int n8) {
        this.resolution = n8;
    }

    public final void setSelected(boolean bl) {
        this.isSelected = bl;
    }

    public final void setVipInfo(VipInfo vipInfo) {
        this.vipInfo = vipInfo;
    }

    public String toString() {
        int n8 = this.resolution;
        long l8 = this.averageSize;
        boolean bl = this.isSelected;
        int n9 = this.requireMemberType;
        VipInfo vipInfo = this.vipInfo;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DownloadResolutionItem(resolution=");
        stringBuilder.append(n8);
        stringBuilder.append(", averageSize=");
        stringBuilder.append(l8);
        stringBuilder.append(", isSelected=");
        stringBuilder.append(bl);
        stringBuilder.append(", requireMemberType=");
        stringBuilder.append(n9);
        stringBuilder.append(", vipInfo=");
        stringBuilder.append(vipInfo);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        int n9 = this.resolution;
        parcel.writeInt(n9);
        long l8 = this.averageSize;
        parcel.writeLong(l8);
        n9 = this.isSelected ? 1 : 0;
        parcel.writeInt(n9);
        n9 = this.requireMemberType;
        parcel.writeInt(n9);
        VipInfo vipInfo = this.vipInfo;
        parcel.writeParcelable(vipInfo, n8);
    }
}

