/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.adapter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class UGCDownloadStaggeredAdapter$ItemType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ UGCDownloadStaggeredAdapter$ItemType[] $VALUES;
    public static final /* enum */ UGCDownloadStaggeredAdapter$ItemType ALL_EP_BTN;
    public static final /* enum */ UGCDownloadStaggeredAdapter$ItemType DOWNLOADED;
    public static final /* enum */ UGCDownloadStaggeredAdapter$ItemType DOWNLOADING;
    public static final /* enum */ UGCDownloadStaggeredAdapter$ItemType EMPTY;
    public static final /* enum */ UGCDownloadStaggeredAdapter$ItemType FOR_YOU;
    public static final /* enum */ UGCDownloadStaggeredAdapter$ItemType FOR_YOU_TITLE;
    public static final /* enum */ UGCDownloadStaggeredAdapter$ItemType MORE_WAITING;

    private static final /* synthetic */ UGCDownloadStaggeredAdapter$ItemType[] $values() {
        UGCDownloadStaggeredAdapter$ItemType uGCDownloadStaggeredAdapter$ItemType = DOWNLOADING;
        uGCDownloadStaggeredAdapter$ItemType = DOWNLOADED;
        uGCDownloadStaggeredAdapter$ItemType = MORE_WAITING;
        uGCDownloadStaggeredAdapter$ItemType = FOR_YOU_TITLE;
        uGCDownloadStaggeredAdapter$ItemType = EMPTY;
        uGCDownloadStaggeredAdapter$ItemType = FOR_YOU;
        uGCDownloadStaggeredAdapter$ItemType = ALL_EP_BTN;
        UGCDownloadStaggeredAdapter$ItemType[] uGCDownloadStaggeredAdapter$ItemTypeArray = new UGCDownloadStaggeredAdapter$ItemType[]{uGCDownloadStaggeredAdapter$ItemType, uGCDownloadStaggeredAdapter$ItemType, uGCDownloadStaggeredAdapter$ItemType, uGCDownloadStaggeredAdapter$ItemType, uGCDownloadStaggeredAdapter$ItemType, uGCDownloadStaggeredAdapter$ItemType, uGCDownloadStaggeredAdapter$ItemType};
        return uGCDownloadStaggeredAdapter$ItemTypeArray;
    }

    static {
        Enum[] enumArray = new UGCDownloadStaggeredAdapter$ItemType("DOWNLOADING", 0);
        DOWNLOADING = enumArray;
        enumArray = new UGCDownloadStaggeredAdapter$ItemType("DOWNLOADED", 1);
        DOWNLOADED = enumArray;
        enumArray = new UGCDownloadStaggeredAdapter$ItemType("MORE_WAITING", 2);
        MORE_WAITING = enumArray;
        enumArray = new UGCDownloadStaggeredAdapter$ItemType("FOR_YOU_TITLE", 3);
        FOR_YOU_TITLE = enumArray;
        enumArray = new UGCDownloadStaggeredAdapter$ItemType("EMPTY", 4);
        EMPTY = enumArray;
        enumArray = new UGCDownloadStaggeredAdapter$ItemType("FOR_YOU", 5);
        FOR_YOU = enumArray;
        enumArray = new UGCDownloadStaggeredAdapter$ItemType("ALL_EP_BTN", 6);
        ALL_EP_BTN = enumArray;
        enumArray = UGCDownloadStaggeredAdapter$ItemType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private UGCDownloadStaggeredAdapter$ItemType() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static UGCDownloadStaggeredAdapter$ItemType valueOf(String string2) {
        return Enum.valueOf(UGCDownloadStaggeredAdapter$ItemType.class, string2);
    }

    public static UGCDownloadStaggeredAdapter$ItemType[] values() {
        return (UGCDownloadStaggeredAdapter$ItemType[])$VALUES.clone();
    }
}

