/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.api;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

public final class DownloadPageType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ DownloadPageType[] $VALUES;
    public static final /* enum */ DownloadPageType DOWNLOAD;
    public static final /* enum */ DownloadPageType SERIES;
    private String pageName;

    private static final /* synthetic */ DownloadPageType[] $values() {
        DownloadPageType downloadPageType = DOWNLOAD;
        downloadPageType = SERIES;
        DownloadPageType[] downloadPageTypeArray = new DownloadPageType[]{downloadPageType, downloadPageType};
        return downloadPageTypeArray;
    }

    static {
        Enum[] enumArray = new DownloadPageType("DOWNLOAD", 0, "downloadpage");
        DOWNLOAD = enumArray;
        enumArray = new DownloadPageType("SERIES", 1, "download_series");
        SERIES = enumArray;
        enumArray = DownloadPageType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private DownloadPageType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.pageName = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static DownloadPageType valueOf(String string2) {
        return Enum.valueOf(DownloadPageType.class, string2);
    }

    public static DownloadPageType[] values() {
        return (DownloadPageType[])$VALUES.clone();
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final void setPageName(String string2) {
        Intrinsics.h(string2, "<set-?>");
        this.pageName = string2;
    }
}

