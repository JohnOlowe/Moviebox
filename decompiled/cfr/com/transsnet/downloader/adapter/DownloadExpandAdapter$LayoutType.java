/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.adapter;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

final class DownloadExpandAdapter$LayoutType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DownloadExpandAdapter$LayoutType[] $VALUES;
    public static final /* enum */ DownloadExpandAdapter$LayoutType AD_LAYOUT;
    public static final /* enum */ DownloadExpandAdapter$LayoutType ALL_EP_BTN;
    public static final /* enum */ DownloadExpandAdapter$LayoutType DONE_LAYOUT;
    public static final /* enum */ DownloadExpandAdapter$LayoutType HIDE_MORE_LAYOUT;
    public static final /* enum */ DownloadExpandAdapter$LayoutType NO_DONE_LAYOUT;
    public static final /* enum */ DownloadExpandAdapter$LayoutType TITLE_LAYOUT;

    private static final /* synthetic */ DownloadExpandAdapter$LayoutType[] $values() {
        DownloadExpandAdapter$LayoutType downloadExpandAdapter$LayoutType = NO_DONE_LAYOUT;
        downloadExpandAdapter$LayoutType = DONE_LAYOUT;
        downloadExpandAdapter$LayoutType = TITLE_LAYOUT;
        downloadExpandAdapter$LayoutType = HIDE_MORE_LAYOUT;
        downloadExpandAdapter$LayoutType = AD_LAYOUT;
        downloadExpandAdapter$LayoutType = ALL_EP_BTN;
        DownloadExpandAdapter$LayoutType[] downloadExpandAdapter$LayoutTypeArray = new DownloadExpandAdapter$LayoutType[]{downloadExpandAdapter$LayoutType, downloadExpandAdapter$LayoutType, downloadExpandAdapter$LayoutType, downloadExpandAdapter$LayoutType, downloadExpandAdapter$LayoutType, downloadExpandAdapter$LayoutType};
        return downloadExpandAdapter$LayoutTypeArray;
    }

    static {
        int n8 = 1;
        Enum[] enumArray = new DownloadExpandAdapter$LayoutType("NO_DONE_LAYOUT", 0, n8);
        NO_DONE_LAYOUT = enumArray;
        int n9 = 2;
        enumArray = new DownloadExpandAdapter$LayoutType("DONE_LAYOUT", n8, n9);
        DONE_LAYOUT = enumArray;
        n8 = 3;
        enumArray = new DownloadExpandAdapter$LayoutType("TITLE_LAYOUT", n9, n8);
        TITLE_LAYOUT = enumArray;
        n9 = 4;
        enumArray = new DownloadExpandAdapter$LayoutType("HIDE_MORE_LAYOUT", n8, n9);
        HIDE_MORE_LAYOUT = enumArray;
        n8 = 5;
        enumArray = new DownloadExpandAdapter$LayoutType("AD_LAYOUT", n9, n8);
        AD_LAYOUT = enumArray;
        enumArray = new DownloadExpandAdapter$LayoutType("ALL_EP_BTN", n8, 6);
        ALL_EP_BTN = enumArray;
        enumArray = DownloadExpandAdapter$LayoutType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private DownloadExpandAdapter$LayoutType() {
        void var2_1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DownloadExpandAdapter$LayoutType valueOf(String string2) {
        return Enum.valueOf(DownloadExpandAdapter$LayoutType.class, string2);
    }

    public static DownloadExpandAdapter$LayoutType[] values() {
        return (DownloadExpandAdapter$LayoutType[])$VALUES.clone();
    }
}

