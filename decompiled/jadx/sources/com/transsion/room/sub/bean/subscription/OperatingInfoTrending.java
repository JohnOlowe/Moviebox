package com.transsion.room.sub.bean.subscription;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÆ\u0003J+\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0006\u0010\u0017\u001a\u00020\u0006J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0006R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006#"}, d2 = {"Lcom/transsion/room/sub/bean/subscription/OperatingInfoTrending;", "Landroid/os/Parcelable;", "tag", "", "appointmentDate", "appointmentCnt", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;I)V", "getTag", "()Ljava/lang/String;", "setTag", "(Ljava/lang/String;)V", "getAppointmentDate", "setAppointmentDate", "getAppointmentCnt", "()I", "setAppointmentCnt", "(I)V", "component1", "component2", "component3", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Room_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class OperatingInfoTrending implements Parcelable {
    public static final Parcelable.Creator<OperatingInfoTrending> CREATOR = new a();
    private int appointmentCnt;
    private String appointmentDate;
    private String tag;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final OperatingInfoTrending createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new OperatingInfoTrending(parcel.readString(), parcel.readString(), parcel.readInt());
        }

        /* renamed from: b */
        public final OperatingInfoTrending[] newArray(int i11) {
            return new OperatingInfoTrending[i11];
        }
    }

    public OperatingInfoTrending() {
        this((String) null, (String) null, 0, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ OperatingInfoTrending copy$default(OperatingInfoTrending operatingInfoTrending, String str, String str2, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = operatingInfoTrending.tag;
        }
        if ((i12 & 2) != 0) {
            str2 = operatingInfoTrending.appointmentDate;
        }
        if ((i12 & 4) != 0) {
            i11 = operatingInfoTrending.appointmentCnt;
        }
        return operatingInfoTrending.copy(str, str2, i11);
    }

    public final String component1() {
        return this.tag;
    }

    public final String component2() {
        return this.appointmentDate;
    }

    public final int component3() {
        return this.appointmentCnt;
    }

    public final OperatingInfoTrending copy(String str, String str2, int i11) {
        return new OperatingInfoTrending(str, str2, i11);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OperatingInfoTrending)) {
            return false;
        }
        OperatingInfoTrending operatingInfoTrending = (OperatingInfoTrending) obj;
        if (Intrinsics.c(this.tag, operatingInfoTrending.tag) && Intrinsics.c(this.appointmentDate, operatingInfoTrending.appointmentDate) && this.appointmentCnt == operatingInfoTrending.appointmentCnt) {
            return true;
        }
        return false;
    }

    public final int getAppointmentCnt() {
        return this.appointmentCnt;
    }

    public final String getAppointmentDate() {
        return this.appointmentDate;
    }

    public final String getTag() {
        return this.tag;
    }

    public int hashCode() {
        int i11;
        String str = this.tag;
        int i12 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i13 = i11 * 31;
        String str2 = this.appointmentDate;
        if (str2 != null) {
            i12 = str2.hashCode();
        }
        return ((i13 + i12) * 31) + this.appointmentCnt;
    }

    public final void setAppointmentCnt(int i11) {
        this.appointmentCnt = i11;
    }

    public final void setAppointmentDate(String str) {
        this.appointmentDate = str;
    }

    public final void setTag(String str) {
        this.tag = str;
    }

    public String toString() {
        String str = this.tag;
        String str2 = this.appointmentDate;
        int i11 = this.appointmentCnt;
        return "OperatingInfoTrending(tag=" + str + ", appointmentDate=" + str2 + ", appointmentCnt=" + i11 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.tag);
        parcel.writeString(this.appointmentDate);
        parcel.writeInt(this.appointmentCnt);
    }

    public OperatingInfoTrending(String str, String str2, int i11) {
        this.tag = str;
        this.appointmentDate = str2;
        this.appointmentCnt = i11;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OperatingInfoTrending(String str, String str2, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? null : str, (i12 & 2) != 0 ? null : str2, (i12 & 4) != 0 ? 0 : i11);
    }
}
