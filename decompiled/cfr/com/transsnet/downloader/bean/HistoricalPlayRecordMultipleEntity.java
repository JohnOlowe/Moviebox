/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.bean;

import com.transsion.ad.bidding.nativead.BiddingNativeManager;
import com.transsion.baselib.db.download.DownloadBean;
import com.transsion.baseui.util.TimeUtilKt;
import com.transsnet.downloader.bean.HistoricalPlayRecordBean;
import com.transsnet.downloader.bean.HistoricalPlayRecordMultipleEntity$a;
import com.transsnet.downloader.viewmodel.a0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import n6.a;

public final class HistoricalPlayRecordMultipleEntity
implements Serializable,
a {
    public static final HistoricalPlayRecordMultipleEntity$a Companion;
    public static final int ITEM_TYPE_AD = 3;
    public static final int ITEM_TYPE_CONTENT = 2;
    public static final int ITEM_TYPE_HEADER = 1;
    private HistoricalPlayRecordBean historical;
    private boolean isCheck;
    private boolean isSeriesAllCheck;
    private BiddingNativeManager nonAdDelegate;
    private final List seriesList;
    private String title;
    private int type;

    static {
        HistoricalPlayRecordMultipleEntity$a historicalPlayRecordMultipleEntity$a;
        Companion = historicalPlayRecordMultipleEntity$a = new HistoricalPlayRecordMultipleEntity$a(null);
    }

    public HistoricalPlayRecordMultipleEntity(int n8, HistoricalPlayRecordBean historicalPlayRecordBean, String string2, BiddingNativeManager biddingNativeManager) {
        ArrayList arrayList;
        this.type = n8;
        this.historical = historicalPlayRecordBean;
        this.title = string2;
        this.nonAdDelegate = biddingNativeManager;
        this.isSeriesAllCheck = true;
        this.seriesList = arrayList = new ArrayList();
    }

    public /* synthetic */ HistoricalPlayRecordMultipleEntity(int n8, HistoricalPlayRecordBean historicalPlayRecordBean, String string2, BiddingNativeManager biddingNativeManager, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 2;
        if (n10 != 0) {
            historicalPlayRecordBean = null;
        }
        if ((n10 = n9 & 4) != 0) {
            string2 = null;
        }
        if ((n9 &= 8) != 0) {
            biddingNativeManager = null;
        }
        this(n8, historicalPlayRecordBean, string2, biddingNativeManager);
    }

    public static /* synthetic */ HistoricalPlayRecordMultipleEntity copy$default(HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity, int n8, HistoricalPlayRecordBean historicalPlayRecordBean, String string2, BiddingNativeManager biddingNativeManager, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = historicalPlayRecordMultipleEntity.type;
        }
        if ((n10 = n9 & 2) != 0) {
            historicalPlayRecordBean = historicalPlayRecordMultipleEntity.historical;
        }
        if ((n10 = n9 & 4) != 0) {
            string2 = historicalPlayRecordMultipleEntity.title;
        }
        if ((n9 &= 8) != 0) {
            biddingNativeManager = historicalPlayRecordMultipleEntity.nonAdDelegate;
        }
        return historicalPlayRecordMultipleEntity.copy(n8, historicalPlayRecordBean, string2, biddingNativeManager);
    }

    public final int component1() {
        return this.type;
    }

    public final HistoricalPlayRecordBean component2() {
        return this.historical;
    }

    public final String component3() {
        return this.title;
    }

    public final BiddingNativeManager component4() {
        return this.nonAdDelegate;
    }

    public final HistoricalPlayRecordMultipleEntity copy(int n8, HistoricalPlayRecordBean historicalPlayRecordBean, String string2, BiddingNativeManager biddingNativeManager) {
        HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity = new HistoricalPlayRecordMultipleEntity(n8, historicalPlayRecordBean, string2, biddingNativeManager);
        return historicalPlayRecordMultipleEntity;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof HistoricalPlayRecordMultipleEntity;
        if (n8 == 0) {
            return false;
        }
        object = (HistoricalPlayRecordMultipleEntity)object;
        n8 = this.type;
        int n9 = ((HistoricalPlayRecordMultipleEntity)object).type;
        if (n8 != n9) {
            return false;
        }
        Object object2 = this.historical;
        Object object3 = ((HistoricalPlayRecordMultipleEntity)object).historical;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.title;
        object3 = ((HistoricalPlayRecordMultipleEntity)object).title;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.nonAdDelegate;
        object = ((HistoricalPlayRecordMultipleEntity)object).nonAdDelegate;
        boolean bl2 = Intrinsics.c(object2, object);
        if (!bl2) {
            return false;
        }
        return bl;
    }

    public final HistoricalPlayRecordBean getHistorical() {
        return this.historical;
    }

    public int getItemType() {
        return this.type;
    }

    public final BiddingNativeManager getNonAdDelegate() {
        return this.nonAdDelegate;
    }

    public final List getSeriesList() {
        return this.seriesList;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int n8;
        int n9 = this.type * 31;
        Object object = this.historical;
        int n10 = 0;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((HistoricalPlayRecordBean)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.title;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.nonAdDelegate;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public final boolean isCheck() {
        return this.isCheck;
    }

    public final boolean isSeriesAllCheck() {
        return this.isSeriesAllCheck;
    }

    public final void setCheck(boolean bl) {
        this.isCheck = bl;
    }

    public final void setHistorical(HistoricalPlayRecordBean historicalPlayRecordBean) {
        this.historical = historicalPlayRecordBean;
    }

    public final void setNonAdDelegate(BiddingNativeManager biddingNativeManager) {
        this.nonAdDelegate = biddingNativeManager;
    }

    public final void setSeriesAllCheck(boolean bl) {
        this.isSeriesAllCheck = bl;
    }

    public final void setSeriesDownloadBean2Entity() {
        HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity = this;
        this.seriesList.clear();
        Iterator iterator = this.historical;
        if (iterator != null && (iterator = ((HistoricalPlayRecordBean)((Object)iterator)).getVideo()) != null && (iterator = ((DownloadBean)((Object)iterator)).getSeriesList()) != null) {
            boolean bl;
            iterator = ((Iterable)((Object)iterator)).iterator();
            while (bl = iterator.hasNext()) {
                HistoricalPlayRecordMultipleEntity historicalPlayRecordMultipleEntity2;
                Object object;
                Object object2 = object = iterator.next();
                object2 = (DownloadBean)object;
                int n8 = ((DownloadBean)object2).getType();
                Long l8 = ((DownloadBean)object2).getLastPlayTimeStamp();
                long l9 = ((DownloadBean)object2).getLastPlayTimeStamp();
                String string2 = TimeUtilKt.m(l9);
                object = a0.a;
                long l10 = ((DownloadBean)object2).getLastPlayTimeStamp();
                String string3 = ((a0)object).z(l10);
                int n9 = 448;
                HistoricalPlayRecordBean historicalPlayRecordBean = new HistoricalPlayRecordBean(n8, l8, string2, string3, null, (DownloadBean)object2, null, null, null, n9, null);
                int n10 = 12;
                int n11 = 2;
                l8 = null;
                string2 = null;
                object = historicalPlayRecordMultipleEntity2;
                historicalPlayRecordMultipleEntity2 = new HistoricalPlayRecordMultipleEntity(n11, historicalPlayRecordBean, null, null, n10, null);
                object = historicalPlayRecordMultipleEntity.seriesList;
                object.add(historicalPlayRecordMultipleEntity2);
            }
        }
    }

    public final void setTitle(String string2) {
        this.title = string2;
    }

    public final void setType(int n8) {
        this.type = n8;
    }

    public String toString() {
        int n8 = this.type;
        HistoricalPlayRecordBean historicalPlayRecordBean = this.historical;
        String string2 = this.title;
        BiddingNativeManager biddingNativeManager = this.nonAdDelegate;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("HistoricalPlayRecordMultipleEntity(type=");
        stringBuilder.append(n8);
        stringBuilder.append(", historical=");
        stringBuilder.append(historicalPlayRecordBean);
        stringBuilder.append(", title=");
        stringBuilder.append(string2);
        stringBuilder.append(", nonAdDelegate=");
        stringBuilder.append(biddingNativeManager);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

