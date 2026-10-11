/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SkuPromotionDto {
    private final String endTime;
    private final List items;
    private final String marketingActivityId;
    private final String startTime;

    public SkuPromotionDto() {
        this(null, null, null, null, 15, null);
    }

    public SkuPromotionDto(String string2, String string3, String string4, List list2) {
        this.marketingActivityId = string2;
        this.startTime = string3;
        this.endTime = string4;
        this.items = list2;
    }

    public /* synthetic */ SkuPromotionDto(String string2, String string3, String string4, List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = null;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = null;
        }
        if ((n8 &= 8) != 0) {
            list2 = null;
        }
        this(string2, string3, string4, list2);
    }

    public static /* synthetic */ SkuPromotionDto copy$default(SkuPromotionDto skuPromotionDto, String string2, String string3, String string4, List list2, int n8, Object object) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = skuPromotionDto.marketingActivityId;
        }
        if ((n9 = n8 & 2) != 0) {
            string3 = skuPromotionDto.startTime;
        }
        if ((n9 = n8 & 4) != 0) {
            string4 = skuPromotionDto.endTime;
        }
        if ((n8 &= 8) != 0) {
            list2 = skuPromotionDto.items;
        }
        return skuPromotionDto.copy(string2, string3, string4, list2);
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

    public final List component4() {
        return this.items;
    }

    public final SkuPromotionDto copy(String string2, String string3, String string4, List list2) {
        SkuPromotionDto skuPromotionDto = new SkuPromotionDto(string2, string3, string4, list2);
        return skuPromotionDto;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SkuPromotionDto;
        if (!bl2) {
            return false;
        }
        object = (SkuPromotionDto)object;
        Object object2 = this.marketingActivityId;
        String string2 = ((SkuPromotionDto)object).marketingActivityId;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.startTime;
        string2 = ((SkuPromotionDto)object).startTime;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.endTime;
        string2 = ((SkuPromotionDto)object).endTime;
        bl2 = Intrinsics.c(object2, string2);
        if (!bl2) {
            return false;
        }
        object2 = this.items;
        object = ((SkuPromotionDto)object).items;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getEndTime() {
        return this.endTime;
    }

    public final List getItems() {
        return this.items;
    }

    public final String getMarketingActivityId() {
        return this.marketingActivityId;
    }

    public final String getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.marketingActivityId;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.startTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.endTime;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.items;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.marketingActivityId;
        String string3 = this.startTime;
        String string4 = this.endTime;
        List list2 = this.items;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SkuPromotionDto(marketingActivityId=");
        stringBuilder.append(string2);
        stringBuilder.append(", startTime=");
        stringBuilder.append(string3);
        stringBuilder.append(", endTime=");
        stringBuilder.append(string4);
        stringBuilder.append(", items=");
        stringBuilder.append(list2);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

