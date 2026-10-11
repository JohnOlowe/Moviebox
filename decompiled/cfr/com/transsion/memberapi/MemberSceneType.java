/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.memberapi;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class MemberSceneType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MemberSceneType[] $VALUES;
    public static final /* enum */ MemberSceneType SCENE_AD;
    public static final /* enum */ MemberSceneType SCENE_HDDL;
    public static final /* enum */ MemberSceneType SCENE_MULTIDL;
    public static final /* enum */ MemberSceneType SCENE_PREDL;
    public static final /* enum */ MemberSceneType SCENE_START_RESOLUTION;
    public static final /* enum */ MemberSceneType SCENE_STREAM_ACTIVATE;
    private final String value;

    private static final /* synthetic */ MemberSceneType[] $values() {
        MemberSceneType memberSceneType = SCENE_AD;
        memberSceneType = SCENE_STREAM_ACTIVATE;
        memberSceneType = SCENE_START_RESOLUTION;
        memberSceneType = SCENE_PREDL;
        memberSceneType = SCENE_HDDL;
        memberSceneType = SCENE_MULTIDL;
        MemberSceneType[] memberSceneTypeArray = new MemberSceneType[]{memberSceneType, memberSceneType, memberSceneType, memberSceneType, memberSceneType, memberSceneType};
        return memberSceneTypeArray;
    }

    static {
        Enum[] enumArray = new MemberSceneType("SCENE_AD", 0, "AD");
        SCENE_AD = enumArray;
        enumArray = new MemberSceneType("SCENE_STREAM_ACTIVATE", 1, "STREAM_ACTIVATE");
        SCENE_STREAM_ACTIVATE = enumArray;
        enumArray = new MemberSceneType("SCENE_START_RESOLUTION", 2, "START_RESOLUTION");
        SCENE_START_RESOLUTION = enumArray;
        enumArray = new MemberSceneType("SCENE_PREDL", 3, "PREDL");
        SCENE_PREDL = enumArray;
        enumArray = new MemberSceneType("SCENE_HDDL", 4, "HDDL");
        SCENE_HDDL = enumArray;
        enumArray = new MemberSceneType("SCENE_MULTIDL", 5, "MultiDL");
        SCENE_MULTIDL = enumArray;
        enumArray = MemberSceneType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private MemberSceneType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MemberSceneType valueOf(String string2) {
        return Enum.valueOf(MemberSceneType.class, string2);
    }

    public static MemberSceneType[] values() {
        return (MemberSceneType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }

    public String toString() {
        return this.value;
    }
}

