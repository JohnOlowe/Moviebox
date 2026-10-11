/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class MemberRightsType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MemberRightsType[] $VALUES;
    public static final /* enum */ MemberRightsType baisc;
    public static final /* enum */ MemberRightsType feature;
    public static final /* enum */ MemberRightsType pro;
    private final int value;

    private static final /* synthetic */ MemberRightsType[] $values() {
        MemberRightsType memberRightsType = baisc;
        memberRightsType = pro;
        memberRightsType = feature;
        MemberRightsType[] memberRightsTypeArray = new MemberRightsType[]{memberRightsType, memberRightsType, memberRightsType};
        return memberRightsTypeArray;
    }

    static {
        int n8 = 1;
        Enum[] enumArray = new MemberRightsType("baisc", 0, n8);
        baisc = enumArray;
        int n9 = 2;
        enumArray = new MemberRightsType("pro", n8, n9);
        pro = enumArray;
        enumArray = new MemberRightsType("feature", n9, 3);
        feature = enumArray;
        enumArray = MemberRightsType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private MemberRightsType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MemberRightsType valueOf(String string2) {
        return Enum.valueOf(MemberRightsType.class, string2);
    }

    public static MemberRightsType[] values() {
        return (MemberRightsType[])$VALUES.clone();
    }

    public final int getValue() {
        return this.value;
    }

    public String toString() {
        return String.valueOf(this.value);
    }
}

