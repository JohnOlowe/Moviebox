package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import com.transsion.moviedetailapi.bean.Pager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BC\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0002\u0010\u0019JJ\u0010!\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0002\u0010\"J\u0006\u0010#\u001a\u00020\u000bJ\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u000bHÖ\u0001J\t\u0010)\u001a\u00020*HÖ\u0001J\u0016\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u00020\u000bR\"\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\"\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bX\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000f\"\u0004\b\u0017\u0010\u0011R\u001e\u0010\n\u001a\u0004\u0018\u00010\u000bX\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u00060"}, d2 = {"Lcom/transsion/home/bean/TrendingRespData;", "Landroid/os/Parcelable;", "items", "", "Lcom/transsion/home/bean/TrendingRespItem;", "pager", "Lcom/transsion/moviedetailapi/bean/Pager;", "transferData", "", "Lcom/transsion/home/bean/OperateItem;", "perRow", "", "<init>", "(Ljava/util/List;Lcom/transsion/moviedetailapi/bean/Pager;Ljava/util/List;Ljava/lang/Integer;)V", "getItems", "()Ljava/util/List;", "setItems", "(Ljava/util/List;)V", "getPager", "()Lcom/transsion/moviedetailapi/bean/Pager;", "setPager", "(Lcom/transsion/moviedetailapi/bean/Pager;)V", "getTransferData", "setTransferData", "getPerRow", "()Ljava/lang/Integer;", "setPerRow", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/List;Lcom/transsion/moviedetailapi/bean/Pager;Ljava/util/List;Ljava/lang/Integer;)Lcom/transsion/home/bean/TrendingRespData;", "describeContents", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class TrendingRespData implements Parcelable {
    public static final int $stable = 8;
    public static final Parcelable.Creator<TrendingRespData> CREATOR = new a();
    private List<TrendingRespItem> items;
    private Pager pager;
    private Integer perRow;
    private List<OperateItem> transferData;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final TrendingRespData createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            Intrinsics.h(parcel, "parcel");
            Integer num = null;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList.add(TrendingRespItem.CREATOR.createFromParcel(parcel));
                }
            }
            Pager pager = (Pager) parcel.readSerializable();
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int readInt2 = parcel.readInt();
                arrayList2 = new ArrayList(readInt2);
                for (int i12 = 0; i12 != readInt2; i12++) {
                    arrayList2.add(OperateItem.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() != 0) {
                num = Integer.valueOf(parcel.readInt());
            }
            return new TrendingRespData(arrayList, pager, arrayList2, num);
        }

        /* renamed from: b */
        public final TrendingRespData[] newArray(int i11) {
            return new TrendingRespData[i11];
        }
    }

    public TrendingRespData() {
        this((List) null, (Pager) null, (List) null, (Integer) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ TrendingRespData copy$default(TrendingRespData trendingRespData, List<TrendingRespItem> list, Pager pager2, List<OperateItem> list2, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = trendingRespData.items;
        }
        if ((i11 & 2) != 0) {
            pager2 = trendingRespData.pager;
        }
        if ((i11 & 4) != 0) {
            list2 = trendingRespData.transferData;
        }
        if ((i11 & 8) != 0) {
            num = trendingRespData.perRow;
        }
        return trendingRespData.copy(list, pager2, list2, num);
    }

    public final List<TrendingRespItem> component1() {
        return this.items;
    }

    public final Pager component2() {
        return this.pager;
    }

    public final List<OperateItem> component3() {
        return this.transferData;
    }

    public final Integer component4() {
        return this.perRow;
    }

    public final TrendingRespData copy(List<TrendingRespItem> list, Pager pager2, List<OperateItem> list2, Integer num) {
        return new TrendingRespData(list, pager2, list2, num);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TrendingRespData)) {
            return false;
        }
        TrendingRespData trendingRespData = (TrendingRespData) obj;
        if (Intrinsics.c(this.items, trendingRespData.items) && Intrinsics.c(this.pager, trendingRespData.pager) && Intrinsics.c(this.transferData, trendingRespData.transferData) && Intrinsics.c(this.perRow, trendingRespData.perRow)) {
            return true;
        }
        return false;
    }

    public final List<TrendingRespItem> getItems() {
        return this.items;
    }

    public final Pager getPager() {
        return this.pager;
    }

    public final Integer getPerRow() {
        return this.perRow;
    }

    public final List<OperateItem> getTransferData() {
        return this.transferData;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        List<TrendingRespItem> list = this.items;
        int i14 = 0;
        if (list == null) {
            i11 = 0;
        } else {
            i11 = list.hashCode();
        }
        int i15 = i11 * 31;
        Pager pager2 = this.pager;
        if (pager2 == null) {
            i12 = 0;
        } else {
            i12 = pager2.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        List<OperateItem> list2 = this.transferData;
        if (list2 == null) {
            i13 = 0;
        } else {
            i13 = list2.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        Integer num = this.perRow;
        if (num != null) {
            i14 = num.hashCode();
        }
        return i17 + i14;
    }

    public final void setItems(List<TrendingRespItem> list) {
        this.items = list;
    }

    public final void setPager(Pager pager2) {
        this.pager = pager2;
    }

    public final void setPerRow(Integer num) {
        this.perRow = num;
    }

    public final void setTransferData(List<OperateItem> list) {
        this.transferData = list;
    }

    public String toString() {
        List<TrendingRespItem> list = this.items;
        Pager pager2 = this.pager;
        List<OperateItem> list2 = this.transferData;
        Integer num = this.perRow;
        return "TrendingRespData(items=" + list + ", pager=" + pager2 + ", transferData=" + list2 + ", perRow=" + num + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        List<TrendingRespItem> list = this.items;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (TrendingRespItem writeToParcel : list) {
                writeToParcel.writeToParcel(parcel, i11);
            }
        }
        parcel.writeSerializable(this.pager);
        List<OperateItem> list2 = this.transferData;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            for (OperateItem writeToParcel2 : list2) {
                writeToParcel2.writeToParcel(parcel, i11);
            }
        }
        Integer num = this.perRow;
        if (num == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(num.intValue());
    }

    public TrendingRespData(List<TrendingRespItem> list, Pager pager2, List<OperateItem> list2, Integer num) {
        this.items = list;
        this.pager = pager2;
        this.transferData = list2;
        this.perRow = num;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ TrendingRespData(List list, Pager pager2, List list2, Integer num, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : pager2, (i11 & 4) != 0 ? null : list2, (i11 & 8) != 0 ? 1 : num);
    }
}
