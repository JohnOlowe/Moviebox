package com.transsion.member.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0006\u0010\u0019\u001a\u00020\u0005J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u001cHÖ\u0003J\t\u0010\u001d\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001e\u001a\u00020\u0007HÖ\u0001J\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u0005R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0002\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\u00020\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006$"}, d2 = {"Lcom/transsion/member/bean/MemberBriefInfo;", "Landroid/os/Parcelable;", "isActive", "", "memberType", "", "expiryDate", "", "<init>", "(ZILjava/lang/String;)V", "()Z", "setActive", "(Z)V", "getMemberType", "()I", "setMemberType", "(I)V", "getExpiryDate", "()Ljava/lang/String;", "setExpiryDate", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Member_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MemberBriefInfo implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<MemberBriefInfo> CREATOR = new a();
    private String expiryDate;
    private boolean isActive;
    private int memberType;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final MemberBriefInfo createFromParcel(Parcel parcel) {
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            return new MemberBriefInfo(z10, parcel.readInt(), parcel.readString());
        }

        /* renamed from: b */
        public final MemberBriefInfo[] newArray(int i11) {
            return new MemberBriefInfo[i11];
        }
    }

    public MemberBriefInfo(boolean z10, int i11, String str) {
        Intrinsics.h(str, "expiryDate");
        this.isActive = z10;
        this.memberType = i11;
        this.expiryDate = str;
    }

    public static /* synthetic */ MemberBriefInfo copy$default(MemberBriefInfo memberBriefInfo, boolean z10, int i11, String str, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            z10 = memberBriefInfo.isActive;
        }
        if ((i12 & 2) != 0) {
            i11 = memberBriefInfo.memberType;
        }
        if ((i12 & 4) != 0) {
            str = memberBriefInfo.expiryDate;
        }
        return memberBriefInfo.copy(z10, i11, str);
    }

    public final boolean component1() {
        return this.isActive;
    }

    public final int component2() {
        return this.memberType;
    }

    public final String component3() {
        return this.expiryDate;
    }

    public final MemberBriefInfo copy(boolean z10, int i11, String str) {
        Intrinsics.h(str, "expiryDate");
        return new MemberBriefInfo(z10, i11, str);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberBriefInfo)) {
            return false;
        }
        MemberBriefInfo memberBriefInfo = (MemberBriefInfo) obj;
        if (this.isActive == memberBriefInfo.isActive && this.memberType == memberBriefInfo.memberType && Intrinsics.c(this.expiryDate, memberBriefInfo.expiryDate)) {
            return true;
        }
        return false;
    }

    public final String getExpiryDate() {
        return this.expiryDate;
    }

    public final int getMemberType() {
        return this.memberType;
    }

    public int hashCode() {
        return (((e.a(this.isActive) * 31) + this.memberType) * 31) + this.expiryDate.hashCode();
    }

    public final boolean isActive() {
        return this.isActive;
    }

    public final void setActive(boolean z10) {
        this.isActive = z10;
    }

    public final void setExpiryDate(String str) {
        Intrinsics.h(str, "<set-?>");
        this.expiryDate = str;
    }

    public final void setMemberType(int i11) {
        this.memberType = i11;
    }

    public String toString() {
        boolean z10 = this.isActive;
        int i11 = this.memberType;
        String str = this.expiryDate;
        return "MemberBriefInfo(isActive=" + z10 + ", memberType=" + i11 + ", expiryDate=" + str + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeInt(this.isActive ? 1 : 0);
        parcel.writeInt(this.memberType);
        parcel.writeString(this.expiryDate);
    }
}
