/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class MediaType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MediaType[] $VALUES;
    public static final /* enum */ MediaType AUDIO;
    public static final /* enum */ MediaType IMAGE;
    public static final /* enum */ MediaType LINK;
    public static final /* enum */ MediaType TEXT;
    public static final /* enum */ MediaType VIDEO;
    private final String value;

    private static final /* synthetic */ MediaType[] $values() {
        MediaType mediaType = TEXT;
        mediaType = IMAGE;
        mediaType = AUDIO;
        mediaType = LINK;
        mediaType = VIDEO;
        MediaType[] mediaTypeArray = new MediaType[]{mediaType, mediaType, mediaType, mediaType, mediaType};
        return mediaTypeArray;
    }

    static {
        Enum[] enumArray = new MediaType("TEXT", 0, "NONE");
        TEXT = enumArray;
        String string2 = "IMAGE";
        enumArray = new MediaType(string2, 1, string2);
        IMAGE = enumArray;
        string2 = "AUDIO";
        enumArray = new MediaType(string2, 2, string2);
        AUDIO = enumArray;
        string2 = "LINK";
        enumArray = new MediaType(string2, 3, string2);
        LINK = enumArray;
        string2 = "VIDEO";
        enumArray = new MediaType(string2, 4, string2);
        VIDEO = enumArray;
        enumArray = MediaType.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private MediaType() {
        void var3_2;
        void var2_-1;
        void var1_-1;
        this.value = var3_2;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static MediaType valueOf(String string2) {
        return Enum.valueOf(MediaType.class, string2);
    }

    public static MediaType[] values() {
        return (MediaType[])$VALUES.clone();
    }

    public final String getValue() {
        return this.value;
    }
}

