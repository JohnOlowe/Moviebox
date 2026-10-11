/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.payment.lib.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class SkuCategory
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ SkuCategory[] $VALUES;
    public static final /* enum */ SkuCategory SkuCategoryAutoRenew;
    public static final /* enum */ SkuCategory SkuCategoryCoin;
    public static final /* enum */ SkuCategory SkuCategoryOnceRecharge;
    public static final /* enum */ SkuCategory _SkuCategory;

    private static final /* synthetic */ SkuCategory[] $values() {
        SkuCategory skuCategory = _SkuCategory;
        skuCategory = SkuCategoryCoin;
        skuCategory = SkuCategoryOnceRecharge;
        skuCategory = SkuCategoryAutoRenew;
        SkuCategory[] skuCategoryArray = new SkuCategory[]{skuCategory, skuCategory, skuCategory, skuCategory};
        return skuCategoryArray;
    }

    static {
        Enum[] enumArray = new SkuCategory("_SkuCategory", 0);
        _SkuCategory = enumArray;
        enumArray = new SkuCategory("SkuCategoryCoin", 1);
        SkuCategoryCoin = enumArray;
        enumArray = new SkuCategory("SkuCategoryOnceRecharge", 2);
        SkuCategoryOnceRecharge = enumArray;
        enumArray = new SkuCategory("SkuCategoryAutoRenew", 3);
        SkuCategoryAutoRenew = enumArray;
        enumArray = SkuCategory.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SkuCategory() {
        void var2_-1;
        void var1_-1;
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
}

