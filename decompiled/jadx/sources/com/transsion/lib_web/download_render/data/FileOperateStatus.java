package com.transsion.lib_web.download_render.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/transsion/lib_web/download_render/data/FileOperateStatus;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "DELETE", "COPY", "DOWNLOAD", "NONE", "lib_web_release"}, k = 1, mv = {2, 0, 0}, xi = 48)
/* compiled from: source */
public enum FileOperateStatus {
    DELETE("删除"),
    COPY("复制"),
    DOWNLOAD("下载"),
    NONE("无状态");
    
    private final String type;

    static {
        FileOperateStatus[] $values;
        $ENTRIES = EnumEntriesKt.a($values);
    }

    private FileOperateStatus(String str) {
        this.type = str;
    }

    public static EnumEntries<FileOperateStatus> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }
}
