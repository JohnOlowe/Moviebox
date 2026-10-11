package com.transsion.shorttv_pugc.bean;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0002\b\u0018\b\b\u0018\u0000 92\u00020\u0001:\u0001:BI\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\u000f¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0016\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u0018\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001bJR\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\b\u0002\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\t\u001a\u00020\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b!\u0010\u001bJ\u0010\u0010\"\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\"\u0010\u0015J\u001a\u0010%\u001a\u00020\u00022\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003¢\u0006\u0004\b%\u0010&R$\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0017\"\u0004\b)\u0010*R,\u0010\u0006\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0018\u00010\u00048\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\u0006\u0010+\u001a\u0004\b,\u0010\u0019\"\u0004\b-\u0010.R$\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\b\u0010/\u001a\u0004\b0\u0010\u001b\"\u0004\b1\u00102R\"\u0010\t\u001a\u00020\u00028\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\t\u00103\u001a\u0004\b4\u0010\u001d\"\u0004\b5\u00106R$\u0010\n\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u000e¢\u0006\u0012\n\u0004\b\n\u0010/\u001a\u0004\b7\u0010\u001b\"\u0004\b8\u00102¨\u0006;"}, d2 = {"Lcom/transsion/shorttv_pugc/bean/BannerBean;", "Landroid/os/Parcelable;", "", "autoPlay", "", "Lcom/transsion/shorttv_pugc/bean/BannerData;", "banners", "", "interval", "refreshAd", "style", "<init>", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/Boolean;", "component2", "()Ljava/util/List;", "component3", "()Ljava/lang/String;", "component4", "()Z", "component5", "copy", "(Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/String;ZLjava/lang/String;)Lcom/transsion/shorttv_pugc/bean/BannerBean;", "toString", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Boolean;", "getAutoPlay", "setAutoPlay", "(Ljava/lang/Boolean;)V", "Ljava/util/List;", "getBanners", "setBanners", "(Ljava/util/List;)V", "Ljava/lang/String;", "getInterval", "setInterval", "(Ljava/lang/String;)V", "Z", "getRefreshAd", "setRefreshAd", "(Z)V", "getStyle", "setStyle", "Companion", "a", "shortTvLib_release"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class BannerBean implements Parcelable {
    public static final String BANNER_STYLE_HORIZONTAL = "HORIZONTAL";
    public static final Parcelable.Creator<BannerBean> CREATOR = new b();
    public static final a Companion = new a((DefaultConstructorMarker) null);
    private Boolean autoPlay;
    private List<BannerData> banners;
    private String interval;
    private boolean refreshAd;
    private String style;

    /* compiled from: source */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    /* compiled from: source */
    public static final class b implements Parcelable.Creator {
        /* renamed from: a */
        public final BannerBean createFromParcel(Parcel parcel) {
            Boolean bool;
            ArrayList arrayList;
            boolean z10;
            Object obj;
            boolean z11;
            Intrinsics.h(parcel, "parcel");
            if (parcel.readInt() == 0) {
                bool = null;
            } else {
                if (parcel.readInt() != 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                bool = Boolean.valueOf(z11);
            }
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int readInt = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(readInt);
                for (int i11 = 0; i11 != readInt; i11++) {
                    if (parcel.readInt() == 0) {
                        obj = null;
                    } else {
                        obj = BannerData.CREATOR.createFromParcel(parcel);
                    }
                    arrayList2.add(obj);
                }
                arrayList = arrayList2;
            }
            String readString = parcel.readString();
            if (parcel.readInt() != 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            return new BannerBean(bool, arrayList, readString, z10, parcel.readString());
        }

        /* renamed from: b */
        public final BannerBean[] newArray(int i11) {
            return new BannerBean[i11];
        }
    }

    public BannerBean() {
        this((Boolean) null, (List) null, (String) null, false, (String) null, 31, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ BannerBean copy$default(BannerBean bannerBean, Boolean bool, List<BannerData> list, String str, boolean z10, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = bannerBean.autoPlay;
        }
        if ((i11 & 2) != 0) {
            list = bannerBean.banners;
        }
        List<BannerData> list2 = list;
        if ((i11 & 4) != 0) {
            str = bannerBean.interval;
        }
        String str3 = str;
        if ((i11 & 8) != 0) {
            z10 = bannerBean.refreshAd;
        }
        boolean z11 = z10;
        if ((i11 & 16) != 0) {
            str2 = bannerBean.style;
        }
        return bannerBean.copy(bool, list2, str3, z11, str2);
    }

    public final Boolean component1() {
        return this.autoPlay;
    }

    public final List<BannerData> component2() {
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

    public final BannerBean copy(Boolean bool, List<BannerData> list, String str, boolean z10, String str2) {
        return new BannerBean(bool, list, str, z10, str2);
    }

    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BannerBean)) {
            return false;
        }
        BannerBean bannerBean = (BannerBean) obj;
        if (Intrinsics.c(this.autoPlay, bannerBean.autoPlay) && Intrinsics.c(this.banners, bannerBean.banners) && Intrinsics.c(this.interval, bannerBean.interval) && this.refreshAd == bannerBean.refreshAd && Intrinsics.c(this.style, bannerBean.style)) {
            return true;
        }
        return false;
    }

    public final Boolean getAutoPlay() {
        return this.autoPlay;
    }

    public final List<BannerData> getBanners() {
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
        int i11;
        int i12;
        int i13;
        Boolean bool = this.autoPlay;
        int i14 = 0;
        if (bool == null) {
            i11 = 0;
        } else {
            i11 = bool.hashCode();
        }
        int i15 = i11 * 31;
        List<BannerData> list = this.banners;
        if (list == null) {
            i12 = 0;
        } else {
            i12 = list.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        String str = this.interval;
        if (str == null) {
            i13 = 0;
        } else {
            i13 = str.hashCode();
        }
        int a11 = (((i16 + i13) * 31) + e.a(this.refreshAd)) * 31;
        String str2 = this.style;
        if (str2 != null) {
            i14 = str2.hashCode();
        }
        return a11 + i14;
    }

    public final void setAutoPlay(Boolean bool) {
        this.autoPlay = bool;
    }

    public final void setBanners(List<BannerData> list) {
        this.banners = list;
    }

    public final void setInterval(String str) {
        this.interval = str;
    }

    public final void setRefreshAd(boolean z10) {
        this.refreshAd = z10;
    }

    public final void setStyle(String str) {
        this.style = str;
    }

    public String toString() {
        Boolean bool = this.autoPlay;
        List<BannerData> list = this.banners;
        String str = this.interval;
        boolean z10 = this.refreshAd;
        String str2 = this.style;
        return "BannerBean(autoPlay=" + bool + ", banners=" + list + ", interval=" + str + ", refreshAd=" + z10 + ", style=" + str2 + ")";
    }

    public final void writeToParcel(Parcel parcel, int i11) {
        Intrinsics.h(parcel, "dest");
        Boolean bool = this.autoPlay;
        if (bool == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(bool.booleanValue() ? 1 : 0);
        }
        List<BannerData> list = this.banners;
        if (list == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeInt(list.size());
            for (BannerData next : list) {
                if (next == null) {
                    parcel.writeInt(0);
                } else {
                    parcel.writeInt(1);
                    next.writeToParcel(parcel, i11);
                }
            }
        }
        parcel.writeString(this.interval);
        parcel.writeInt(this.refreshAd ? 1 : 0);
        parcel.writeString(this.style);
    }

    public BannerBean(Boolean bool, List<BannerData> list, String str, boolean z10, String str2) {
        this.autoPlay = bool;
        this.banners = list;
        this.interval = str;
        this.refreshAd = z10;
        this.style = str2;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ BannerBean(java.lang.Boolean r5, java.util.List r6, java.lang.String r7, boolean r8, java.lang.String r9, int r10, kotlin.jvm.internal.DefaultConstructorMarker r11) {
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
            if (r5 == 0) goto L_0x001b
            r8 = 0
        L_0x001b:
            r3 = r8
            r5 = r10 & 16
            if (r5 == 0) goto L_0x0022
            r10 = r0
            goto L_0x0023
        L_0x0022:
            r10 = r9
        L_0x0023:
            r5 = r4
            r6 = r11
            r7 = r1
            r8 = r2
            r9 = r3
            r5.<init>(r6, r7, r8, r9, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.shorttv_pugc.bean.BannerBean.<init>(java.lang.Boolean, java.util.List, java.lang.String, boolean, java.lang.String, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
