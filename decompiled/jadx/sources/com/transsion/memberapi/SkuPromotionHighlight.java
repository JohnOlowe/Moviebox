package com.transsion.memberapi;

import androidx.annotation.Keep;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B+\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\t¨\u0006\u0016"}, d2 = {"Lcom/transsion/memberapi/SkuPromotionHighlight;", "", "icon", "", "description", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIcon", "()Ljava/lang/String;", "getDescription", "getValue", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SkuPromotionHighlight {
    private final String description;
    private final String icon;
    private final String value;

    public SkuPromotionHighlight() {
        this((String) null, (String) null, (String) null, 7, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ SkuPromotionHighlight copy$default(SkuPromotionHighlight skuPromotionHighlight, String str, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = skuPromotionHighlight.icon;
        }
        if ((i11 & 2) != 0) {
            str2 = skuPromotionHighlight.description;
        }
        if ((i11 & 4) != 0) {
            str3 = skuPromotionHighlight.value;
        }
        return skuPromotionHighlight.copy(str, str2, str3);
    }

    public final String component1() {
        return this.icon;
    }

    public final String component2() {
        return this.description;
    }

    public final String component3() {
        return this.value;
    }

    public final SkuPromotionHighlight copy(String str, String str2, String str3) {
        return new SkuPromotionHighlight(str, str2, str3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuPromotionHighlight)) {
            return false;
        }
        SkuPromotionHighlight skuPromotionHighlight = (SkuPromotionHighlight) obj;
        if (Intrinsics.c(this.icon, skuPromotionHighlight.icon) && Intrinsics.c(this.description, skuPromotionHighlight.description) && Intrinsics.c(this.value, skuPromotionHighlight.value)) {
            return true;
        }
        return false;
    }

    public final String getDescription() {
        return this.description;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final String getValue() {
        return this.value;
    }

    public int hashCode() {
        int i11;
        int i12;
        String str = this.icon;
        int i13 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i14 = i11 * 31;
        String str2 = this.description;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i15 = (i14 + i12) * 31;
        String str3 = this.value;
        if (str3 != null) {
            i13 = str3.hashCode();
        }
        return i15 + i13;
    }

    public String toString() {
        String str = this.icon;
        String str2 = this.description;
        String str3 = this.value;
        return "SkuPromotionHighlight(icon=" + str + ", description=" + str2 + ", value=" + str3 + ")";
    }

    public SkuPromotionHighlight(String str, String str2, String str3) {
        this.icon = str;
        this.description = str2;
        this.value = str3;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkuPromotionHighlight(String str, String str2, String str3, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3);
    }
}
