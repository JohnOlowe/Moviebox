package com.transsion.baselib.db.download;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\fJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\fJ>\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0006\u0010\u001e\u001a\u00020\u0004J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\"HÖ\u0003J\t\u0010#\u001a\u00020\u0004HÖ\u0001J\t\u0010$\u001a\u00020\u0006HÖ\u0001J\u0016\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020\u0004R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0014\u0010\f\"\u0004\b\u0015\u0010\u000eR\u001e\u0010\b\u001a\u0004\u0018\u00010\u0004X\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u0016\u0010\f\"\u0004\b\u0017\u0010\u000e¨\u0006*"}, d2 = {"Lcom/transsion/baselib/db/download/VipInfo;", "Landroid/os/Parcelable;", "Ljava/io/Serializable;", "requireMemberType", "", "memberIcon", "", "previewSeconds", "freeEpisodeCount", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)V", "getRequireMemberType", "()Ljava/lang/Integer;", "setRequireMemberType", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getMemberIcon", "()Ljava/lang/String;", "setMemberIcon", "(Ljava/lang/String;)V", "getPreviewSeconds", "setPreviewSeconds", "getFreeEpisodeCount", "setFreeEpisodeCount", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/transsion/baselib/db/download/VipInfo;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class VipInfo implements Parcelable, Serializable {
    public static final Parcelable.Creator<VipInfo> CREATOR = new a();
    private Integer freeEpisodeCount;
    private String memberIcon;
    private Integer previewSeconds;
    private Integer requireMemberType;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final VipInfo createFromParcel(Parcel parcel) {
            Integer num;
            Integer num2;
            Intrinsics.h(parcel, "parcel");
            Integer num3 = null;
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            String readString = parcel.readString();
            if (parcel.readInt() == 0) {
                num2 = null;
            } else {
                num2 = Integer.valueOf(parcel.readInt());
            }
            if (parcel.readInt() != 0) {
                num3 = Integer.valueOf(parcel.readInt());
            }
            return new VipInfo(num, readString, num2, num3);
        }

        /* renamed from: b */
        public final VipInfo[] newArray(int i11) {
            return new VipInfo[i11];
        }
    }

    public VipInfo(Integer num, String str, Integer num2, Integer num3) {
        this.requireMemberType = num;
        this.memberIcon = str;
        this.previewSeconds = num2;
        this.freeEpisodeCount = num3;
    }

    public static /* synthetic */ VipInfo copy$default(VipInfo vipInfo, Integer num, String str, Integer num2, Integer num3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = vipInfo.requireMemberType;
        }
        if ((i11 & 2) != 0) {
            str = vipInfo.memberIcon;
        }
        if ((i11 & 4) != 0) {
            num2 = vipInfo.previewSeconds;
        }
        if ((i11 & 8) != 0) {
            num3 = vipInfo.freeEpisodeCount;
        }
        return vipInfo.copy(num, str, num2, num3);
    }

    public final Integer component1() {
        return this.requireMemberType;
    }

    public final String component2() {
        return this.memberIcon;
    }

    public final Integer component3() {
        return this.previewSeconds;
    }

    public final Integer component4() {
        return this.freeEpisodeCount;
    }

    public final VipInfo copy(Integer num, String str, Integer num2, Integer num3) {
        return new VipInfo(num, str, num2, num3);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof VipInfo)) {
            return false;
        }
        VipInfo vipInfo = (VipInfo) obj;
        if (Intrinsics.c(this.requireMemberType, vipInfo.requireMemberType) && Intrinsics.c(this.memberIcon, vipInfo.memberIcon) && Intrinsics.c(this.previewSeconds, vipInfo.previewSeconds) && Intrinsics.c(this.freeEpisodeCount, vipInfo.freeEpisodeCount)) {
            return true;
        }
        return false;
    }

    public final Integer getFreeEpisodeCount() {
        return this.freeEpisodeCount;
    }

    public final String getMemberIcon() {
        return this.memberIcon;
    }

    public final Integer getPreviewSeconds() {
        return this.previewSeconds;
    }

    public final Integer getRequireMemberType() {
        return this.requireMemberType;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        Integer num = this.requireMemberType;
        int i14 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int i15 = i11 * 31;
        String str = this.memberIcon;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        Integer num2 = this.previewSeconds;
        if (num2 == null) {
            i13 = 0;
        } else {
            i13 = num2.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        Integer num3 = this.freeEpisodeCount;
        if (num3 != null) {
            i14 = num3.hashCode();
        }
        return i17 + i14;
    }

    public final void setFreeEpisodeCount(Integer num) {
        this.freeEpisodeCount = num;
    }

    public final void setMemberIcon(String str) {
        this.memberIcon = str;
    }

    public final void setPreviewSeconds(Integer num) {
        this.previewSeconds = num;
    }

    public final void setRequireMemberType(Integer num) {
        this.requireMemberType = num;
    }

    public String toString() {
        Integer num = this.requireMemberType;
        String str = this.memberIcon;
        Integer num2 = this.previewSeconds;
        Integer num3 = this.freeEpisodeCount;
        return "VipInfo(requireMemberType=" + num + ", memberIcon=" + str + ", previewSeconds=" + num2 + ", freeEpisodeCount=" + num3 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        Integer num = this.requireMemberType;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.memberIcon);
        Integer num2 = this.previewSeconds;
        if (num2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num2.intValue());
        }
        Integer num3 = this.freeEpisodeCount;
        if (num3 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(num3.intValue());
    }
}
