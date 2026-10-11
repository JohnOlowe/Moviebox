/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import com.transsion.memberapi.SkuCategory$a;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class SkuCategory
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SkuCategory[] $VALUES;
    public static final /* enum */ SkuCategory AUTO_RENEW;
    public static final /* enum */ SkuCategory Coin;
    public static final SkuCategory$a Companion;
    public static final /* enum */ SkuCategory ONCE_RECHARGE;
    private final String value;

    private static final /* synthetic */ SkuCategory[] $values() {
        SkuCategory skuCategory = Coin;
        skuCategory = ONCE_RECHARGE;
        skuCategory = AUTO_RENEW;
        SkuCategory[] skuCategoryArray = new SkuCategory[]{skuCategory, skuCategory, skuCategory};
        return skuCategoryArray;
    }

    static {
        Object object = new SkuCategory("Coin", 0, "SkuCategoryCoin");
        Coin = object;
        object = new SkuCategory("ONCE_RECHARGE", 1, "SkuCategoryRecharge");
        ONCE_RECHARGE = object;
        object = new SkuCategory("AUTO_RENEW", 2, "SkuCategoryAutoRenew");
        AUTO_RENEW = object;
        object = SkuCategory.$values();
        $VALUES = object;
        $ENTRIES = EnumEntriesKt.a(object);
        Companion = object = new SkuCategory$a(null);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SkuCategory() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static SkuCategory valueOf(String string2) {
        return Enum.valueOf(SkuCategory.class, string2);
    }

    public static SkuCategory[] values() {
        return (SkuCategory[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

