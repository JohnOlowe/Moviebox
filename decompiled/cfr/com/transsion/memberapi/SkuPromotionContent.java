/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SkuPromotionContent {
    private final Integer countdownHours;
    private final List skuHighlights;
    private final String subTitle;
    private final String title;

    public SkuPromotionContent() {
        this(null, null, null, null, 15, null);
    }

    public SkuPromotionContent(String string2, String string3, List list2, Integer n8) {
        this.title = string2;
        this.subTitle = string3;
        this.skuHighlights = list2;
        this.countdownHours = n8;
    }

    public /* synthetic */ SkuPromotionContent(String string2, String string3, List list2, Integer n8, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = null;
        }
        if ((n10 = n9 & 2) != 0) {
            string3 = null;
        }
        if ((n10 = n9 & 4) != 0) {
            list2 = null;
        }
        if ((n9 &= 8) != 0) {
            n8 = null;
        }
        this(string2, string3, list2, n8);
    }

    public static /* synthetic */ SkuPromotionContent copy$default(SkuPromotionContent skuPromotionContent, String string2, String string3, List list2, Integer n8, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = skuPromotionContent.title;
        }
        if ((n10 = n9 & 2) != 0) {
            string3 = skuPromotionContent.subTitle;
        }
        if ((n10 = n9 & 4) != 0) {
            list2 = skuPromotionContent.skuHighlights;
        }
        if ((n9 &= 8) != 0) {
            n8 = skuPromotionContent.countdownHours;
        }
        return skuPromotionContent.copy(string2, string3, list2, n8);
    }

    public final String component1() {
        return this.title;
    }

    public final String component2() {
        return this.subTitle;
    }

    public final List component3() {
        return this.skuHighlights;
    }

    public final Integer component4() {
        return this.countdownHours;
    }

    public final SkuPromotionContent copy(String string2, String string3, List list2, Integer n8) {
        SkuPromotionContent skuPromotionContent = new SkuPromotionContent(string2, string3, list2, n8);
        return skuPromotionContent;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SkuPromotionContent;
        if (!bl2) {
            return false;
        }
        object = (SkuPromotionContent)object;
        Object object2 = this.title;
        Object object3 = ((SkuPromotionContent)object).title;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.subTitle;
        object3 = ((SkuPromotionContent)object).subTitle;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.skuHighlights;
        object3 = ((SkuPromotionContent)object).skuHighlights;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.countdownHours;
        object = ((SkuPromotionContent)object).countdownHours;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final Integer getCountdownHours() {
        return this.countdownHours;
    }

    public final List getSkuHighlights() {
        return this.skuHighlights;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.title;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.subTitle;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.skuHighlights;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.countdownHours;
        if (object != null) {
            n10 = object.hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.title;
        String string3 = this.subTitle;
        List list2 = this.skuHighlights;
        Integer n8 = this.countdownHours;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SkuPromotionContent(title=");
        stringBuilder.append(string2);
        stringBuilder.append(", subTitle=");
        stringBuilder.append(string3);
        stringBuilder.append(", skuHighlights=");
        stringBuilder.append(list2);
        stringBuilder.append(", countdownHours=");
        stringBuilder.append(n8);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

