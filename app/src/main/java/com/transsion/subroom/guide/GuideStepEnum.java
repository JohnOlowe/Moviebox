package com.transsion.subroom.guide;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public enum GuideStepEnum {
    GUIDE_STEP_1("guide_step_1"),
    GUIDE_STEP_2("guide_step_2");

    private static final EnumEntries<GuideStepEnum> $ENTRIES = EnumEntriesKt.a(values());
    private final String value;

    private GuideStepEnum(String str) {
        this.value = str;
    }

    public static EnumEntries<GuideStepEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
