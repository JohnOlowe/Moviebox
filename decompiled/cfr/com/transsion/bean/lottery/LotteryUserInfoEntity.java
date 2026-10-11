/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.lottery.LotteryUserActivityInfoPriceItemsBean;
import com.transsion.bean.lottery.LotteryUserInfoEntity$a;
import com.transsion.bean.lottery.LotteryUserInfoInfoBean;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryUserInfoEntity
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final LotteryUserInfoInfoBean info;
    private final List priceItems;

    static {
        LotteryUserInfoEntity$a lotteryUserInfoEntity$a = new LotteryUserInfoEntity$a();
        CREATOR = lotteryUserInfoEntity$a;
    }

    public LotteryUserInfoEntity() {
        this(null, null, 3, null);
    }

    public LotteryUserInfoEntity(LotteryUserInfoInfoBean lotteryUserInfoInfoBean, List list2) {
        this.info = lotteryUserInfoInfoBean;
        this.priceItems = list2;
    }

    public /* synthetic */ LotteryUserInfoEntity(LotteryUserInfoInfoBean lotteryUserInfoInfoBean, List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            lotteryUserInfoInfoBean = null;
        }
        if ((n8 &= 2) != 0) {
            list2 = null;
        }
        this(lotteryUserInfoInfoBean, list2);
    }

    public static /* synthetic */ LotteryUserInfoEntity copy$default(LotteryUserInfoEntity lotteryUserInfoEntity, LotteryUserInfoInfoBean lotteryUserInfoInfoBean, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            lotteryUserInfoInfoBean = lotteryUserInfoEntity.info;
        }
        if ((n8 &= 2) != 0) {
            list2 = lotteryUserInfoEntity.priceItems;
        }
        return lotteryUserInfoEntity.copy(lotteryUserInfoInfoBean, list2);
    }

    public final LotteryUserInfoInfoBean component1() {
        return this.info;
    }

    public final List component2() {
        return this.priceItems;
    }

    public final LotteryUserInfoEntity copy(LotteryUserInfoInfoBean lotteryUserInfoInfoBean, List list2) {
        LotteryUserInfoEntity lotteryUserInfoEntity = new LotteryUserInfoEntity(lotteryUserInfoInfoBean, list2);
        return lotteryUserInfoEntity;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LotteryUserInfoEntity;
        if (!bl2) {
            return false;
        }
        object = (LotteryUserInfoEntity)object;
        Object object2 = this.info;
        LotteryUserInfoInfoBean lotteryUserInfoInfoBean = ((LotteryUserInfoEntity)object).info;
        bl2 = Intrinsics.c(object2, lotteryUserInfoInfoBean);
        if (!bl2) {
            return false;
        }
        object2 = this.priceItems;
        object = ((LotteryUserInfoEntity)object).priceItems;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final LotteryUserInfoInfoBean getInfo() {
        return this.info;
    }

    public final List getPriceItems() {
        return this.priceItems;
    }

    public int hashCode() {
        int n8;
        LotteryUserInfoInfoBean lotteryUserInfoInfoBean = this.info;
        int n9 = 0;
        if (lotteryUserInfoInfoBean == null) {
            n8 = 0;
            lotteryUserInfoInfoBean = null;
        } else {
            n8 = lotteryUserInfoInfoBean.hashCode();
        }
        n8 *= 31;
        List list2 = this.priceItems;
        if (list2 != null) {
            n9 = ((Object)list2).hashCode();
        }
        return n8 + n9;
    }

    public String toString() {
        LotteryUserInfoInfoBean lotteryUserInfoInfoBean = this.info;
        List list2 = this.priceItems;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LotteryUserInfoEntity(info=");
        stringBuilder.append(lotteryUserInfoInfoBean);
        stringBuilder.append(", priceItems=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.info;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            ((LotteryUserInfoInfoBean)((Object)iterator)).writeToParcel(parcel, n8);
        }
        iterator = this.priceItems;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                LotteryUserActivityInfoPriceItemsBean lotteryUserActivityInfoPriceItemsBean = (LotteryUserActivityInfoPriceItemsBean)iterator.next();
                lotteryUserActivityInfoPriceItemsBean.writeToParcel(parcel, n8);
            }
        }
    }
}

