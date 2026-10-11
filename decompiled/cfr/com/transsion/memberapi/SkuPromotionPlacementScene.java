/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import com.transsion.memberapi.SkuPromotionPlacementScene$a;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class SkuPromotionPlacementScene {
    public static final SkuPromotionPlacementScene$a Companion;
    public static final String MARKETING_PLACEMENT_SCENE_TYPE_IN_APP_PUSH = "MARKETING_PLACEMENT_SCENE_TYPE_IN_APP_PUSH";
    public static final String MARKETING_PLACEMENT_SCENE_TYPE_OFFER_POPUP = "MARKETING_PLACEMENT_SCENE_TYPE_OFFER_POPUP";
    public static final String MARKETING_PLACEMENT_SCENE_TYPE_RETENTION_POPUP = "MARKETING_PLACEMENT_SCENE_TYPE_RETENTION_POPUP";
    public static final String MARKETING_PLACEMENT_SCENE_TYPE_UNSPECIFIED = "MARKETING_PLACEMENT_SCENE_TYPE_UNSPECIFIED";
    private final String frequencyMode;
    private final String intervalSeconds;
    private final Integer maxCount;
    private final String type;

    static {
        SkuPromotionPlacementScene$a skuPromotionPlacementScene$a;
        Companion = skuPromotionPlacementScene$a = new SkuPromotionPlacementScene$a(null);
    }

    public SkuPromotionPlacementScene() {
        this(null, null, null, null, 15, null);
    }

    public SkuPromotionPlacementScene(String string2, String string3, Integer n8, String string4) {
        this.type = string2;
        this.frequencyMode = string3;
        this.maxCount = n8;
        this.intervalSeconds = string4;
    }

    public /* synthetic */ SkuPromotionPlacementScene(String string2, String string3, Integer n8, String string4, int n9, DefaultConstructorMarker defaultConstructorMarker) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = null;
        }
        if ((n10 = n9 & 2) != 0) {
            string3 = null;
        }
        if ((n10 = n9 & 4) != 0) {
            n8 = null;
        }
        if ((n9 &= 8) != 0) {
            string4 = null;
        }
        this(string2, string3, n8, string4);
    }

    public static /* synthetic */ SkuPromotionPlacementScene copy$default(SkuPromotionPlacementScene skuPromotionPlacementScene, String string2, String string3, Integer n8, String string4, int n9, Object object) {
        int n10 = n9 & 1;
        if (n10 != 0) {
            string2 = skuPromotionPlacementScene.type;
        }
        if ((n10 = n9 & 2) != 0) {
            string3 = skuPromotionPlacementScene.frequencyMode;
        }
        if ((n10 = n9 & 4) != 0) {
            n8 = skuPromotionPlacementScene.maxCount;
        }
        if ((n9 &= 8) != 0) {
            string4 = skuPromotionPlacementScene.intervalSeconds;
        }
        return skuPromotionPlacementScene.copy(string2, string3, n8, string4);
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.frequencyMode;
    }

    public final Integer component3() {
        return this.maxCount;
    }

    public final String component4() {
        return this.intervalSeconds;
    }

    public final SkuPromotionPlacementScene copy(String string2, String string3, Integer n8, String string4) {
        SkuPromotionPlacementScene skuPromotionPlacementScene = new SkuPromotionPlacementScene(string2, string3, n8, string4);
        return skuPromotionPlacementScene;
    }

    public boolean equals(Object object) {
        boolean bl = true;
        if (this == object) {
            return bl;
        }
        boolean bl2 = object instanceof SkuPromotionPlacementScene;
        if (!bl2) {
            return false;
        }
        object = (SkuPromotionPlacementScene)object;
        Object object2 = this.type;
        Object object3 = ((SkuPromotionPlacementScene)object).type;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.frequencyMode;
        object3 = ((SkuPromotionPlacementScene)object).frequencyMode;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.maxCount;
        object3 = ((SkuPromotionPlacementScene)object).maxCount;
        bl2 = Intrinsics.c(object2, object3);
        if (!bl2) {
            return false;
        }
        object2 = this.intervalSeconds;
        object = ((SkuPromotionPlacementScene)object).intervalSeconds;
        boolean bl3 = Intrinsics.c(object2, object);
        if (!bl3) {
            return false;
        }
        return bl;
    }

    public final String getFrequencyMode() {
        return this.frequencyMode;
    }

    public final String getIntervalSeconds() {
        return this.intervalSeconds;
    }

    public final Integer getMaxCount() {
        return this.maxCount;
    }

    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        int n8;
        int n9;
        String string2 = this.type;
        int n10 = 0;
        if (string2 == null) {
            n9 = 0;
            string2 = null;
        } else {
            n9 = string2.hashCode();
        }
        n9 *= 31;
        Object object = this.frequencyMode;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = ((String)object).hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.maxCount;
        if (object == null) {
            n8 = 0;
            object = null;
        } else {
            n8 = object.hashCode();
        }
        n9 = (n9 + n8) * 31;
        object = this.intervalSeconds;
        if (object != null) {
            n10 = ((String)object).hashCode();
        }
        return n9 + n10;
    }

    public String toString() {
        String string2 = this.type;
        String string3 = this.frequencyMode;
        Integer n8 = this.maxCount;
        String string4 = this.intervalSeconds;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SkuPromotionPlacementScene(type=");
        stringBuilder.append(string2);
        stringBuilder.append(", frequencyMode=");
        stringBuilder.append(string3);
        stringBuilder.append(", maxCount=");
        stringBuilder.append(n8);
        stringBuilder.append(", intervalSeconds=");
        stringBuilder.append(string4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}

