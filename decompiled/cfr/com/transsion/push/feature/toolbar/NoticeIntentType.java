/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.push.feature.toolbar;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class NoticeIntentType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NoticeIntentType[] $VALUES;
    public static final /* enum */ NoticeIntentType CONTENT;
    public static final /* enum */ NoticeIntentType SEARCH;
    public static final /* enum */ NoticeIntentType SETTING;
    public static final /* enum */ NoticeIntentType TOP_10;

    private static final /* synthetic */ NoticeIntentType[] $values() {
        NoticeIntentType noticeIntentType = SEARCH;
        noticeIntentType = TOP_10;
        noticeIntentType = SETTING;
        noticeIntentType = CONTENT;
        NoticeIntentType[] noticeIntentTypeArray = new NoticeIntentType[]{noticeIntentType, noticeIntentType, noticeIntentType, noticeIntentType};
        return noticeIntentTypeArray;
    }

    static {
        Enum[] enumArray = new NoticeIntentType("SEARCH", 0);
        SEARCH = enumArray;
        enumArray = new NoticeIntentType("TOP_10", 1);
        TOP_10 = enumArray;
        enumArray = new NoticeIntentType("SETTING", 2);
        SETTING = enumArray;
        enumArray = new NoticeIntentType("CONTENT", 3);
        CONTENT = enumArray;
        enumArray = NoticeIntentType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private NoticeIntentType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static NoticeIntentType valueOf(String string2) {
        return Enum.valueOf(NoticeIntentType.class, string2);
    }

    public static NoticeIntentType[] values() {
        return (NoticeIntentType[])$VALUES.clone();
    }
}

