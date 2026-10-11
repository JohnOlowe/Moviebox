/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.bean.lottery.LotteryUserActivityInfoActivityBean;
import com.transsion.bean.lottery.LotteryUserActivityInfoDrawResultsBean;
import com.transsion.bean.lottery.LotteryUserActivityInfoEntity;
import com.transsion.bean.lottery.LotteryUserActivityInfoPriceItemsBean;
import com.transsion.bean.lottery.LotteryUserActivityInfoUserLotteryBean;
import com.transsion.bean.lottery.LotteryUserActivityTitleBean;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

public final class LotteryUserActivityInfoEntity$a
implements Parcelable.Creator {
    public final LotteryUserActivityInfoEntity a(Parcel object) {
        LotteryUserActivityTitleBean lotteryUserActivityTitleBean;
        Object object2;
        Object object3;
        ArrayList arrayList;
        Object object4 = "parcel";
        Intrinsics.h(object, (String)object4);
        int n8 = ((Parcel)object).readInt();
        LotteryUserActivityTitleBean lotteryUserActivityTitleBean2 = null;
        if (n8 == 0) {
            n8 = 0;
            object4 = null;
        } else {
            object4 = LotteryUserActivityInfoActivityBean.CREATOR.createFromParcel((Parcel)object);
        }
        Object object5 = object4;
        object5 = (LotteryUserActivityInfoActivityBean)object4;
        n8 = ((Parcel)object).readInt();
        int n9 = 0;
        if (n8 == 0) {
            arrayList = null;
        } else {
            n8 = ((Parcel)object).readInt();
            arrayList = new ArrayList(n8);
            object3 = null;
            for (int i8 = 0; i8 != n8; ++i8) {
                object2 = LotteryUserActivityInfoPriceItemsBean.CREATOR.createFromParcel((Parcel)object);
                arrayList.add(object2);
            }
        }
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            n8 = 0;
            object4 = null;
        } else {
            object4 = LotteryUserActivityInfoUserLotteryBean.CREATOR.createFromParcel((Parcel)object);
        }
        object3 = object4;
        object3 = (LotteryUserActivityInfoUserLotteryBean)object4;
        n8 = ((Parcel)object).readInt();
        if (n8 == 0) {
            object2 = null;
        } else {
            n8 = ((Parcel)object).readInt();
            object2 = new ArrayList(n8);
            while (n9 != n8) {
                lotteryUserActivityTitleBean = LotteryUserActivityInfoDrawResultsBean.CREATOR.createFromParcel((Parcel)object);
                ((ArrayList)object2).add((LotteryUserActivityTitleBean)lotteryUserActivityTitleBean);
                ++n9;
            }
        }
        n8 = ((Parcel)object).readInt();
        if (n8 != 0) {
            object4 = LotteryUserActivityTitleBean.CREATOR;
            lotteryUserActivityTitleBean2 = object4.createFromParcel((Parcel)object);
        }
        lotteryUserActivityTitleBean = lotteryUserActivityTitleBean2;
        lotteryUserActivityTitleBean = lotteryUserActivityTitleBean2;
        object = new LotteryUserActivityInfoEntity((LotteryUserActivityInfoActivityBean)object5, arrayList, (LotteryUserActivityInfoUserLotteryBean)object3, (List)object2, lotteryUserActivityTitleBean);
        return object;
    }

    public final LotteryUserActivityInfoEntity[] b(int n8) {
        return new LotteryUserActivityInfoEntity[n8];
    }
}

