package com.transsion.home.p000enum;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, d2 = {"Lcom/transsion/home/enum/LayoutStyleEnum;", "", "value", "", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "Vertical", "Horizontal", "Square", "Home_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* renamed from: com.transsion.home.enum.LayoutStyleEnum  reason: invalid package */
/* compiled from: source */
public enum LayoutStyleEnum {
    Vertical("Vertical"),
    Horizontal("Horizontal"),
    Square("Square");
    
    private final String value;

    static {
        LayoutStyleEnum[] $values;
        $ENTRIES = EnumEntriesKt.a($values);
    }

    private LayoutStyleEnum(String str) {
        this.value = str;
    }

    public static EnumEntries<LayoutStyleEnum> getEntries() {
        return $ENTRIES;
    }

    public final String getValue() {
        return this.value;
    }
}
