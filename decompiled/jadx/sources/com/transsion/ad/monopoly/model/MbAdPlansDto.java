package com.transsion.ad.monopoly.model;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0014\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0015\u001a\u00020\u0016J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u0016HÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\u0016R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000b¨\u0006\""}, d2 = {"Lcom/transsion/ad/monopoly/model/MbAdPlansDto;", "Landroid/os/Parcelable;", "code", "", "data", "Lcom/transsion/ad/monopoly/model/MbAdPlansBean;", "message", "reason", "<init>", "(Ljava/lang/String;Lcom/transsion/ad/monopoly/model/MbAdPlansBean;Ljava/lang/String;Ljava/lang/String;)V", "getCode", "()Ljava/lang/String;", "getData", "()Lcom/transsion/ad/monopoly/model/MbAdPlansBean;", "getMessage", "getReason", "component1", "component2", "component3", "component4", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "lib_ad_gpRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class MbAdPlansDto implements Parcelable {
    public static final Parcelable.Creator<MbAdPlansDto> CREATOR = new a();
    private final String code;
    private final MbAdPlansBean data;
    private final String message;
    private final String reason;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final MbAdPlansDto createFromParcel(Parcel parcel) {
            MbAdPlansBean mbAdPlansBean;
            Intrinsics.h(parcel, "parcel");
            String readString = parcel.readString();
            if (parcel.readInt() == 0) {
                mbAdPlansBean = null;
            } else {
                mbAdPlansBean = MbAdPlansBean.CREATOR.createFromParcel(parcel);
            }
            return new MbAdPlansDto(readString, mbAdPlansBean, parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final MbAdPlansDto[] newArray(int i11) {
            return new MbAdPlansDto[i11];
        }
    }

    public MbAdPlansDto() {
        this((String) null, (MbAdPlansBean) null, (String) null, (String) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ MbAdPlansDto copy$default(MbAdPlansDto mbAdPlansDto, String str, MbAdPlansBean mbAdPlansBean, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = mbAdPlansDto.code;
        }
        if ((i11 & 2) != 0) {
            mbAdPlansBean = mbAdPlansDto.data;
        }
        if ((i11 & 4) != 0) {
            str2 = mbAdPlansDto.message;
        }
        if ((i11 & 8) != 0) {
            str3 = mbAdPlansDto.reason;
        }
        return mbAdPlansDto.copy(str, mbAdPlansBean, str2, str3);
    }

    public final String component1() {
        return this.code;
    }

    public final MbAdPlansBean component2() {
        return this.data;
    }

    public final String component3() {
        return this.message;
    }

    public final String component4() {
        return this.reason;
    }

    public final MbAdPlansDto copy(String str, MbAdPlansBean mbAdPlansBean, String str2, String str3) {
        return new MbAdPlansDto(str, mbAdPlansBean, str2, str3);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MbAdPlansDto)) {
            return false;
        }
        MbAdPlansDto mbAdPlansDto = (MbAdPlansDto) obj;
        if (Intrinsics.c(this.code, mbAdPlansDto.code) && Intrinsics.c(this.data, mbAdPlansDto.data) && Intrinsics.c(this.message, mbAdPlansDto.message) && Intrinsics.c(this.reason, mbAdPlansDto.reason)) {
            return true;
        }
        return false;
    }

    public final String getCode() {
        return this.code;
    }

    public final MbAdPlansBean getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public final String getReason() {
        return this.reason;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        String str = this.code;
        int i14 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i15 = i11 * 31;
        MbAdPlansBean mbAdPlansBean = this.data;
        if (mbAdPlansBean == null) {
            i12 = 0;
        } else {
            i12 = mbAdPlansBean.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        String str2 = this.message;
        if (str2 == null) {
            i13 = 0;
        } else {
            i13 = str2.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        String str3 = this.reason;
        if (str3 != null) {
            i14 = str3.hashCode();
        }
        return i17 + i14;
    }

    public String toString() {
        String str = this.code;
        MbAdPlansBean mbAdPlansBean = this.data;
        String str2 = this.message;
        String str3 = this.reason;
        return "MbAdPlansDto(code=" + str + ", data=" + mbAdPlansBean + ", message=" + str2 + ", reason=" + str3 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.code);
        MbAdPlansBean mbAdPlansBean = this.data;
        if (mbAdPlansBean == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            mbAdPlansBean.writeToParcel(parcel, i11);
        }
        parcel.writeString(this.message);
        parcel.writeString(this.reason);
    }

    public MbAdPlansDto(String str, MbAdPlansBean mbAdPlansBean, String str2, String str3) {
        this.code = str;
        this.data = mbAdPlansBean;
        this.message = str2;
        this.reason = str3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MbAdPlansDto(String str, MbAdPlansBean mbAdPlansBean, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : mbAdPlansBean, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : str3);
    }
}
