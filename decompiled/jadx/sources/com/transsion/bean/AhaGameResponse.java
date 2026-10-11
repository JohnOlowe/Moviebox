package com.transsion.bean;

import android.os.Parcel;
import android.os.Parcelable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0006\u0010\u001c\u001a\u00020\u0003J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0003R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006("}, d2 = {"Lcom/transsion/bean/AhaGameResponse;", "Landroid/os/Parcelable;", "code", "", "message", "", "data", "Lcom/transsion/bean/AhaGameData;", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/transsion/bean/AhaGameData;)V", "getCode", "()Ljava/lang/Integer;", "setCode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "getData", "()Lcom/transsion/bean/AhaGameData;", "setData", "(Lcom/transsion/bean/AhaGameData;)V", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/transsion/bean/AhaGameData;)Lcom/transsion/bean/AhaGameResponse;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "CommercializationApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public final class AhaGameResponse implements Parcelable {
    public static final Parcelable.Creator<AhaGameResponse> CREATOR = new a();
    private Integer code;
    private AhaGameData data;
    private String message;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final AhaGameResponse createFromParcel(Parcel parcel) {
            Integer num;
            Intrinsics.h(parcel, "parcel");
            AhaGameData ahaGameData = null;
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            String readString = parcel.readString();
            if (parcel.readInt() != 0) {
                ahaGameData = AhaGameData.CREATOR.createFromParcel(parcel);
            }
            return new AhaGameResponse(num, readString, ahaGameData);
        }

        /* renamed from: b */
        public final AhaGameResponse[] newArray(int i11) {
            return new AhaGameResponse[i11];
        }
    }

    public AhaGameResponse(Integer num, String str, AhaGameData ahaGameData) {
        this.code = num;
        this.message = str;
        this.data = ahaGameData;
    }

    public static /* synthetic */ AhaGameResponse copy$default(AhaGameResponse ahaGameResponse, Integer num, String str, AhaGameData ahaGameData, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = ahaGameResponse.code;
        }
        if ((i11 & 2) != 0) {
            str = ahaGameResponse.message;
        }
        if ((i11 & 4) != 0) {
            ahaGameData = ahaGameResponse.data;
        }
        return ahaGameResponse.copy(num, str, ahaGameData);
    }

    public final Integer component1() {
        return this.code;
    }

    public final String component2() {
        return this.message;
    }

    public final AhaGameData component3() {
        return this.data;
    }

    public final AhaGameResponse copy(Integer num, String str, AhaGameData ahaGameData) {
        return new AhaGameResponse(num, str, ahaGameData);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AhaGameResponse)) {
            return false;
        }
        AhaGameResponse ahaGameResponse = (AhaGameResponse) obj;
        if (Intrinsics.c(this.code, ahaGameResponse.code) && Intrinsics.c(this.message, ahaGameResponse.message) && Intrinsics.c(this.data, ahaGameResponse.data)) {
            return true;
        }
        return false;
    }

    public final Integer getCode() {
        return this.code;
    }

    public final AhaGameData getData() {
        return this.data;
    }

    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int i11;
        int i12;
        Integer num = this.code;
        int i13 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int i14 = i11 * 31;
        String str = this.message;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i15 = (i14 + i12) * 31;
        AhaGameData ahaGameData = this.data;
        if (ahaGameData != null) {
            i13 = ahaGameData.hashCode();
        }
        return i15 + i13;
    }

    public final void setCode(Integer num) {
        this.code = num;
    }

    public final void setData(AhaGameData ahaGameData) {
        this.data = ahaGameData;
    }

    public final void setMessage(String str) {
        this.message = str;
    }

    public String toString() {
        Integer num = this.code;
        String str = this.message;
        AhaGameData ahaGameData = this.data;
        return "AhaGameResponse(code=" + num + ", message=" + str + ", data=" + ahaGameData + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        Integer num = this.code;
        if (num == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(num.intValue());
        }
        parcel.writeString(this.message);
        AhaGameData ahaGameData = this.data;
        if (ahaGameData == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        ahaGameData.writeToParcel(parcel, i11);
    }
}
