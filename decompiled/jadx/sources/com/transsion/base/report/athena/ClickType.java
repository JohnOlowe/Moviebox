package com.transsion.base.report.athena;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/transsion/base/report/athena/ClickType;", "", "type", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "DEFAULT", "TAB", "CONTENT", "FEATURE", "DOWNLOAD", "report_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public enum ClickType {
    DEFAULT("click"),
    TAB("tab_click"),
    CONTENT("content_click"),
    FEATURE("feature_click"),
    DOWNLOAD("download_click");
    
    private final String type;

    static {
        ClickType[] $values;
        $ENTRIES = EnumEntriesKt.a($values);
    }

    private ClickType(String str) {
        this.type = str;
    }

    public static EnumEntries<ClickType> getEntries() {
        return $ENTRIES;
    }

    public final String getType() {
        return this.type;
    }
}
