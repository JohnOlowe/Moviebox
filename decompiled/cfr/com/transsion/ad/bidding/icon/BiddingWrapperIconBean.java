/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ad.bidding.icon;

import androidx.compose.animation.core.r;
import androidx.compose.foundation.e;
import com.hisavana.common.bean.TAdNativeInfo;
import com.transsion.ad.bidding.icon.BiddingWrapperIconBean$a;
import com.transsion.ad.ps.model.RecommendInfo;
import java.io.Serializable;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class BiddingWrapperIconBean
implements Serializable {
    public static final BiddingWrapperIconBean$a Companion;
    public static final int WRAPPER_ICON_ITEM_HI = 2;
    public static final int WRAPPER_ICON_ITEM_PS = 1;
    private double ecpm;
    private boolean isDisplay;
    private TAdNativeInfo nativeInfo;
    private RecommendInfo recommendInfo;
    private int type;

    static {
        BiddingWrapperIconBean$a biddingWrapperIconBean$a;
        Companion = biddingWrapperIconBean$a = new BiddingWrapperIconBean$a(null);
    }

    public BiddingWrapperIconBean(int n8, RecommendInfo recommendInfo, TAdNativeInfo tAdNativeInfo, double d9, boolean bl) {
        this.type = n8;
        this.recommendInfo = recommendInfo;
        this.nativeInfo = tAdNativeInfo;
        this.ecpm = d9;
        this.isDisplay = bl;
    }

    public /* synthetic */ BiddingWrapperIconBean(int n8, RecommendInfo recommendInfo, TAdNativeInfo tAdNativeInfo, double d9, boolean bl, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 8;
        if (n10 != 0) {
            d9 = 0.0;
        }
        double d10 = d9;
        int n11 = n9 & 0x10;
        if (n11 != 0) {
            bl = false;
        }
        this(n8, recommendInfo, tAdNativeInfo, d10, bl);
    }

    public static /* synthetic */ BiddingWrapperIconBean copy$default(BiddingWrapperIconBean biddingWrapperIconBean, int n8, RecommendInfo serializable, TAdNativeInfo tAdNativeInfo, double d9, boolean bl, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            n8 = biddingWrapperIconBean.type;
        }
        if ((n10 = n9 & 2) != 0) {
            serializable = biddingWrapperIconBean.recommendInfo;
        }
        object = serializable;
        int n11 = n9 & 4;
        if (n11 != 0) {
            tAdNativeInfo = biddingWrapperIconBean.nativeInfo;
        }
        TAdNativeInfo tAdNativeInfo2 = tAdNativeInfo;
        n11 = n9 & 8;
        if (n11 != 0) {
            d9 = biddingWrapperIconBean.ecpm;
        }
        double d10 = d9;
        n11 = n9 & 0x10;
        if (n11 != 0) {
            bl = biddingWrapperIconBean.isDisplay;
        }
        serializable = biddingWrapperIconBean;
        n10 = bl ? 1 : 0;
        return biddingWrapperIconBean.copy(n8, (RecommendInfo)object, tAdNativeInfo2, d10, bl);
    }

    public final int component1() {
        return this.type;
    }

    public final RecommendInfo component2() {
        return this.recommendInfo;
    }

    public final TAdNativeInfo component3() {
        return this.nativeInfo;
    }

    public final double component4() {
        return this.ecpm;
    }

    public final boolean component5() {
        return this.isDisplay;
    }

    public final BiddingWrapperIconBean copy(int n8, RecommendInfo recommendInfo, TAdNativeInfo tAdNativeInfo, double d9, boolean bl) {
        BiddingWrapperIconBean biddingWrapperIconBean = new BiddingWrapperIconBean(n8, recommendInfo, tAdNativeInfo, d9, bl);
        return biddingWrapperIconBean;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        int n8 = object instanceof BiddingWrapperIconBean;
        if (n8 == 0) {
            return false;
        }
        object = (BiddingWrapperIconBean)object;
        n8 = this.type;
        int n9 = ((BiddingWrapperIconBean)object).type;
        if (n8 != n9) {
            return false;
        }
        Object object2 = this.recommendInfo;
        Object object3 = ((BiddingWrapperIconBean)object).recommendInfo;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        object2 = this.nativeInfo;
        object3 = ((BiddingWrapperIconBean)object).nativeInfo;
        n8 = Intrinsics.c(object2, object3) ? 1 : 0;
        if (n8 == 0) {
            return false;
        }
        double d9 = this.ecpm;
        double d10 = ((BiddingWrapperIconBean)object).ecpm;
        n8 = Double.compare(d9, d10);
        if (n8 != 0) {
            return false;
        }
        n8 = this.isDisplay ? 1 : 0;
        int n10 = ((BiddingWrapperIconBean)object).isDisplay;
        if (n8 != n10) {
            return false;
        }
        return bl;
    }

    public final double getEcpm() {
        return this.ecpm;
    }

    public final TAdNativeInfo getNativeInfo() {
        return this.nativeInfo;
    }

    public final RecommendInfo getRecommendInfo() {
        return this.recommendInfo;
    }

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        int n8;
        int n9 = this.type * 31;
        Object object = this.recommendInfo;
        int n10 = 0;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((RecommendInfo)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.nativeInfo;
        if (object != null) {
            n10 = object.hashCode();
        }
        n9 = (n9 + n10) * 31;
        n8 = r.a(this.ecpm);
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.isDisplay);
        return n9 + n8;
    }

    public final boolean isDisplay() {
        return this.isDisplay;
    }

    public final void setDisplay(boolean bl) {
        this.isDisplay = bl;
    }

    public final void setEcpm(double d9) {
        this.ecpm = d9;
    }

    public final void setNativeInfo(TAdNativeInfo tAdNativeInfo) {
        this.nativeInfo = tAdNativeInfo;
    }

    public final void setRecommendInfo(RecommendInfo recommendInfo) {
        this.recommendInfo = recommendInfo;
    }

    public final void setType(int n8) {
        this.type = n8;
    }

    public String toString() {
        int n8 = this.type;
        RecommendInfo recommendInfo = this.recommendInfo;
        TAdNativeInfo tAdNativeInfo = this.nativeInfo;
        double d9 = this.ecpm;
        boolean bl = this.isDisplay;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BiddingWrapperIconBean(type=");
        stringBuilder.append(n8);
        stringBuilder.append(", recommendInfo=");
        stringBuilder.append(recommendInfo);
        stringBuilder.append(", nativeInfo=");
        stringBuilder.append(tAdNativeInfo);
        stringBuilder.append(", ecpm=");
        stringBuilder.append(d9);
        stringBuilder.append(", isDisplay=");
        stringBuilder.append(bl);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

