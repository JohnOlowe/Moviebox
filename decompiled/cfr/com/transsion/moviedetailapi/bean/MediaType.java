/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.moviedetailapi.bean;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

public final class MediaType
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ MediaType[] $VALUES;
    public static final /* enum */ MediaType AUDIO;
    public static final /* enum */ MediaType CONTENT_ALL;
    public static final /* enum */ MediaType GIF;
    public static final /* enum */ MediaType IMAGE;
    public static final /* enum */ MediaType IMAGE_SINGLE;
    public static final /* enum */ MediaType POST_DETAIL_FOR_YOU_NATIVE_AD;
    public static final /* enum */ MediaType ROOM_CACHE_LIST_END;
    public static final /* enum */ MediaType ROOM_CACHE_LIST_START;
    public static final /* enum */ MediaType ROOM_LIST;
    public static final /* enum */ MediaType SUBJECT_DETAIL_NATIVE_AD;
    public static final /* enum */ MediaType TEXT;
    public static final /* enum */ MediaType VIDEO;
    private final String value;

    private static final /* synthetic */ MediaType[] $values() {
        MediaType mediaType = TEXT;
        mediaType = IMAGE;
        mediaType = IMAGE_SINGLE;
        mediaType = AUDIO;
        mediaType = VIDEO;
        mediaType = GIF;
        mediaType = SUBJECT_DETAIL_NATIVE_AD;
        mediaType = POST_DETAIL_FOR_YOU_NATIVE_AD;
        mediaType = CONTENT_ALL;
        mediaType = ROOM_LIST;
        mediaType = ROOM_CACHE_LIST_START;
        mediaType = ROOM_CACHE_LIST_END;
        MediaType[] mediaTypeArray = new MediaType[]{mediaType, mediaType, mediaType, mediaType, mediaType, mediaType, mediaType, mediaType, mediaType, mediaType, mediaType, mediaType};
        return mediaTypeArray;
    }

    static {
        Enum[] enumArray = new MediaType("TEXT", 0, "NONE");
        TEXT = enumArray;
        String string2 = "IMAGE";
        enumArray = new MediaType(string2, 1, string2);
        IMAGE = enumArray;
        string2 = "IMAGE_SINGLE";
        enumArray = new MediaType(string2, 2, string2);
        IMAGE_SINGLE = enumArray;
        string2 = "AUDIO";
        enumArray = new MediaType(string2, 3, string2);
        AUDIO = enumArray;
        string2 = "VIDEO";
        enumArray = new MediaType(string2, 4, string2);
        VIDEO = enumArray;
        string2 = "GIF";
        enumArray = new MediaType(string2, 5, string2);
        GIF = enumArray;
        string2 = "SUBJECT_DETAIL_NATIVE_AD";
        enumArray = new MediaType(string2, 6, string2);
        SUBJECT_DETAIL_NATIVE_AD = enumArray;
        string2 = "POST_DETAIL_FOR_YOU_NATIVE_AD";
        enumArray = new MediaType(string2, 7, string2);
        POST_DETAIL_FOR_YOU_NATIVE_AD = enumArray;
        string2 = "CONTENT_ALL";
        enumArray = new MediaType(string2, 8, string2);
        CONTENT_ALL = enumArray;
        string2 = "ROOM_LIST";
        enumArray = new MediaType(string2, 9, string2);
        ROOM_LIST = enumArray;
        string2 = "ROOM_CACHE_LIST_START";
        enumArray = new MediaType(string2, 10, string2);
        ROOM_CACHE_LIST_START = enumArray;
        string2 = "ROOM_CACHE_LIST_END";
        enumArray = new MediaType(string2, 11, string2);
        ROOM_CACHE_LIST_END = enumArray;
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

