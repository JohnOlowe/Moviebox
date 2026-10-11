/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.member.promotion;

import com.transsion.memberapi.SkuPromotionContent;
import com.transsion.memberapi.SkuPromotionCrossScenePolicy;
import com.transsion.memberapi.SkuPromotionDto;
import com.transsion.memberapi.SkuPromotionHighlight;
import com.transsion.memberapi.SkuPromotionItem;
import com.transsion.memberapi.SkuPromotionPlacementScene;
import com.transsion.memberapi.SkuPromotionSku;
import java.util.List;
import kotlin.collections.CollectionsKt;

public final class x {
    public static final x a;
    private static boolean b;
    public static final int c;

    static {
        x x8;
        a = x8 = new x();
        c = 8;
    }

    private x() {
    }

    public final SkuPromotionDto a() {
        SkuPromotionItem skuPromotionItem;
        Object object = "https://cbiexpress.com/site/cbiexpress.com/image/catalog/home/location.png";
        Object object2 = new SkuPromotionHighlight((String)object, "Premium\nContents", "");
        SkuPromotionHighlight skuPromotionHighlight = new SkuPromotionHighlight((String)object, "High\nQuality", "x2");
        Object object3 = new SkuPromotionHighlight((String)object, "No\nAds", "x3");
        int n8 = 3;
        Object object4 = new SkuPromotionHighlight[n8];
        object4[0] = object2;
        int n9 = 1;
        object4[n9] = skuPromotionHighlight;
        int n10 = 2;
        object4[n10] = object3;
        object3 = CollectionsKt.o(object4);
        object4 = 12;
        SkuPromotionContent skuPromotionContent = new SkuPromotionContent("Limited Time Premium Offer", "Get Premium now and enjoy!", (List)object3, (Integer)object4);
        object4 = 200;
        Object object5 = "MARKETING_PLACEMENT_FREQUENCY_MODE_UNSPECIFIED";
        object3 = new SkuPromotionPlacementScene("MARKETING_PLACEMENT_SCENE_TYPE_OFFER_POPUP", (String)object5, (Integer)object4, "300");
        String string2 = "60";
        SkuPromotionPlacementScene skuPromotionPlacementScene = new SkuPromotionPlacementScene("MARKETING_PLACEMENT_SCENE_TYPE_IN_APP_PUSH", (String)object5, (Integer)object4, string2);
        SkuPromotionPlacementScene skuPromotionPlacementScene2 = new SkuPromotionPlacementScene("MARKETING_PLACEMENT_SCENE_TYPE_RETENTION_POPUP", (String)object5, (Integer)object4, string2);
        object = new SkuPromotionPlacementScene[n8];
        object[0] = object3;
        object[n9] = skuPromotionPlacementScene;
        object[n10] = skuPromotionPlacementScene2;
        object = CollectionsKt.o(object);
        object5 = object4;
        Double d9 = 2.99;
        Double d10 = 0.0;
        Double d11 = 0.99;
        Integer n11 = 67;
        Integer n12 = n10;
        object4 = new SkuPromotionSku("4114127219650447624", "string", "\u20b9", d9, "string", "string", "string", "string", "$2.99/week", "string", "month", "2", "\u20b9", d10, "string", "string", "string", d11, n11, n12);
        SkuPromotionCrossScenePolicy skuPromotionCrossScenePolicy = new SkuPromotionCrossScenePolicy("string");
        object2 = skuPromotionItem;
        skuPromotionItem = new SkuPromotionItem(null, "\u8425\u9500\u6d3b\u52a8\u9879ID", skuPromotionContent, (List)object, (SkuPromotionSku)object4, skuPromotionCrossScenePolicy, 1, null);
        object2 = CollectionsKt.e(skuPromotionItem);
        SkuPromotionDto skuPromotionDto = new SkuPromotionDto("\u8425\u9500\u6d3b\u52a8ID", "\u6d3b\u52a8\u5f00\u59cb\u65f6\u95f4\uff0cUnix\u65f6\u95f4\u6233\uff0c\u5355\u4f4d\u79d2", "\u6d3b\u52a8\u7ed3\u675f\u65f6\u95f4\uff0cUnix\u65f6\u95f4\u6233\uff0c\u5355\u4f4d\u79d2\uff1b-1\u8868\u793a\u957f\u671f\u6709\u6548", (List)object2);
        return skuPromotionDto;
    }

    public final boolean b() {
        return b;
    }
}

