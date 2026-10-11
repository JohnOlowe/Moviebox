/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import com.transsion.memberapi.SkuPromotionContent;
import com.transsion.memberapi.SkuPromotionCrossScenePolicy;
import com.transsion.memberapi.SkuPromotionSku;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SkuPromotionItem {
    private final SkuPromotionCrossScenePolicy crossScenePolicy;
    private String marketingActivityId;
    private final String marketingActivityItemId;
    private final List placementScenes;
    private final SkuPromotionContent promotionContent;
    private final SkuPromotionSku sku;

    public SkuPromotionItem() {
        this(null, null, null, null, null, null, 63, null);
    }

    public SkuPromotionItem(String string2, String string3, SkuPromotionContent skuPromotionContent, List list2, SkuPromotionSku skuPromotionSku, SkuPromotionCrossScenePolicy skuPromotionCrossScenePolicy) {
        this.marketingActivityId = string2;
        this.marketingActivityItemId = string3;
        this.promotionContent = skuPromotionContent;
        this.placementScenes = list2;
        this.sku = skuPromotionSku;
        this.crossScenePolicy = skuPromotionCrossScenePolicy;
    }

    public /* synthetic */ SkuPromotionItem(String object, String object2, SkuPromotionContent object3, List object4, SkuPromotionSku object5, SkuPromotionCrossScenePolicy object6, int n8, DefaultConstructorMarker object7) {
        SkuPromotionCrossScenePolicy skuPromotionCrossScenePolicy;
        int n9 = n8 & 1;
        if (n9 != 0) {
            n9 = 0;
            object7 = null;
        } else {
            object7 = object;
        }
        int n10 = n8 & 2;
        Object object8 = n10 != 0 ? null : object2;
        n10 = n8 & 4;
        Object object9 = n10 != 0 ? null : object3;
        n10 = n8 & 8;
        Object object10 = n10 != 0 ? null : object4;
        n10 = n8 & 0x10;
        Object object11 = n10 != 0 ? null : object5;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            n8 = 0;
            skuPromotionCrossScenePolicy = null;
        } else {
            skuPromotionCrossScenePolicy = object6;
        }
        object = this;
        object2 = object7;
        object3 = object8;
        object4 = object9;
        object5 = object10;
        object6 = object11;
        this((String)object7, (String)object8, (SkuPromotionContent)object9, (List)object10, (SkuPromotionSku)object11, skuPromotionCrossScenePolicy);
    }

    public static /* synthetic */ SkuPromotionItem copy$default(SkuPromotionItem skuPromotionItem, String string2, String object, SkuPromotionContent object2, List object3, SkuPromotionSku object4, SkuPromotionCrossScenePolicy object5, int n8, Object object6) {
        int n9 = n8 & 1;
        if (n9 != 0) {
            string2 = skuPromotionItem.marketingActivityId;
        }
        if ((n9 = n8 & 2) != 0) {
            object = skuPromotionItem.marketingActivityItemId;
        }
        object6 = object;
        int n10 = n8 & 4;
        if (n10 != 0) {
            object2 = skuPromotionItem.promotionContent;
        }
        SkuPromotionContent skuPromotionContent = object2;
        n10 = n8 & 8;
        if (n10 != 0) {
            object3 = skuPromotionItem.placementScenes;
        }
        List list2 = object3;
        n10 = n8 & 0x10;
        if (n10 != 0) {
            object4 = skuPromotionItem.sku;
        }
        SkuPromotionSku skuPromotionSku = object4;
        n10 = n8 & 0x20;
        if (n10 != 0) {
            object5 = skuPromotionItem.crossScenePolicy;
        }
        SkuPromotionCrossScenePolicy skuPromotionCrossScenePolicy = object5;
        object = skuPromotionItem;
        object2 = string2;
        object3 = object6;
        object4 = skuPromotionContent;
        object5 = list2;
        object6 = skuPromotionCrossScenePolicy;
        return skuPromotionItem.copy(string2, (String)object3, skuPromotionContent, list2, skuPromotionSku, skuPromotionCrossScenePolicy);
    }

    public final String component1() {
        return this.marketingActivityId;
    }

    public final String component2() {
        return this.marketingActivityItemId;
    }

    public final SkuPromotionContent component3() {
        return this.promotionContent;
    }

    public final List component4() {
        return this.placementScenes;
    }

    public final SkuPromotionSku component5() {
        return this.sku;
    }

    public final SkuPromotionCrossScenePolicy component6() {
        return this.crossScenePolicy;
    }

    public final SkuPromotionItem copy(String string2, String string3, SkuPromotionContent skuPromotionContent, List list2, SkuPromotionSku skuPromotionSku, SkuPromotionCrossScenePolicy skuPromotionCrossScenePolicy) {
        SkuPromotionItem skuPromotionItem = new SkuPromotionItem(string2, string3, skuPromotionContent, list2, skuPromotionSku, skuPromotionCrossScenePolicy);
        return skuPromotionItem;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SkuPromotionItem;
        if (!bl2) {
            return false;
        }
        object = (SkuPromotionItem)object;
        Object object2 = this.marketingActivityId;
        Object object3 = ((SkuPromotionItem)object).marketingActivityId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.marketingActivityItemId;
        object3 = ((SkuPromotionItem)object).marketingActivityItemId;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.promotionContent;
        object3 = ((SkuPromotionItem)object).promotionContent;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.placementScenes;
        object3 = ((SkuPromotionItem)object).placementScenes;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.sku;
        object3 = ((SkuPromotionItem)object).sku;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.crossScenePolicy;
        object = ((SkuPromotionItem)object).crossScenePolicy;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final SkuPromotionCrossScenePolicy getCrossScenePolicy() {
        return this.crossScenePolicy;
    }

    public final String getMarketingActivityId() {
        return this.marketingActivityId;
    }

    public final String getMarketingActivityItemId() {
        return this.marketingActivityItemId;
    }

    public final List getPlacementScenes() {
        return this.placementScenes;
    }

    public final SkuPromotionContent getPromotionContent() {
        return this.promotionContent;
    }

    public final SkuPromotionSku getSku() {
        return this.sku;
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
        Object object = this.marketingActivityItemId;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.promotionContent;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((SkuPromotionContent)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.placementScenes;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.sku;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((SkuPromotionSku)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.crossScenePolicy;
        if (object != null) {
            n10 = ((SkuPromotionCrossScenePolicy)object).hashCode();
        }
        return n9 + n10;
    }

    public final void setMarketingActivityId(String string2) {
        this.marketingActivityId = string2;
    }

    public String toString() {
        String string2 = this.marketingActivityId;
        String string3 = this.marketingActivityItemId;
        SkuPromotionContent skuPromotionContent = this.promotionContent;
        List list2 = this.placementScenes;
        SkuPromotionSku skuPromotionSku = this.sku;
        SkuPromotionCrossScenePolicy skuPromotionCrossScenePolicy = this.crossScenePolicy;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SkuPromotionItem(marketingActivityId=");
        stringBuilder.append(string2);
        stringBuilder.append(", marketingActivityItemId=");
        stringBuilder.append(string3);
        stringBuilder.append(", promotionContent=");
        stringBuilder.append(skuPromotionContent);
        stringBuilder.append(", placementScenes=");
        stringBuilder.append(list2);
        stringBuilder.append(", sku=");
        stringBuilder.append(skuPromotionSku);
        stringBuilder.append(", crossScenePolicy=");
        stringBuilder.append(skuPromotionCrossScenePolicy);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

