/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean.ugc;

import android.os.Parcel;
import android.os.Parcelable;
import com.transsion.home.bean.OperateItem;
import com.transsion.home.bean.ugc.TrendingUGCItem$a;
import com.transsion.ugcvideodetail.api.bean.UGCVideo;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

public final class TrendingUGCItem
implements Parcelable {
    public static final int $stable;
    public static final Parcelable.Creator CREATOR;
    private OperateItem operateItem;
    private String style;
    private UGCVideo ugcVideo;

    static {
        TrendingUGCItem$a trendingUGCItem$a = new TrendingUGCItem$a();
        CREATOR = trendingUGCItem$a;
        $stable = 8;
    }

    public TrendingUGCItem(String string2, UGCVideo uGCVideo, OperateItem operateItem) {
        this.style = string2;
        this.ugcVideo = uGCVideo;
        this.operateItem = operateItem;
    }

    public static /* synthetic */ TrendingUGCItem copy$default(TrendingUGCItem trendingUGCItem, String string2, UGCVideo uGCVideo, OperateItem operateItem, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = trendingUGCItem.style;
        }
        if ((n9 = n8 & 2) != 0) {
            uGCVideo = trendingUGCItem.ugcVideo;
        }
        if ((n8 &= 4) != 0) {
            operateItem = trendingUGCItem.operateItem;
        }
        return trendingUGCItem.copy(string2, uGCVideo, operateItem);
    }

    public final String component1() {
        return this.style;
    }

    public final UGCVideo component2() {
        return this.ugcVideo;
    }

    public final OperateItem component3() {
        return this.operateItem;
    }

    public final TrendingUGCItem copy(String string2, UGCVideo uGCVideo, OperateItem operateItem) {
        TrendingUGCItem trendingUGCItem = new TrendingUGCItem(string2, uGCVideo, operateItem);
        return trendingUGCItem;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof TrendingUGCItem;
        if (!bl2) {
            return false;
        }
        object = (TrendingUGCItem)object;
        Object object2 = this.style;
        Object object3 = ((TrendingUGCItem)object).style;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.ugcVideo;
        object3 = ((TrendingUGCItem)object).ugcVideo;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.operateItem;
        object = ((TrendingUGCItem)object).operateItem;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final OperateItem getOperateItem() {
        return this.operateItem;
    }

    public final String getStyle() {
        return this.style;
    }

    public final UGCVideo getUgcVideo() {
        return this.ugcVideo;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.style;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.ugcVideo;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.operateItem;
        if (object != null) {
            n10 = ((OperateItem)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setOperateItem(OperateItem operateItem) {
        this.operateItem = operateItem;
    }

    public final void setStyle(String string2) {
        this.style = string2;
    }

    public final void setUgcVideo(UGCVideo uGCVideo) {
        this.ugcVideo = uGCVideo;
    }

    public String toString() {
        String string2 = this.style;
        UGCVideo uGCVideo = this.ugcVideo;
        OperateItem operateItem = this.operateItem;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("TrendingUGCItem(style=");
        stringBuilder.append(string2);
        stringBuilder.append(", ugcVideo=");
        stringBuilder.append(uGCVideo);
        stringBuilder.append(", operateItem=");
        stringBuilder.append(operateItem);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Object object = this.style;
        parcel.writeString((String)object);
        object = this.ugcVideo;
        parcel.writeSerializable((Serializable)object);
        object = this.operateItem;
        if (object == null) {
            n8 = 0;
            parcel.writeInt(0);
        } else {
            int n9 = 1;
            parcel.writeInt(n9);
            ((OperateItem)object).writeToParcel(parcel, n8);
        }
    }
}

