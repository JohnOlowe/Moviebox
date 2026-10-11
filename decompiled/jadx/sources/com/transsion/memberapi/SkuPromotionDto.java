package com.transsion.memberapi;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001B=\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J?\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0019\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/transsion/memberapi/SkuPromotionDto;", "", "marketingActivityId", "", "startTime", "endTime", "items", "", "Lcom/transsion/memberapi/SkuPromotionItem;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getMarketingActivityId", "()Ljava/lang/String;", "getStartTime", "getEndTime", "getItems", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SkuPromotionDto {
    private final String endTime;
    private final List<SkuPromotionItem> items;
    private final String marketingActivityId;
    private final String startTime;

    public SkuPromotionDto() {
        this((String) null, (String) null, (String) null, (List) null, 15, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ SkuPromotionDto copy$default(SkuPromotionDto skuPromotionDto, String str, String str2, String str3, List<SkuPromotionItem> list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = skuPromotionDto.marketingActivityId;
        }
        if ((i11 & 2) != 0) {
            str2 = skuPromotionDto.startTime;
        }
        if ((i11 & 4) != 0) {
            str3 = skuPromotionDto.endTime;
        }
        if ((i11 & 8) != 0) {
            list = skuPromotionDto.items;
        }
        return skuPromotionDto.copy(str, str2, str3, list);
    }

    public final String component1() {
        return this.marketingActivityId;
    }

    public final String component2() {
        return this.startTime;
    }

    public final String component3() {
        return this.endTime;
    }

    public final List<SkuPromotionItem> component4() {
        return this.items;
    }

    public final SkuPromotionDto copy(String str, String str2, String str3, List<SkuPromotionItem> list) {
        return new SkuPromotionDto(str, str2, str3, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuPromotionDto)) {
            return false;
        }
        SkuPromotionDto skuPromotionDto = (SkuPromotionDto) obj;
        if (Intrinsics.c(this.marketingActivityId, skuPromotionDto.marketingActivityId) && Intrinsics.c(this.startTime, skuPromotionDto.startTime) && Intrinsics.c(this.endTime, skuPromotionDto.endTime) && Intrinsics.c(this.items, skuPromotionDto.items)) {
            return true;
        }
        return false;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final List<SkuPromotionItem> getItems() {
        return this.items;
    }

    public final String getMarketingActivityId() {
        return this.marketingActivityId;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        String str = this.marketingActivityId;
        int i14 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i15 = i11 * 31;
        String str2 = this.startTime;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i16 = (i15 + i12) * 31;
        String str3 = this.endTime;
        if (str3 == null) {
            i13 = 0;
        } else {
            i13 = str3.hashCode();
        }
        int i17 = (i16 + i13) * 31;
        List<SkuPromotionItem> list = this.items;
        if (list != null) {
            i14 = list.hashCode();
        }
        return i17 + i14;
    }

    public String toString() {
        String str = this.marketingActivityId;
        String str2 = this.startTime;
        String str3 = this.endTime;
        List<SkuPromotionItem> list = this.items;
        return "SkuPromotionDto(marketingActivityId=" + str + ", startTime=" + str2 + ", endTime=" + str3 + ", items=" + list + ")";
    }

    public SkuPromotionDto(String str, String str2, String str3, List<SkuPromotionItem> list) {
        this.marketingActivityId = str;
        this.startTime = str2;
        this.endTime = str3;
        this.items = list;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SkuPromotionDto(String str, String str2, String str3, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : str2, (i11 & 4) != 0 ? null : str3, (i11 & 8) != 0 ? null : list);
    }
}
