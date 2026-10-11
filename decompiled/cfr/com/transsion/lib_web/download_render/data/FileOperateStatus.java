/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.lib_web.download_render.data;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class FileOperateStatus
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ FileOperateStatus[] $VALUES;
    public static final /* enum */ FileOperateStatus COPY;
    public static final /* enum */ FileOperateStatus DELETE;
    public static final /* enum */ FileOperateStatus DOWNLOAD;
    public static final /* enum */ FileOperateStatus NONE;
    private final String type;

    private static final /* synthetic */ FileOperateStatus[] $values() {
        FileOperateStatus fileOperateStatus = DELETE;
        fileOperateStatus = COPY;
        fileOperateStatus = DOWNLOAD;
        fileOperateStatus = NONE;
        FileOperateStatus[] fileOperateStatusArray = new FileOperateStatus[]{fileOperateStatus, fileOperateStatus, fileOperateStatus, fileOperateStatus};
        return fileOperateStatusArray;
    }

    static {
        Enum[] enumArray = new FileOperateStatus("DELETE", 0, "\u5220\u9664");
        DELETE = enumArray;
        enumArray = new FileOperateStatus("COPY", 1, "\u590d\u5236");
        COPY = enumArray;
        enumArray = new FileOperateStatus("DOWNLOAD", 2, "\u4e0b\u8f7d");
        DOWNLOAD = enumArray;
        enumArray = new FileOperateStatus("NONE", 3, "\u65e0\u72b6\u6001");
        NONE = enumArray;
        enumArray = FileOperateStatus.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private FileOperateStatus() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.type = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static FileOperateStatus valueOf(String string2) {
        return Enum.valueOf(FileOperateStatus.class, string2);
    }

    public static FileOperateStatus[] values() {
        return (FileOperateStatus[])$VALUES.clone();
    }

    public final String getType() {
        return this.type;
    }
}

