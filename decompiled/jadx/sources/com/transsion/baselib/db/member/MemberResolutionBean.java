package com.transsion.baselib.db.member;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B;\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0005HÆ\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0012JD\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0006\u0010\u001e\u001a\u00020\u0005J\u0013\u0010\u001f\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010!HÖ\u0003J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\u0016\u0010$\u001a\u00020%2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001e\u0010\t\u001a\u0004\u0018\u00010\bX\u000e¢\u0006\u0010\n\u0002\u0010\u0015\u001a\u0004\b\t\u0010\u0012\"\u0004\b\u0016\u0010\u0014¨\u0006)"}, d2 = {"Lcom/transsion/baselib/db/member/MemberResolutionBean;", "Landroid/os/Parcelable;", "subjectId", "", "ep", "", "se", "vipResolutionTip", "", "isUnlock", "<init>", "(Ljava/lang/String;IILjava/lang/Boolean;Ljava/lang/Boolean;)V", "getSubjectId", "()Ljava/lang/String;", "getEp", "()I", "getSe", "getVipResolutionTip", "()Ljava/lang/Boolean;", "setVipResolutionTip", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "setUnlock", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;IILjava/lang/Boolean;Ljava/lang/Boolean;)Lcom/transsion/baselib/db/member/MemberResolutionBean;", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "BaseLib_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class MemberResolutionBean implements Parcelable {
    public static final Parcelable.Creator<MemberResolutionBean> CREATOR = new a();

    /* renamed from: ep  reason: collision with root package name */
    private final int f52324ep;
    private Boolean isUnlock;

    /* renamed from: se  reason: collision with root package name */
    private final int f52325se;
    private final String subjectId;
    private Boolean vipResolutionTip;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final MemberResolutionBean createFromParcel(Parcel parcel) {
            Boolean bool;
            Boolean bool2;
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            int readInt = parcel.readInt();
            int readInt2 = parcel.readInt();
            boolean z11 = false;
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
                bool2 = null;
            } else {
                if (parcel.readInt() != 0) {
                    z11 = true;
                }
                bool2 = Boolean.valueOf(z11);
            }
            return new MemberResolutionBean(readString, readInt, readInt2, bool, bool2);
        }

        /* renamed from: b */
        public final MemberResolutionBean[] newArray(int i11) {
            return new MemberResolutionBean[i11];
        }
    }

    public MemberResolutionBean(String str, int i11, int i12, Boolean bool, Boolean bool2) {
        Intrinsics.h(str, "subjectId");
        this.subjectId = str;
        this.f52324ep = i11;
        this.f52325se = i12;
        this.vipResolutionTip = bool;
        this.isUnlock = bool2;
    }

    public static /* synthetic */ MemberResolutionBean copy$default(MemberResolutionBean memberResolutionBean, String str, int i11, int i12, Boolean bool, Boolean bool2, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            str = memberResolutionBean.subjectId;
        }
        if ((i13 & 2) != 0) {
            i11 = memberResolutionBean.f52324ep;
        }
        int i14 = i11;
        if ((i13 & 4) != 0) {
            i12 = memberResolutionBean.f52325se;
        }
        int i15 = i12;
        if ((i13 & 8) != 0) {
            bool = memberResolutionBean.vipResolutionTip;
        }
        Boolean bool3 = bool;
        if ((i13 & 16) != 0) {
            bool2 = memberResolutionBean.isUnlock;
        }
        return memberResolutionBean.copy(str, i14, i15, bool3, bool2);
    }

    public final String component1() {
        return this.subjectId;
    }

    public final int component2() {
        return this.f52324ep;
    }

    public final int component3() {
        return this.f52325se;
    }

    public final Boolean component4() {
        return this.vipResolutionTip;
    }

    public final Boolean component5() {
        return this.isUnlock;
    }

    public final MemberResolutionBean copy(String str, int i11, int i12, Boolean bool, Boolean bool2) {
        Intrinsics.h(str, "subjectId");
        return new MemberResolutionBean(str, i11, i12, bool, bool2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MemberResolutionBean)) {
            return false;
        }
        MemberResolutionBean memberResolutionBean = (MemberResolutionBean) obj;
        if (Intrinsics.c(this.subjectId, memberResolutionBean.subjectId) && this.f52324ep == memberResolutionBean.f52324ep && this.f52325se == memberResolutionBean.f52325se && Intrinsics.c(this.vipResolutionTip, memberResolutionBean.vipResolutionTip) && Intrinsics.c(this.isUnlock, memberResolutionBean.isUnlock)) {
            return true;
        }
        return false;
    }

    public final int getEp() {
        return this.f52324ep;
    }

    public final int getSe() {
        return this.f52325se;
    }

    public final String getSubjectId() {
        return this.subjectId;
    }

    public final Boolean getVipResolutionTip() {
        return this.vipResolutionTip;
    }

    public int hashCode() {
        int i11;
        int hashCode = ((((this.subjectId.hashCode() * 31) + this.f52324ep) * 31) + this.f52325se) * 31;
        Boolean bool = this.vipResolutionTip;
        int i12 = 0;
        if (bool == null) {
            i11 = 0;
        } else {
            i11 = bool.hashCode();
        }
        int i13 = (hashCode + i11) * 31;
        Boolean bool2 = this.isUnlock;
        if (bool2 != null) {
            i12 = bool2.hashCode();
        }
        return i13 + i12;
    }

    public final Boolean isUnlock() {
        return this.isUnlock;
    }

    public final void setUnlock(Boolean bool) {
        this.isUnlock = bool;
    }

    public final void setVipResolutionTip(Boolean bool) {
        this.vipResolutionTip = bool;
    }

    public String toString() {
        String str = this.subjectId;
        int i11 = this.f52324ep;
        int i12 = this.f52325se;
        Boolean bool = this.vipResolutionTip;
        Boolean bool2 = this.isUnlock;
        return "MemberResolutionBean(subjectId=" + str + ", ep=" + i11 + ", se=" + i12 + ", vipResolutionTip=" + bool + ", isUnlock=" + bool2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.subjectId);
        parcel.writeInt(this.f52324ep);
        parcel.writeInt(this.f52325se);
        Boolean bool = this.vipResolutionTip;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.isUnlock;
        if (bool2 == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(bool2.booleanValue() ? 1 : 0);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MemberResolutionBean(String str, int i11, int i12, Boolean bool, Boolean bool2, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i13 & 2) != 0 ? 0 : i11, (i13 & 4) != 0 ? 0 : i12, (i13 & 8) != 0 ? Boolean.FALSE : bool, (i13 & 16) != 0 ? Boolean.FALSE : bool2);
    }
}
