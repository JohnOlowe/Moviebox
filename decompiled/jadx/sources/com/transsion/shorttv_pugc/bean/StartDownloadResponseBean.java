package com.transsion.shorttv_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u0013\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0007J\u001a\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\fJ\u0006\u0010\r\u001a\u00020\u0003J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\u0016\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0003R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\t\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u001a"}, d2 = {"Lcom/transsion/shorttv_pugc/bean/StartDownloadResponseBean;", "Landroid/os/Parcelable;", "nextDlType", "", "<init>", "(Ljava/lang/Integer;)V", "getNextDlType", "()Ljava/lang/Integer;", "setNextDlType", "Ljava/lang/Integer;", "component1", "copy", "(Ljava/lang/Integer;)Lcom/transsion/shorttv_pugc/bean/StartDownloadResponseBean;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class StartDownloadResponseBean implements Parcelable {
    public static final Parcelable.Creator<StartDownloadResponseBean> CREATOR = new a();
    private Integer nextDlType;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final StartDownloadResponseBean createFromParcel(Parcel parcel) {
            Integer num;
            Intrinsics.h(parcel, "parcel");
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            return new StartDownloadResponseBean(num);
        }

        /* renamed from: b */
        public final StartDownloadResponseBean[] newArray(int i11) {
            return new StartDownloadResponseBean[i11];
        }
    }

    public StartDownloadResponseBean() {
        this((Integer) null, 1, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ StartDownloadResponseBean copy$default(StartDownloadResponseBean startDownloadResponseBean, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = startDownloadResponseBean.nextDlType;
        }
        return startDownloadResponseBean.copy(num);
    }

    public final Integer component1() {
        return this.nextDlType;
    }

    public final StartDownloadResponseBean copy(Integer num) {
        return new StartDownloadResponseBean(num);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof StartDownloadResponseBean) && Intrinsics.c(this.nextDlType, ((StartDownloadResponseBean) obj).nextDlType)) {
            return true;
        }
        return false;
    }

    public final Integer getNextDlType() {
        return this.nextDlType;
    }

    public int hashCode() {
        Integer num = this.nextDlType;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    public final void setNextDlType(Integer num) {
        this.nextDlType = num;
    }

    public String toString() {
        Integer num = this.nextDlType;
        return "StartDownloadResponseBean(nextDlType=" + num + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        int intValue;
        Intrinsics.h(parcel, "dest");
        Integer num = this.nextDlType;
        if (num == null) {
            intValue = 0;
        } else {
            parcel.writeInt(1);
            intValue = num.intValue();
        }
        parcel.writeInt(intValue);
    }

    public StartDownloadResponseBean(Integer num) {
        this.nextDlType = num;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ StartDownloadResponseBean(Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : num);
    }
}
