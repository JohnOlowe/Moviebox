/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.compose.foundation.e;
import com.transsion.home.bean.BannerBean$a;
import com.transsion.home.bean.BannerBean$b;
import com.transsion.home.bean.BannerData;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class BannerBean
implements Parcelable {
    public static final int $stable = 0;
    public static final String BANNER_STYLE_HORIZONTAL = "HORIZONTAL";
    public static final Parcelable.Creator CREATOR;
    public static final BannerBean$a Companion;
    private Boolean autoPlay;
    private List banners;
    private String interval;
    private boolean refreshAd;
    private String style;

    static {
        Object object = new BannerBean$a(null);
        Companion = object;
        CREATOR = object = new BannerBean$b();
        $stable = 8;
    }

    public BannerBean() {
        this(null, null, null, false, null, 31, null);
    }

    public BannerBean(Boolean bl, List list2, String string2, boolean bl2, String string3) {
        this.autoPlay = bl;
        this.banners = list2;
        this.interval = string2;
        this.refreshAd = bl2;
        this.style = string3;
    }

    public /* synthetic */ BannerBean(Boolean object, List object2, String object3, boolean bl, String string2, int n8, DefaultConstructorMarker object4) {
        String string3;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object4 = null;
        } else {
            object4 = object;
        }
        int n10 = n8 & 2;
        Object object5 = n10 != 0 ? null : object2;
        n10 = n8 & 4;
        Object object6 = n10 != 0 ? null : object3;
        n10 = n8 & 8;
        if (n10 != 0) {
            bl = false;
        }
        boolean bl2 = bl;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            n8 = 0;
            string3 = null;
        } else {
            string3 = string2;
        }
        object = this;
        object2 = object4;
        object3 = object5;
        this((Boolean)object4, (List)object5, (String)object6, bl2, string3);
    }

    public static /* synthetic */ BannerBean copy$default(BannerBean bannerBean, Boolean bl, List object, String object2, boolean bl2, String string2, int n8, Object object3) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            bl = bannerBean.autoPlay;
        }
        if ((n9 = n8 & 2) != 0) {
            object = bannerBean.banners;
        }
        object3 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object2 = bannerBean.interval;
        }
        String string3 = object2;
        n10 = n8 & 8;
        if (n10 != 0) {
            bl2 = bannerBean.refreshAd;
        }
        boolean bl3 = bl2;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            string2 = bannerBean.style;
        }
        String string4 = string2;
        object = bannerBean;
        object2 = bl;
        Object object4 = object3;
        string2 = string3;
        n8 = bl3 ? 1 : 0;
        object3 = string4;
        return bannerBean.copy(bl, (List)object4, string3, bl3, string4);
    }

    public final Boolean component1() {
        return this.autoPlay;
    }

    public final List component2() {
        return this.banners;
    }

    public final String component3() {
        return this.interval;
    }

    public final boolean component4() {
        return this.refreshAd;
    }

    public final String component5() {
        return this.style;
    }

    public final BannerBean copy(Boolean bl, List list2, String string2, boolean bl2, String string3) {
        BannerBean bannerBean = new BannerBean(bl, list2, string2, bl2, string3);
        return bannerBean;
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof BannerBean;
        if (!bl2) {
            return false;
        }
        object = (BannerBean)object;
        Object object2 = this.autoPlay;
        Object object3 = ((BannerBean)object).autoPlay;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.banners;
        object3 = ((BannerBean)object).banners;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.interval;
        object3 = ((BannerBean)object).interval;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        bl2 = this.refreshAd;
        boolean bl3 = ((BannerBean)object).refreshAd;
        if (bl2 != bl3) {
            return false;
        }
        object2 = this.style;
        object = ((BannerBean)object).style;
        boolean bl4 = Intrinsics.c(object2, object);
        if (!bl4) {
            return false;
        }
        return bl;
    }

    public final Boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final List getBanners() {
        return this.banners;
    }

    public final String getInterval() {
        return this.interval;
    }

    public final boolean getRefreshAd() {
        return this.refreshAd;
    }

    public final String getStyle() {
        return this.style;
    }

    public int hashCode() {
        int n8;
        int n9;
        Boolean bl = this.autoPlay;
        int n10 = 0;
        if (bl == null) {
            n9 = 0;
            bl = null;
        } else {
            n9 = ((Object)bl).hashCode();
        }
        n9 *= 31;
        Object object = this.banners;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.interval;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        n8 = e.a(this.refreshAd);
        n9 = (n9 + n8) * 31;
        object = this.style;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setAutoPlay(Boolean bl) {
        this.autoPlay = bl;
    }

    public final void setBanners(List list2) {
        this.banners = list2;
    }

    public final void setInterval(String string2) {
        this.interval = string2;
    }

    public final void setRefreshAd(boolean bl) {
        this.refreshAd = bl;
    }

    public final void setStyle(String string2) {
        this.style = string2;
    }

    public String toString() {
        Boolean bl = this.autoPlay;
        List list2 = this.banners;
        String string2 = this.interval;
        boolean bl2 = this.refreshAd;
        String string3 = this.style;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("BannerBean(autoPlay=");
        stringBuilder.append(bl);
        stringBuilder.append(", banners=");
        stringBuilder.append(list2);
        stringBuilder.append(", interval=");
        stringBuilder.append(string2);
        stringBuilder.append(", refreshAd=");
        stringBuilder.append(bl2);
        stringBuilder.append(", style=");
        stringBuilder.append(string3);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }

    public final void writeToParcel(Parcel parcel, int n8) {
        Intrinsics.h(parcel, "dest");
        Iterator iterator = this.autoPlay;
        int n9 = 1;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n10 = ((Boolean)((Object)iterator)).booleanValue();
            parcel.writeInt(n10);
        }
        iterator = this.banners;
        if (iterator == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(n9);
            int n11 = iterator.size();
            parcel.writeInt(n11);
            iterator = iterator.iterator();
            while ((n11 = (int)(iterator.hasNext() ? 1 : 0)) != 0) {
                BannerData bannerData = (BannerData)iterator.next();
                if (bannerData == null) {
                    parcel.writeInt(0);
                    continue;
                }
                parcel.writeInt(n9);
                bannerData.writeToParcel(parcel, n8);
            }
        }
        String string2 = this.interval;
        parcel.writeString(string2);
        n8 = this.refreshAd ? 1 : 0;
        parcel.writeInt(n8);
        string2 = this.style;
        parcel.writeString(string2);
    }
}

