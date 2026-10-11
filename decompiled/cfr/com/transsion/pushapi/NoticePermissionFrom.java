/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.pushapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class NoticePermissionFrom
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ NoticePermissionFrom[] $VALUES;
    public static final /* enum */ NoticePermissionFrom APP_START;
    public static final /* enum */ NoticePermissionFrom DETAIL_NO_RES;
    public static final /* enum */ NoticePermissionFrom DOWNLOAD_RES;
    public static final /* enum */ NoticePermissionFrom PLAY_MUSIC;
    public static final /* enum */ NoticePermissionFrom WANT_TO_SEE;
    private final String value;

    private static final /* synthetic */ NoticePermissionFrom[] $values() {
        NoticePermissionFrom noticePermissionFrom = APP_START;
        noticePermissionFrom = DOWNLOAD_RES;
        noticePermissionFrom = PLAY_MUSIC;
        noticePermissionFrom = DETAIL_NO_RES;
        noticePermissionFrom = WANT_TO_SEE;
        NoticePermissionFrom[] noticePermissionFromArray = new NoticePermissionFrom[]{noticePermissionFrom, noticePermissionFrom, noticePermissionFrom, noticePermissionFrom, noticePermissionFrom};
        return noticePermissionFromArray;
    }

    static {
        Enum[] enumArray = new NoticePermissionFrom("APP_START", 0, "cold_start");
        APP_START = enumArray;
        enumArray = new NoticePermissionFrom("DOWNLOAD_RES", 1, "download_res");
        DOWNLOAD_RES = enumArray;
        enumArray = new NoticePermissionFrom("PLAY_MUSIC", 2, "play_music");
        PLAY_MUSIC = enumArray;
        enumArray = new NoticePermissionFrom("DETAIL_NO_RES", 3, "subject_detail_no_res");
        DETAIL_NO_RES = enumArray;
        enumArray = new NoticePermissionFrom("WANT_TO_SEE", 4, "want_to_see");
        WANT_TO_SEE = enumArray;
        enumArray = NoticePermissionFrom.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private NoticePermissionFrom() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static NoticePermissionFrom valueOf(String string2) {
        return Enum.valueOf(NoticePermissionFrom.class, string2);
    }

    public static NoticePermissionFrom[] values() {
        return (NoticePermissionFrom[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

