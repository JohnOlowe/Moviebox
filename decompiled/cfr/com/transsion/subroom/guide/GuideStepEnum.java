/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.guide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class GuideStepEnum
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ GuideStepEnum[] $VALUES;
    public static final /* enum */ GuideStepEnum GUIDE_STEP_1;
    public static final /* enum */ GuideStepEnum GUIDE_STEP_2;
    private final String value;

    private static final /* synthetic */ GuideStepEnum[] $values() {
        GuideStepEnum guideStepEnum = GUIDE_STEP_1;
        guideStepEnum = GUIDE_STEP_2;
        GuideStepEnum[] guideStepEnumArray = new GuideStepEnum[]{guideStepEnum, guideStepEnum};
        return guideStepEnumArray;
    }

    static {
        Enum[] enumArray = new GuideStepEnum("GUIDE_STEP_1", 0, "guide_step_1");
        GUIDE_STEP_1 = enumArray;
        enumArray = new GuideStepEnum("GUIDE_STEP_2", 1, "guide_step_2");
        GUIDE_STEP_2 = enumArray;
        enumArray = GuideStepEnum.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private GuideStepEnum() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static GuideStepEnum valueOf(String string2) {
        return Enum.valueOf(GuideStepEnum.class, string2);
    }

    public static GuideStepEnum[] values() {
        return (GuideStepEnum[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

