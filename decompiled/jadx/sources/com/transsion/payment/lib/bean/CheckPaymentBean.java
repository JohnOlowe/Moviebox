package com.transsion.payment.lib.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u0011R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u001d"}, d2 = {"Lcom/transsion/payment/lib/bean/CheckPaymentBean;", "Landroid/os/Parcelable;", "addCoin", "", "balanceCoin", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getAddCoin", "()Ljava/lang/String;", "setAddCoin", "(Ljava/lang/String;)V", "getBalanceCoin", "setBalanceCoin", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "LibPayment_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class CheckPaymentBean implements Parcelable {
    public static final Parcelable.Creator<CheckPaymentBean> CREATOR = new a();
    @SerializedName("addCoin")
    private String addCoin;
    @SerializedName("balanceCoin")
    private String balanceCoin;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final CheckPaymentBean createFromParcel(Parcel parcel) {
            Intrinsics.h(parcel, "parcel");
            return new CheckPaymentBean(parcel.readString(), parcel.readString());
        }

        /* renamed from: b */
        public final CheckPaymentBean[] newArray(int i11) {
            return new CheckPaymentBean[i11];
        }
    }

    public CheckPaymentBean(String str, String str2) {
        this.addCoin = str;
        this.balanceCoin = str2;
    }

    public static /* synthetic */ CheckPaymentBean copy$default(CheckPaymentBean checkPaymentBean, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = checkPaymentBean.addCoin;
        }
        if ((i11 & 2) != 0) {
            str2 = checkPaymentBean.balanceCoin;
        }
        return checkPaymentBean.copy(str, str2);
    }

    public final String component1() {
        return this.addCoin;
    }

    public final String component2() {
        return this.balanceCoin;
    }

    public final CheckPaymentBean copy(String str, String str2) {
        return new CheckPaymentBean(str, str2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CheckPaymentBean)) {
            return false;
        }
        CheckPaymentBean checkPaymentBean = (CheckPaymentBean) obj;
        if (Intrinsics.c(this.addCoin, checkPaymentBean.addCoin) && Intrinsics.c(this.balanceCoin, checkPaymentBean.balanceCoin)) {
            return true;
        }
        return false;
    }

    public final String getAddCoin() {
        return this.addCoin;
    }

    public final String getBalanceCoin() {
        return this.balanceCoin;
    }

    public int hashCode() {
        int i11;
        String str = this.addCoin;
        int i12 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i13 = i11 * 31;
        String str2 = this.balanceCoin;
        if (str2 != null) {
            i12 = str2.hashCode();
        }
        return i13 + i12;
    }

    public final void setAddCoin(String str) {
        this.addCoin = str;
    }

    public final void setBalanceCoin(String str) {
        this.balanceCoin = str;
    }

    public String toString() {
        String str = this.addCoin;
        String str2 = this.balanceCoin;
        return "CheckPaymentBean(addCoin=" + str + ", balanceCoin=" + str2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeString(this.addCoin);
        parcel.writeString(this.balanceCoin);
    }
}
