/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.lottery.LotteryUserActivityInfoActivityBean;
import com.transsion.bean.lottery.LotteryUserActivityInfoDrawResultsBean;
import com.transsion.bean.lottery.LotteryUserActivityInfoEntity$a;
import com.transsion.bean.lottery.LotteryUserActivityInfoPriceItemsBean;
import com.transsion.bean.lottery.LotteryUserActivityInfoUserLotteryBean;
import com.transsion.bean.lottery.LotteryUserActivityTitleBean;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryUserActivityInfoEntity
implements Parcelable {
    public static final Parcelable.Creator CREATOR;
    private final LotteryUserActivityInfoActivityBean activity;
    private final List drawResults;
    private final List priceItems;
    private final LotteryUserActivityTitleBean title;
    private final LotteryUserActivityInfoUserLotteryBean userLottery;

    static {
        LotteryUserActivityInfoEntity$a lotteryUserActivityInfoEntity$a = new LotteryUserActivityInfoEntity$a();
        CREATOR = lotteryUserActivityInfoEntity$a;
    }

    public LotteryUserActivityInfoEntity() {
        this(null, null, null, null, null, 31, null);
    }

    public LotteryUserActivityInfoEntity(LotteryUserActivityInfoActivityBean lotteryUserActivityInfoActivityBean, List list2, LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean, List list3, LotteryUserActivityTitleBean lotteryUserActivityTitleBean) {
        this.activity = lotteryUserActivityInfoActivityBean;
        this.priceItems = list2;
        this.userLottery = lotteryUserActivityInfoUserLotteryBean;
        this.drawResults = list3;
        this.title = lotteryUserActivityTitleBean;
    }

    public /* synthetic */ LotteryUserActivityInfoEntity(LotteryUserActivityInfoActivityBean parcelable, List object, LotteryUserActivityInfoUserLotteryBean object2, List object3, LotteryUserActivityTitleBean object4, int n8, DefaultConstructorMarker object5) {
        LotteryUserActivityTitleBean lotteryUserActivityTitleBean;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object5 = null;
        } else {
            object5 = parcelable;
        }
        int n10 = n8 & 2;
        Object object6 = n10 != 0 ? null : object;
        n10 = n8 & 4;
        Object object7 = n10 != 0 ? null : object2;
        n10 = n8 & 8;
        Object object8 = n10 != 0 ? null : object3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            n8 = 0;
            lotteryUserActivityTitleBean = null;
        } else {
            lotteryUserActivityTitleBean = object4;
        }
        parcelable = this;
        object = object5;
        object2 = object6;
        object3 = object7;
        object4 = object8;
        this((LotteryUserActivityInfoActivityBean)object5, (List)object6, (LotteryUserActivityInfoUserLotteryBean)object7, (List)object8, lotteryUserActivityTitleBean);
    }

    public static /* synthetic */ LotteryUserActivityInfoEntity copy$default(LotteryUserActivityInfoEntity lotteryUserActivityInfoEntity, LotteryUserActivityInfoActivityBean lotteryUserActivityInfoActivityBean, List object, LotteryUserActivityInfoUserLotteryBean parcelable, List object2, LotteryUserActivityTitleBean parcelable2, int n8, Object object3) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            lotteryUserActivityInfoActivityBean = lotteryUserActivityInfoEntity.activity;
        }
        if ((n9 = n8 & 2) != 0) {
            object = lotteryUserActivityInfoEntity.priceItems;
        }
        object3 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            parcelable = lotteryUserActivityInfoEntity.userLottery;
        }
        LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean = parcelable;
        n10 = n8 & 8;
        if (n10 != 0) {
            object2 = lotteryUserActivityInfoEntity.drawResults;
        }
        List list2 = object2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            parcelable2 = lotteryUserActivityInfoEntity.title;
        }
        LotteryUserActivityTitleBean lotteryUserActivityTitleBean = parcelable2;
        object = lotteryUserActivityInfoEntity;
        parcelable = lotteryUserActivityInfoActivityBean;
        object2 = object3;
        parcelable2 = lotteryUserActivityInfoUserLotteryBean;
        object3 = lotteryUserActivityTitleBean;
        return lotteryUserActivityInfoEntity.copy(lotteryUserActivityInfoActivityBean, (List)object2, lotteryUserActivityInfoUserLotteryBean, list2, lotteryUserActivityTitleBean);
    }

    public final LotteryUserActivityInfoActivityBean component1() {
        return this.activity;
    }

    public final List component2() {
        return this.priceItems;
    }

    public final LotteryUserActivityInfoUserLotteryBean component3() {
        return this.userLottery;
    }

    public final List component4() {
        return this.drawResults;
    }

    public final LotteryUserActivityTitleBean component5() {
        return this.title;
    }

    public final LotteryUserActivityInfoEntity copy(LotteryUserActivityInfoActivityBean lotteryUserActivityInfoActivityBean, List list2, LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean, List list3, LotteryUserActivityTitleBean lotteryUserActivityTitleBean) {
        LotteryUserActivityInfoEntity lotteryUserActivityInfoEntity = new LotteryUserActivityInfoEntity(lotteryUserActivityInfoActivityBean, list2, lotteryUserActivityInfoUserLotteryBean, list3, lotteryUserActivityTitleBean);
        return lotteryUserActivityInfoEntity;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof LotteryUserActivityInfoEntity;
        if (!bl2) {
            return false;
        }
        object = (LotteryUserActivityInfoEntity)object;
        Object object2 = this.activity;
        Object object3 = ((LotteryUserActivityInfoEntity)object).activity;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.priceItems;
        object3 = ((LotteryUserActivityInfoEntity)object).priceItems;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.userLottery;
        object3 = ((LotteryUserActivityInfoEntity)object).userLottery;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.drawResults;
        object3 = ((LotteryUserActivityInfoEntity)object).drawResults;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.title;
        object = ((LotteryUserActivityInfoEntity)object).title;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final LotteryUserActivityInfoActivityBean getActivity() {
        return this.activity;
    }

    public final List getDrawResults() {
        return this.drawResults;
    }

    public final List getPriceItems() {
        return this.priceItems;
    }

    public final LotteryUserActivityTitleBean getTitle() {
        return this.title;
    }

    public final LotteryUserActivityInfoUserLotteryBean getUserLottery() {
        return this.userLottery;
    }

    public int hashCode() {
        int n8;
        int n9;
        LotteryUserActivityInfoActivityBean lotteryUserActivityInfoActivityBean = this.activity;
        int n10 = 0;
        if (lotteryUserActivityInfoActivityBean == null) {
            n9 = 0;
            lotteryUserActivityInfoActivityBean = null;
        } else {
            n9 = lotteryUserActivityInfoActivityBean.hashCode();
        }
        n9 *= 31;
        Object object = this.priceItems;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.userLottery;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((LotteryUserActivityInfoUserLotteryBean)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.drawResults;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.title;
        if (object != null) {
            n10 = ((LotteryUserActivityTitleBean)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        LotteryUserActivityInfoActivityBean lotteryUserActivityInfoActivityBean = this.activity;
        List list2 = this.priceItems;
        LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean = this.userLottery;
        List list3 = this.drawResults;
        LotteryUserActivityTitleBean lotteryUserActivityTitleBean = this.title;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LotteryUserActivityInfoEntity(activity=");
        stringBuilder.append(lotteryUserActivityInfoActivityBean);
        stringBuilder.append(", priceItems=");
        stringBuilder.append(list2);
        stringBuilder.append(", userLottery=");
        stringBuilder.append(lotteryUserActivityInfoUserLotteryBean);
        stringBuilder.append(", drawResults=");
        stringBuilder.append(list3);
        stringBuilder.append(", title=");
        stringBuilder.append(lotteryUserActivityTitleBean);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Parcelable parcelable;
        int n9;
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.activity;
        int n10 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            ((LotteryUserActivityInfoActivityBean)((Object)iterator)).writeToParcel(parcel, n8);
        }
        iterator = this.priceItems;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                parcelable = (LotteryUserActivityInfoPriceItemsBean)iterator.next();
                ((LotteryUserActivityInfoPriceItemsBean)parcelable).writeToParcel(parcel, n8);
            }
        }
        iterator = this.userLottery;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            ((LotteryUserActivityInfoUserLotteryBean)((Object)iterator)).writeToParcel(parcel, n8);
        }
        iterator = this.drawResults;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            n9 = iterator.size();
            parcel.writeInt(n9);
            iterator = iterator.iterator();
            while ((n9 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                parcelable = (LotteryUserActivityInfoDrawResultsBean)iterator.next();
                ((LotteryUserActivityInfoDrawResultsBean)parcelable).writeToParcel(parcel, n8);
            }
        }
        iterator = this.title;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n10);
            ((LotteryUserActivityTitleBean)((Object)iterator)).writeToParcel(parcel, n8);
        }
    }
}

