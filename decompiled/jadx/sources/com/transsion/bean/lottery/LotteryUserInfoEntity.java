package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B%\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J'\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\u0006\u0010\u0010\u001a\u00020\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0011R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/transsion/bean/lottery/LotteryUserInfoEntity;", "Landroid/os/Parcelable;", "info", "Lcom/transsion/bean/lottery/LotteryUserInfoInfoBean;", "priceItems", "", "Lcom/transsion/bean/lottery/LotteryUserActivityInfoPriceItemsBean;", "<init>", "(Lcom/transsion/bean/lottery/LotteryUserInfoInfoBean;Ljava/util/List;)V", "getInfo", "()Lcom/transsion/bean/lottery/LotteryUserInfoInfoBean;", "getPriceItems", "()Ljava/util/List;", "component1", "component2", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "CommercializationApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class LotteryUserInfoEntity implements Parcelable {
    public static final Parcelable.Creator<LotteryUserInfoEntity> CREATOR = new a();
    private final LotteryUserInfoInfoBean info;
    private final List<LotteryUserActivityInfoPriceItemsBean> priceItems;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final LotteryUserInfoEntity createFromParcel(Parcel parcel) {
            LotteryUserInfoInfoBean lotteryUserInfoInfoBean;
            Intrinsics.h(parcel, "parcel");
            ArrayList arrayList = null;
            if (parcel.readInt() == 0) {
                lotteryUserInfoInfoBean = null;
            } else {
                lotteryUserInfoInfoBean = LotteryUserInfoInfoBean.CREATOR.createFromParcel(parcel);
            }
            LotteryUserInfoInfoBean lotteryUserInfoInfoBean2 = lotteryUserInfoInfoBean;
            if (parcel.readInt() != 0) {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList2.add(LotteryUserActivityInfoPriceItemsBean.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new LotteryUserInfoEntity(lotteryUserInfoInfoBean2, arrayList);
        }

        /* renamed from: b */
        public final LotteryUserInfoEntity[] newArray(int i11) {
            return new LotteryUserInfoEntity[i11];
        }
    }

    public LotteryUserInfoEntity() {
        this((LotteryUserInfoInfoBean) null, (List) null, 3, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ LotteryUserInfoEntity copy$default(LotteryUserInfoEntity lotteryUserInfoEntity, LotteryUserInfoInfoBean lotteryUserInfoInfoBean, List<LotteryUserActivityInfoPriceItemsBean> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lotteryUserInfoInfoBean = lotteryUserInfoEntity.info;
        }
        if ((i11 & 2) != 0) {
            list = lotteryUserInfoEntity.priceItems;
        }
        return lotteryUserInfoEntity.copy(lotteryUserInfoInfoBean, list);
    }

    public final LotteryUserInfoInfoBean component1() {
        return this.info;
    }

    public final List<LotteryUserActivityInfoPriceItemsBean> component2() {
        return this.priceItems;
    }

    public final LotteryUserInfoEntity copy(LotteryUserInfoInfoBean lotteryUserInfoInfoBean, List<LotteryUserActivityInfoPriceItemsBean> list) {
        return new LotteryUserInfoEntity(lotteryUserInfoInfoBean, list);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LotteryUserInfoEntity)) {
            return false;
        }
        LotteryUserInfoEntity lotteryUserInfoEntity = (LotteryUserInfoEntity) obj;
        if (Intrinsics.c(this.info, lotteryUserInfoEntity.info) && Intrinsics.c(this.priceItems, lotteryUserInfoEntity.priceItems)) {
            return true;
        }
        return false;
    }

    public final LotteryUserInfoInfoBean getInfo() {
        return this.info;
    }

    public final List<LotteryUserActivityInfoPriceItemsBean> getPriceItems() {
        return this.priceItems;
    }

    public int hashCode() {
        int i11;
        LotteryUserInfoInfoBean lotteryUserInfoInfoBean = this.info;
        int i12 = 0;
        if (lotteryUserInfoInfoBean == null) {
            i11 = 0;
        } else {
            i11 = lotteryUserInfoInfoBean.hashCode();
        }
        int i13 = i11 * 31;
        List<LotteryUserActivityInfoPriceItemsBean> list = this.priceItems;
        if (list != null) {
            i12 = list.hashCode();
        }
        return i13 + i12;
    }

    public String toString() {
        LotteryUserInfoInfoBean lotteryUserInfoInfoBean = this.info;
        List<LotteryUserActivityInfoPriceItemsBean> list = this.priceItems;
        return "LotteryUserInfoEntity(info=" + lotteryUserInfoInfoBean + ", priceItems=" + list + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        LotteryUserInfoInfoBean lotteryUserInfoInfoBean = this.info;
        if (lotteryUserInfoInfoBean == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            lotteryUserInfoInfoBean.writeToParcel(parcel, i11);
        }
        List<LotteryUserActivityInfoPriceItemsBean> list = this.priceItems;
        if (list == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(list.size());
        for (LotteryUserActivityInfoPriceItemsBean writeToParcel : list) {
            writeToParcel.writeToParcel(parcel, i11);
        }
    }

    public LotteryUserInfoEntity(LotteryUserInfoInfoBean lotteryUserInfoInfoBean, List<LotteryUserActivityInfoPriceItemsBean> list) {
        this.info = lotteryUserInfoInfoBean;
        this.priceItems = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LotteryUserInfoEntity(LotteryUserInfoInfoBean lotteryUserInfoInfoBean, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : lotteryUserInfoInfoBean, (i11 & 2) != 0 ? null : list);
    }
}
