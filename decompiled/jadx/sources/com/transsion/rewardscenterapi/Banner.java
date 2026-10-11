package com.transsion.rewardscenterapi;

import androidx.annotation.Keep;
import androidx.compose.foundation.e;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B5\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\bHÆ\u0003J7\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00032\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u001d"}, d2 = {"Lcom/transsion/rewardscenterapi/Banner;", "Ljava/io/Serializable;", "enable", "", "imageUrl", "", "skuId", "sku", "Lcom/transsion/rewardscenterapi/SkuPoint;", "<init>", "(ZLjava/lang/String;Ljava/lang/String;Lcom/transsion/rewardscenterapi/SkuPoint;)V", "getEnable", "()Z", "getImageUrl", "()Ljava/lang/String;", "getSkuId", "getSku", "()Lcom/transsion/rewardscenterapi/SkuPoint;", "component1", "component2", "component3", "component4", "copy", "equals", "other", "", "hashCode", "", "toString", "RewardsCenterApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class Banner implements Serializable {
    private final boolean enable;
    private final String imageUrl;
    private final SkuPoint sku;
    private final String skuId;

    public Banner() {
        this(false, (String) null, (String) null, (SkuPoint) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ Banner copy$default(Banner banner, boolean z10, String str, String str2, SkuPoint skuPoint, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z10 = banner.enable;
        }
        if ((i11 & 2) != 0) {
            str = banner.imageUrl;
        }
        if ((i11 & 4) != 0) {
            str2 = banner.skuId;
        }
        if ((i11 & 8) != 0) {
            skuPoint = banner.sku;
        }
        return banner.copy(z10, str, str2, skuPoint);
    }

    public final boolean component1() {
        return this.enable;
    }

    public final String component2() {
        return this.imageUrl;
    }

    public final String component3() {
        return this.skuId;
    }

    public final SkuPoint component4() {
        return this.sku;
    }

    public final Banner copy(boolean z10, String str, String str2, SkuPoint skuPoint) {
        return new Banner(z10, str, str2, skuPoint);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Banner)) {
            return false;
        }
        Banner banner = (Banner) obj;
        if (this.enable == banner.enable && Intrinsics.c(this.imageUrl, banner.imageUrl) && Intrinsics.c(this.skuId, banner.skuId) && Intrinsics.c(this.sku, banner.sku)) {
            return true;
        }
        return false;
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final SkuPoint getSku() {
        return this.sku;
    }

    public final String getSkuId() {
        return this.skuId;
    }

    public int hashCode() {
        int i11;
        int i12;
        int a11 = e.a(this.enable) * 31;
        String str = this.imageUrl;
        int i13 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i14 = (a11 + i11) * 31;
        String str2 = this.skuId;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i15 = (i14 + i12) * 31;
        SkuPoint skuPoint = this.sku;
        if (skuPoint != null) {
            i13 = skuPoint.hashCode();
        }
        return i15 + i13;
    }

    public String toString() {
        boolean z10 = this.enable;
        String str = this.imageUrl;
        String str2 = this.skuId;
        SkuPoint skuPoint = this.sku;
        return "Banner(enable=" + z10 + ", imageUrl=" + str + ", skuId=" + str2 + ", sku=" + skuPoint + ")";
    }

    public Banner(boolean z10, String str, String str2, SkuPoint skuPoint) {
        this.enable = z10;
        this.imageUrl = str;
        this.skuId = str2;
        this.sku = skuPoint;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ Banner(boolean z10, String str, String str2, SkuPoint skuPoint, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? false : z10, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? null : str2, (i11 & 8) != 0 ? null : skuPoint);
    }
}
