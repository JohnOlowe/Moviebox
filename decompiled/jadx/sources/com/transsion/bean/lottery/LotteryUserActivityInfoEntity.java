package com.transsion.bean.lottery;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BO\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\bHÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\fHÆ\u0003JQ\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0006\u0010\u001e\u001a\u00020\u001fJ\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010$\u001a\u00020\u001fHÖ\u0001J\t\u0010%\u001a\u00020&HÖ\u0001J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020\u001fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017¨\u0006,"}, d2 = {"Lcom/transsion/bean/lottery/LotteryUserActivityInfoEntity;", "Landroid/os/Parcelable;", "activity", "Lcom/transsion/bean/lottery/LotteryUserActivityInfoActivityBean;", "priceItems", "", "Lcom/transsion/bean/lottery/LotteryUserActivityInfoPriceItemsBean;", "userLottery", "Lcom/transsion/bean/lottery/LotteryUserActivityInfoUserLotteryBean;", "drawResults", "Lcom/transsion/bean/lottery/LotteryUserActivityInfoDrawResultsBean;", "title", "Lcom/transsion/bean/lottery/LotteryUserActivityTitleBean;", "<init>", "(Lcom/transsion/bean/lottery/LotteryUserActivityInfoActivityBean;Ljava/util/List;Lcom/transsion/bean/lottery/LotteryUserActivityInfoUserLotteryBean;Ljava/util/List;Lcom/transsion/bean/lottery/LotteryUserActivityTitleBean;)V", "getActivity", "()Lcom/transsion/bean/lottery/LotteryUserActivityInfoActivityBean;", "getPriceItems", "()Ljava/util/List;", "getUserLottery", "()Lcom/transsion/bean/lottery/LotteryUserActivityInfoUserLotteryBean;", "getDrawResults", "getTitle", "()Lcom/transsion/bean/lottery/LotteryUserActivityTitleBean;", "component1", "component2", "component3", "component4", "component5", "copy", "describeContents", "", "equals", "", "other", "", "hashCode", "toString", "", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "CommercializationApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class LotteryUserActivityInfoEntity implements Parcelable {
    public static final Parcelable.Creator<LotteryUserActivityInfoEntity> CREATOR = new a();
    private final LotteryUserActivityInfoActivityBean activity;
    private final List<LotteryUserActivityInfoDrawResultsBean> drawResults;
    private final List<LotteryUserActivityInfoPriceItemsBean> priceItems;
    private final LotteryUserActivityTitleBean title;
    private final LotteryUserActivityInfoUserLotteryBean userLottery;

    /* compiled from: source */
    public static final class a implements Parcelable.Creator {
        /* renamed from: a */
        public final LotteryUserActivityInfoEntity createFromParcel(Parcel parcel) {
            LotteryUserActivityInfoActivityBean lotteryUserActivityInfoActivityBean;
            ArrayList arrayList;
            LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean;
            ArrayList arrayList2;
            Intrinsics.h(parcel, "parcel");
            LotteryUserActivityTitleBean lotteryUserActivityTitleBean = null;
            if (parcel.readInt() == 0) {
                lotteryUserActivityInfoActivityBean = null;
            } else {
                lotteryUserActivityInfoActivityBean = LotteryUserActivityInfoActivityBean.CREATOR.createFromParcel(parcel);
            }
            LotteryUserActivityInfoActivityBean lotteryUserActivityInfoActivityBean2 = lotteryUserActivityInfoActivityBean;
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                arrayList = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    arrayList.add(LotteryUserActivityInfoPriceItemsBean.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() == 0) {
                lotteryUserActivityInfoUserLotteryBean = null;
            } else {
                lotteryUserActivityInfoUserLotteryBean = LotteryUserActivityInfoUserLotteryBean.CREATOR.createFromParcel(parcel);
            }
            LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean2 = lotteryUserActivityInfoUserLotteryBean;
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int readInt2 = parcel.readInt();
                arrayList2 = new ArrayList(readInt2);
                for (int i12 = 0; i12 != readInt2; i12++) {
                    arrayList2.add(LotteryUserActivityInfoDrawResultsBean.CREATOR.createFromParcel(parcel));
                }
            }
            if (parcel.readInt() != 0) {
                lotteryUserActivityTitleBean = LotteryUserActivityTitleBean.CREATOR.createFromParcel(parcel);
            }
            return new LotteryUserActivityInfoEntity(lotteryUserActivityInfoActivityBean2, arrayList, lotteryUserActivityInfoUserLotteryBean2, arrayList2, lotteryUserActivityTitleBean);
        }

        /* renamed from: b */
        public final LotteryUserActivityInfoEntity[] newArray(int i11) {
            return new LotteryUserActivityInfoEntity[i11];
        }
    }

    public LotteryUserActivityInfoEntity() {
        this((LotteryUserActivityInfoActivityBean) null, (List) null, (LotteryUserActivityInfoUserLotteryBean) null, (List) null, (LotteryUserActivityTitleBean) null, 31, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ LotteryUserActivityInfoEntity copy$default(LotteryUserActivityInfoEntity lotteryUserActivityInfoEntity, LotteryUserActivityInfoActivityBean lotteryUserActivityInfoActivityBean, List<LotteryUserActivityInfoPriceItemsBean> list, LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean, List<LotteryUserActivityInfoDrawResultsBean> list2, LotteryUserActivityTitleBean lotteryUserActivityTitleBean, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            lotteryUserActivityInfoActivityBean = lotteryUserActivityInfoEntity.activity;
        }
        if ((i11 & 2) != 0) {
            list = lotteryUserActivityInfoEntity.priceItems;
        }
        List<LotteryUserActivityInfoPriceItemsBean> list3 = list;
        if ((i11 & 4) != 0) {
            lotteryUserActivityInfoUserLotteryBean = lotteryUserActivityInfoEntity.userLottery;
        }
        LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean2 = lotteryUserActivityInfoUserLotteryBean;
        if ((i11 & 8) != 0) {
            list2 = lotteryUserActivityInfoEntity.drawResults;
        }
        List<LotteryUserActivityInfoDrawResultsBean> list4 = list2;
        if ((i11 & 16) != 0) {
            lotteryUserActivityTitleBean = lotteryUserActivityInfoEntity.title;
        }
        return lotteryUserActivityInfoEntity.copy(lotteryUserActivityInfoActivityBean, list3, lotteryUserActivityInfoUserLotteryBean2, list4, lotteryUserActivityTitleBean);
    }

    public final LotteryUserActivityInfoActivityBean component1() {
        return this.activity;
    }

    public final List<LotteryUserActivityInfoPriceItemsBean> component2() {
        return this.priceItems;
    }

    public final LotteryUserActivityInfoUserLotteryBean component3() {
        return this.userLottery;
    }

    public final List<LotteryUserActivityInfoDrawResultsBean> component4() {
        return this.drawResults;
    }

    public final LotteryUserActivityTitleBean component5() {
        return this.title;
    }

    public final LotteryUserActivityInfoEntity copy(LotteryUserActivityInfoActivityBean lotteryUserActivityInfoActivityBean, List<LotteryUserActivityInfoPriceItemsBean> list, LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean, List<LotteryUserActivityInfoDrawResultsBean> list2, LotteryUserActivityTitleBean lotteryUserActivityTitleBean) {
        return new LotteryUserActivityInfoEntity(lotteryUserActivityInfoActivityBean, list, lotteryUserActivityInfoUserLotteryBean, list2, lotteryUserActivityTitleBean);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LotteryUserActivityInfoEntity)) {
            return false;
        }
        LotteryUserActivityInfoEntity lotteryUserActivityInfoEntity = (LotteryUserActivityInfoEntity) obj;
        if (Intrinsics.c(this.activity, lotteryUserActivityInfoEntity.activity) && Intrinsics.c(this.priceItems, lotteryUserActivityInfoEntity.priceItems) && Intrinsics.c(this.userLottery, lotteryUserActivityInfoEntity.userLottery) && Intrinsics.c(this.drawResults, lotteryUserActivityInfoEntity.drawResults) && Intrinsics.c(this.title, lotteryUserActivityInfoEntity.title)) {
            return true;
        }
        return false;
    }

    public final LotteryUserActivityInfoActivityBean getActivity() {
        return this.activity;
    }

    public final List<LotteryUserActivityInfoDrawResultsBean> getDrawResults() {
        return this.drawResults;
    }

    public final List<LotteryUserActivityInfoPriceItemsBean> getPriceItems() {
        return this.priceItems;
    }

    public final LotteryUserActivityTitleBean getTitle() {
        return this.title;
    }

    public final LotteryUserActivityInfoUserLotteryBean getUserLottery() {
        return this.userLottery;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        LotteryUserActivityInfoActivityBean lotteryUserActivityInfoActivityBean = this.activity;
        int i15 = 0;
        if (lotteryUserActivityInfoActivityBean == null) {
            i11 = 0;
        } else {
            i11 = lotteryUserActivityInfoActivityBean.hashCode();
        }
        int i16 = i11 * 31;
        List<LotteryUserActivityInfoPriceItemsBean> list = this.priceItems;
        if (list == null) {
            i12 = 0;
        } else {
            i12 = list.hashCode();
        }
        int i17 = (i16 + i12) * 31;
        LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean = this.userLottery;
        if (lotteryUserActivityInfoUserLotteryBean == null) {
            i13 = 0;
        } else {
            i13 = lotteryUserActivityInfoUserLotteryBean.hashCode();
        }
        int i18 = (i17 + i13) * 31;
        List<LotteryUserActivityInfoDrawResultsBean> list2 = this.drawResults;
        if (list2 == null) {
            i14 = 0;
        } else {
            i14 = list2.hashCode();
        }
        int i19 = (i18 + i14) * 31;
        LotteryUserActivityTitleBean lotteryUserActivityTitleBean = this.title;
        if (lotteryUserActivityTitleBean != null) {
            i15 = lotteryUserActivityTitleBean.hashCode();
        }
        return i19 + i15;
    }

    public String toString() {
        LotteryUserActivityInfoActivityBean lotteryUserActivityInfoActivityBean = this.activity;
        List<LotteryUserActivityInfoPriceItemsBean> list = this.priceItems;
        LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean = this.userLottery;
        List<LotteryUserActivityInfoDrawResultsBean> list2 = this.drawResults;
        LotteryUserActivityTitleBean lotteryUserActivityTitleBean = this.title;
        return "LotteryUserActivityInfoEntity(activity=" + lotteryUserActivityInfoActivityBean + ", priceItems=" + list + ", userLottery=" + lotteryUserActivityInfoUserLotteryBean + ", drawResults=" + list2 + ", title=" + lotteryUserActivityTitleBean + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        LotteryUserActivityInfoActivityBean lotteryUserActivityInfoActivityBean = this.activity;
        if (lotteryUserActivityInfoActivityBean == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            lotteryUserActivityInfoActivityBean.writeToParcel(parcel, i11);
        }
        List<LotteryUserActivityInfoPriceItemsBean> list = this.priceItems;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (LotteryUserActivityInfoPriceItemsBean writeToParcel : list) {
                writeToParcel.writeToParcel(parcel, i11);
            }
        }
        LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean = this.userLottery;
        if (lotteryUserActivityInfoUserLotteryBean == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            lotteryUserActivityInfoUserLotteryBean.writeToParcel(parcel, i11);
        }
        List<LotteryUserActivityInfoDrawResultsBean> list2 = this.drawResults;
        if (list2 == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list2.size());
            for (LotteryUserActivityInfoDrawResultsBean writeToParcel2 : list2) {
                writeToParcel2.writeToParcel(parcel, i11);
            }
        }
        LotteryUserActivityTitleBean lotteryUserActivityTitleBean = this.title;
        if (lotteryUserActivityTitleBean == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        lotteryUserActivityTitleBean.writeToParcel(parcel, i11);
    }

    public LotteryUserActivityInfoEntity(LotteryUserActivityInfoActivityBean lotteryUserActivityInfoActivityBean, List<LotteryUserActivityInfoPriceItemsBean> list, LotteryUserActivityInfoUserLotteryBean lotteryUserActivityInfoUserLotteryBean, List<LotteryUserActivityInfoDrawResultsBean> list2, LotteryUserActivityTitleBean lotteryUserActivityTitleBean) {
        this.activity = lotteryUserActivityInfoActivityBean;
        this.priceItems = list;
        this.userLottery = lotteryUserActivityInfoUserLotteryBean;
        this.drawResults = list2;
        this.title = lotteryUserActivityTitleBean;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ LotteryUserActivityInfoEntity(com.transsion.bean.lottery.LotteryUserActivityInfoActivityBean r5, java.util.List r6, com.transsion.bean.lottery.LotteryUserActivityInfoUserLotteryBean r7, java.util.List r8, com.transsion.bean.lottery.LotteryUserActivityTitleBean r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
        /*
            r4 = this;
            r11 = r10 & 1
            r0 = 0
            if (r11 == 0) goto L_0x0007
            r11 = r0
            goto L_0x0008
        L_0x0007:
            r11 = r5
        L_0x0008:
            r5 = r10 & 2
            if (r5 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r6
        L_0x000f:
            r5 = r10 & 4
            if (r5 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r7
        L_0x0016:
            r5 = r10 & 8
            if (r5 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r8
        L_0x001d:
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0023
            r10 = r0
            goto L_0x0024
        L_0x0023:
            r10 = r9
        L_0x0024:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.bean.lottery.LotteryUserActivityInfoEntity.<init>(com.transsion.bean.lottery.LotteryUserActivityInfoActivityBean, java.util.List, com.transsion.bean.lottery.LotteryUserActivityInfoUserLotteryBean, java.util.List, com.transsion.bean.lottery.LotteryUserActivityTitleBean, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
