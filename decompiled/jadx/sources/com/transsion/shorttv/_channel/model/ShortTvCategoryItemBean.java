package com.transsion.shorttv._channel.model;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.transsion.shorttv.bean.Subject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0007HÆ\u0003J2\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u001bJ\u0006\u0010\u001c\u001a\u00020\u0003J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001J\u0016\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020\u0003R\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006("}, d2 = {"Lcom/transsion/shorttv/_channel/model/ShortTvCategoryItemBean;", "Landroid/os/Parcelable;", "number", "", "itemType", "", "subject", "Lcom/transsion/shorttv/bean/Subject;", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/transsion/shorttv/bean/Subject;)V", "getNumber", "()Ljava/lang/Integer;", "setNumber", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getItemType", "()Ljava/lang/String;", "setItemType", "(Ljava/lang/String;)V", "getSubject", "()Lcom/transsion/shorttv/bean/Subject;", "setSubject", "(Lcom/transsion/shorttv/bean/Subject;)V", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Lcom/transsion/shorttv/bean/Subject;)Lcom/transsion/shorttv/_channel/model/ShortTvCategoryItemBean;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class ShortTvCategoryItemBean implements Parcelable {
    public static final Parcelable.Creator<ShortTvCategoryItemBean> CREATOR = new a();
    @SerializedName("stationSource")
    private String itemType;
    @SerializedName("number")
    private Integer number;
    @SerializedName("info")
    private Subject subject;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final ShortTvCategoryItemBean createFromParcel(Parcel parcel) {
            Integer num;
            Intrinsics.h(parcel, "parcel");
            if (parcel.readInt() == 0) {
                num = null;
            } else {
                num = Integer.valueOf(parcel.readInt());
            }
            return new ShortTvCategoryItemBean(num, parcel.readString(), (Subject) parcel.readSerializable());
        }

        /* renamed from: b */
        public final ShortTvCategoryItemBean[] newArray(int i11) {
            return new ShortTvCategoryItemBean[i11];
        }
    }

    public ShortTvCategoryItemBean() {
        this((Integer) null, (String) null, (Subject) null, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ ShortTvCategoryItemBean copy$default(ShortTvCategoryItemBean shortTvCategoryItemBean, Integer num, String str, Subject subject2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = shortTvCategoryItemBean.number;
        }
        if ((i11 & 2) != 0) {
            str = shortTvCategoryItemBean.itemType;
        }
        if ((i11 & 4) != 0) {
            subject2 = shortTvCategoryItemBean.subject;
        }
        return shortTvCategoryItemBean.copy(num, str, subject2);
    }

    public final Integer component1() {
        return this.number;
    }

    public final String component2() {
        return this.itemType;
    }

    public final Subject component3() {
        return this.subject;
    }

    public final ShortTvCategoryItemBean copy(Integer num, String str, Subject subject2) {
        return new ShortTvCategoryItemBean(num, str, subject2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShortTvCategoryItemBean)) {
            return false;
        }
        ShortTvCategoryItemBean shortTvCategoryItemBean = (ShortTvCategoryItemBean) obj;
        if (Intrinsics.c(this.number, shortTvCategoryItemBean.number) && Intrinsics.c(this.itemType, shortTvCategoryItemBean.itemType) && Intrinsics.c(this.subject, shortTvCategoryItemBean.subject)) {
            return true;
        }
        return false;
    }

    public final String getItemType() {
        return this.itemType;
    }

    public final Integer getNumber() {
        return this.number;
    }

    public final Subject getSubject() {
        return this.subject;
    }

    public int hashCode() {
        int i11;
        int i12;
        Integer num = this.number;
        int i13 = 0;
        if (num == null) {
            i11 = 0;
        } else {
            i11 = num.hashCode();
        }
        int i14 = i11 * 31;
        String str = this.itemType;
        if (str == null) {
            i12 = 0;
        } else {
            i12 = str.hashCode();
        }
        int i15 = (i14 + i12) * 31;
        Subject subject2 = this.subject;
        if (subject2 != null) {
            i13 = subject2.hashCode();
        }
        return i15 + i13;
    }

    public final void setItemType(String str) {
        this.itemType = str;
    }

    public final void setNumber(Integer num) {
        this.number = num;
    }

    public final void setSubject(Subject subject2) {
        this.subject = subject2;
    }

    public String toString() {
        Integer num = this.number;
        String str = this.itemType;
        Subject subject2 = this.subject;
        return "ShortTvCategoryItemBean(number=" + num + ", itemType=" + str + ", subject=" + subject2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        int intValue;
        Intrinsics.h(parcel, "dest");
        Integer num = this.number;
        if (num == null) {
            intValue = 0;
        } else {
            parcel.writeInt(1);
            intValue = num.intValue();
        }
        parcel.writeInt(intValue);
        parcel.writeString(this.itemType);
        parcel.writeSerializable(this.subject);
    }

    public ShortTvCategoryItemBean(Integer num, String str, Subject subject2) {
        this.number = num;
        this.itemType = str;
        this.subject = subject2;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ShortTvCategoryItemBean(Integer num, String str, Subject subject2, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? 0 : num, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : subject2);
    }
}
