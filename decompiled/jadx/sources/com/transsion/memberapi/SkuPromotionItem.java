package com.transsion.memberapi;

import androidx.annotation.Keep;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\b\u0018\u00002\u00020\u0001BU\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000e\u0010\u000fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010 \u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\rHÆ\u0003JW\u0010#\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rHÆ\u0001J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010'\u001a\u00020(HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\r¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001c¨\u0006*"}, d2 = {"Lcom/transsion/memberapi/SkuPromotionItem;", "", "marketingActivityId", "", "marketingActivityItemId", "promotionContent", "Lcom/transsion/memberapi/SkuPromotionContent;", "placementScenes", "", "Lcom/transsion/memberapi/SkuPromotionPlacementScene;", "sku", "Lcom/transsion/memberapi/SkuPromotionSku;", "crossScenePolicy", "Lcom/transsion/memberapi/SkuPromotionCrossScenePolicy;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/transsion/memberapi/SkuPromotionContent;Ljava/util/List;Lcom/transsion/memberapi/SkuPromotionSku;Lcom/transsion/memberapi/SkuPromotionCrossScenePolicy;)V", "getMarketingActivityId", "()Ljava/lang/String;", "setMarketingActivityId", "(Ljava/lang/String;)V", "getMarketingActivityItemId", "getPromotionContent", "()Lcom/transsion/memberapi/SkuPromotionContent;", "getPlacementScenes", "()Ljava/util/List;", "getSku", "()Lcom/transsion/memberapi/SkuPromotionSku;", "getCrossScenePolicy", "()Lcom/transsion/memberapi/SkuPromotionCrossScenePolicy;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "MemberApi_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
@Keep
/* compiled from: source */
public final class SkuPromotionItem {
    private final SkuPromotionCrossScenePolicy crossScenePolicy;
    private String marketingActivityId;
    private final String marketingActivityItemId;
    private final List<SkuPromotionPlacementScene> placementScenes;
    private final SkuPromotionContent promotionContent;
    private final SkuPromotionSku sku;

    public SkuPromotionItem() {
        this((String) null, (String) null, (SkuPromotionContent) null, (List) null, (SkuPromotionSku) null, (SkuPromotionCrossScenePolicy) null, 63, (DefaultConstructorMarker) null);
    }

    public static /* synthetic */ SkuPromotionItem copy$default(SkuPromotionItem skuPromotionItem, String str, String str2, SkuPromotionContent skuPromotionContent, List<SkuPromotionPlacementScene> list, SkuPromotionSku skuPromotionSku, SkuPromotionCrossScenePolicy skuPromotionCrossScenePolicy, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = skuPromotionItem.marketingActivityId;
        }
        if ((i11 & 2) != 0) {
            str2 = skuPromotionItem.marketingActivityItemId;
        }
        String str3 = str2;
        if ((i11 & 4) != 0) {
            skuPromotionContent = skuPromotionItem.promotionContent;
        }
        SkuPromotionContent skuPromotionContent2 = skuPromotionContent;
        if ((i11 & 8) != 0) {
            list = skuPromotionItem.placementScenes;
        }
        List<SkuPromotionPlacementScene> list2 = list;
        if ((i11 & 16) != 0) {
            skuPromotionSku = skuPromotionItem.sku;
        }
        SkuPromotionSku skuPromotionSku2 = skuPromotionSku;
        if ((i11 & 32) != 0) {
            skuPromotionCrossScenePolicy = skuPromotionItem.crossScenePolicy;
        }
        return skuPromotionItem.copy(str, str3, skuPromotionContent2, list2, skuPromotionSku2, skuPromotionCrossScenePolicy);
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

    public final List<SkuPromotionPlacementScene> component4() {
        return this.placementScenes;
    }

    public final SkuPromotionSku component5() {
        return this.sku;
    }

    public final SkuPromotionCrossScenePolicy component6() {
        return this.crossScenePolicy;
    }

    public final SkuPromotionItem copy(String str, String str2, SkuPromotionContent skuPromotionContent, List<SkuPromotionPlacementScene> list, SkuPromotionSku skuPromotionSku, SkuPromotionCrossScenePolicy skuPromotionCrossScenePolicy) {
        return new SkuPromotionItem(str, str2, skuPromotionContent, list, skuPromotionSku, skuPromotionCrossScenePolicy);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SkuPromotionItem)) {
            return false;
        }
        SkuPromotionItem skuPromotionItem = (SkuPromotionItem) obj;
        if (Intrinsics.c(this.marketingActivityId, skuPromotionItem.marketingActivityId) && Intrinsics.c(this.marketingActivityItemId, skuPromotionItem.marketingActivityItemId) && Intrinsics.c(this.promotionContent, skuPromotionItem.promotionContent) && Intrinsics.c(this.placementScenes, skuPromotionItem.placementScenes) && Intrinsics.c(this.sku, skuPromotionItem.sku) && Intrinsics.c(this.crossScenePolicy, skuPromotionItem.crossScenePolicy)) {
            return true;
        }
        return false;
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

    public final List<SkuPromotionPlacementScene> getPlacementScenes() {
        return this.placementScenes;
    }

    public final SkuPromotionContent getPromotionContent() {
        return this.promotionContent;
    }

    public final SkuPromotionSku getSku() {
        return this.sku;
    }

    public int hashCode() {
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        String str = this.marketingActivityId;
        int i16 = 0;
        if (str == null) {
            i11 = 0;
        } else {
            i11 = str.hashCode();
        }
        int i17 = i11 * 31;
        String str2 = this.marketingActivityItemId;
        if (str2 == null) {
            i12 = 0;
        } else {
            i12 = str2.hashCode();
        }
        int i18 = (i17 + i12) * 31;
        SkuPromotionContent skuPromotionContent = this.promotionContent;
        if (skuPromotionContent == null) {
            i13 = 0;
        } else {
            i13 = skuPromotionContent.hashCode();
        }
        int i19 = (i18 + i13) * 31;
        List<SkuPromotionPlacementScene> list = this.placementScenes;
        if (list == null) {
            i14 = 0;
        } else {
            i14 = list.hashCode();
        }
        int i20 = (i19 + i14) * 31;
        SkuPromotionSku skuPromotionSku = this.sku;
        if (skuPromotionSku == null) {
            i15 = 0;
        } else {
            i15 = skuPromotionSku.hashCode();
        }
        int i21 = (i20 + i15) * 31;
        SkuPromotionCrossScenePolicy skuPromotionCrossScenePolicy = this.crossScenePolicy;
        if (skuPromotionCrossScenePolicy != null) {
            i16 = skuPromotionCrossScenePolicy.hashCode();
        }
        return i21 + i16;
    }

    public final void setMarketingActivityId(String str) {
        this.marketingActivityId = str;
    }

    public String toString() {
        String str = this.marketingActivityId;
        String str2 = this.marketingActivityItemId;
        SkuPromotionContent skuPromotionContent = this.promotionContent;
        List<SkuPromotionPlacementScene> list = this.placementScenes;
        SkuPromotionSku skuPromotionSku = this.sku;
        SkuPromotionCrossScenePolicy skuPromotionCrossScenePolicy = this.crossScenePolicy;
        return "SkuPromotionItem(marketingActivityId=" + str + ", marketingActivityItemId=" + str2 + ", promotionContent=" + skuPromotionContent + ", placementScenes=" + list + ", sku=" + skuPromotionSku + ", crossScenePolicy=" + skuPromotionCrossScenePolicy + ")";
    }

    public SkuPromotionItem(String str, String str2, SkuPromotionContent skuPromotionContent, List<SkuPromotionPlacementScene> list, SkuPromotionSku skuPromotionSku, SkuPromotionCrossScenePolicy skuPromotionCrossScenePolicy) {
        this.marketingActivityId = str;
        this.marketingActivityItemId = str2;
        this.promotionContent = skuPromotionContent;
        this.placementScenes = list;
        this.sku = skuPromotionSku;
        this.crossScenePolicy = skuPromotionCrossScenePolicy;
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ SkuPromotionItem(java.lang.String r6, java.lang.String r7, com.transsion.memberapi.SkuPromotionContent r8, java.util.List r9, com.transsion.memberapi.SkuPromotionSku r10, com.transsion.memberapi.SkuPromotionCrossScenePolicy r11, int r12, kotlin.jvm.internal.DefaultConstructorMarker r13) {
        /*
            r5 = this;
            r13 = r12 & 1
            r0 = 0
            if (r13 == 0) goto L_0x0007
            r13 = r0
            goto L_0x0008
        L_0x0007:
            r13 = r6
        L_0x0008:
            r6 = r12 & 2
            if (r6 == 0) goto L_0x000e
            r1 = r0
            goto L_0x000f
        L_0x000e:
            r1 = r7
        L_0x000f:
            r6 = r12 & 4
            if (r6 == 0) goto L_0x0015
            r2 = r0
            goto L_0x0016
        L_0x0015:
            r2 = r8
        L_0x0016:
            r6 = r12 & 8
            if (r6 == 0) goto L_0x001c
            r3 = r0
            goto L_0x001d
        L_0x001c:
            r3 = r9
        L_0x001d:
            r6 = r12 & 16
            if (r6 == 0) goto L_0x0023
            r4 = r0
            goto L_0x0024
        L_0x0023:
            r4 = r10
        L_0x0024:
            r6 = r12 & 32
            if (r6 == 0) goto L_0x002a
            r12 = r0
            goto L_0x002b
        L_0x002a:
            r12 = r11
        L_0x002b:
            r6 = r5
            r7 = r13
            r8 = r1
            r9 = r2
            r10 = r3
            r11 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.transsion.memberapi.SkuPromotionItem.<init>(java.lang.String, java.lang.String, com.transsion.memberapi.SkuPromotionContent, java.util.List, com.transsion.memberapi.SkuPromotionSku, com.transsion.memberapi.SkuPromotionCrossScenePolicy, int, kotlin.jvm.internal.DefaultConstructorMarker):void");
    }
}
