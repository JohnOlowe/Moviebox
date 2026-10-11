package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0011J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J\u0010\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u001aJB\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010#J\u0006\u0010$\u001a\u00020\u0003J\u0013\u0010%\u001a\u00020\u00052\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u0003HÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u0003R\u001a\u0010\u0002\u001a\u00020\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\"\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\t\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u0010\n\u0002\u0010\u001d\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u00060"}, d2 = {"Lcom/transsion/home/bean/CustomData;", "Landroid/os/Parcelable;", "rowCount", "", "hiddenTitle", "", "items", "", "Lcom/transsion/home/bean/BannerData;", "showLine", "<init>", "(ILjava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;)V", "getRowCount", "()I", "setRowCount", "(I)V", "getHiddenTitle", "()Ljava/lang/Boolean;", "setHiddenTitle", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getShowLine", "()Ljava/lang/Integer;", "setShowLine", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(ILjava/lang/Boolean;Ljava/util/List;Ljava/lang/Integer;)Lcom/transsion/home/bean/CustomData;", "describeContents", "equals", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class CustomData implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<CustomData> CREATOR = new a();
    private Boolean hiddenTitle;
    private List<BannerData> items;
    private int rowCount;
    private Integer showLine;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final CustomData createFromParcel(Parcel parcel) {
            Boolean bool;
            ArrayList arrayList;
            boolean z10;
            Intrinsics.h(parcel, "parcel");
            int readInt = parcel.readInt();
            Integer num = null;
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
                arrayList = null;
            } else {
                int readInt2 = parcel.readInt();
                arrayList = new ArrayList(readInt2);
                for (int i11 = 0; i11 != readInt2; i11++) {
                    arrayList.add(BannerData.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() != 0) {
                num = Integer.valueOf(parcel.readInt());
            }
            return new CustomData(readInt, bool, arrayList, num);
        }

        /* renamed from: b */
        public final CustomData[] newArray(int i11) {
            return new CustomData[i11];
        }
    }

    public CustomData(int i11, Boolean bool, List<BannerData> list, Integer num) {
        this.rowCount = i11;
        this.hiddenTitle = bool;
        this.items = list;
        this.showLine = num;
    }

    public static /* synthetic */ CustomData copy$default(CustomData customData, int i11, Boolean bool, List<BannerData> list, Integer num, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = customData.rowCount;
        }
        if ((i12 & 2) != 0) {
            bool = customData.hiddenTitle;
        }
        if ((i12 & 4) != 0) {
            list = customData.items;
        }
        if ((i12 & 8) != 0) {
            num = customData.showLine;
        }
        return customData.copy(i11, bool, list, num);
    }

    public final int component1() {
        return this.rowCount;
    }

    public final Boolean component2() {
        return this.hiddenTitle;
    }

    public final List<BannerData> component3() {
        return this.items;
    }

    public final Integer component4() {
        return this.showLine;
    }

    public final CustomData copy(int i11, Boolean bool, List<BannerData> list, Integer num) {
        return new CustomData(i11, bool, list, num);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CustomData)) {
            return false;
        }
        CustomData customData = (CustomData) obj;
        if (this.rowCount == customData.rowCount && Intrinsics.c(this.hiddenTitle, customData.hiddenTitle) && Intrinsics.c(this.items, customData.items) && Intrinsics.c(this.showLine, customData.showLine)) {
            return true;
        }
        return false;
    }

    public final Boolean getHiddenTitle() {
        return this.hiddenTitle;
    }

    public final List<BannerData> getItems() {
        return this.items;
    }

    public final int getRowCount() {
        return this.rowCount;
    }

    public final Integer getShowLine() {
        return this.showLine;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13 = this.rowCount * 31;
        Boolean bool = this.hiddenTitle;
        int i14 = 0;
        if (bool == null) {
            i11 = 0;
        } else {
            i11 = bool.hashCode();
        }
        int i15 = (i13 + i11) * 31;
        List<BannerData> list = this.items;
        if (list == null) {
            i12 = 0;
        } else {
            i12 = list.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        Integer num = this.showLine;
        if (num != null) {
            i14 = num.hashCode();
        }
        return i16 + i14;
    }

    public final void setHiddenTitle(Boolean bool) {
        this.hiddenTitle = bool;
    }

    public final void setItems(List<BannerData> list) {
        this.items = list;
    }

    public final void setRowCount(int i11) {
        this.rowCount = i11;
    }

    public final void setShowLine(Integer num) {
        this.showLine = num;
    }

    public String toString() {
        int i11 = this.rowCount;
        Boolean bool = this.hiddenTitle;
        List<BannerData> list = this.items;
        Integer num = this.showLine;
        return "CustomData(rowCount=" + i11 + ", hiddenTitle=" + bool + ", items=" + list + ", showLine=" + num + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        parcel.writeInt(this.rowCount);
        Boolean bool = this.hiddenTitle;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        List<BannerData> list = this.items;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (BannerData writeToParcel : list) {
                writeToParcel.writeToParcel(parcel, i11);
            }
        }
        Integer num = this.showLine;
        if (num == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(num.intValue());
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ CustomData(int i11, Boolean bool, List list, Integer num, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i11, bool, list, (i12 & 8) != 0 ? 0 : num);
    }
}
