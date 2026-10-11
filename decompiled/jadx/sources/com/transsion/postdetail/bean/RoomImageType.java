package com.transsion.postdetail.bean;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/transsion/postdetail/bean/RoomImageType;", "", "value", "", "<init>", "(Ljava/lang/String;II)V", "getValue", "()I", "ROOM_IMAGE", "AUTHOR_IMAGE", "POST_SINGLE", "POST_MORE", "PostDetail_psRelease"}, k = 1, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
public enum RoomImageType {
    ROOM_IMAGE(1),
    AUTHOR_IMAGE(2),
    POST_SINGLE(3),
    POST_MORE(4);
    
    private final int value;

    static {
        RoomImageType[] $values;
        $ENTRIES = EnumEntriesKt.a($values);
    }

    private RoomImageType(int i11) {
        this.value = i11;
    }

    public static EnumEntries<RoomImageType> getEntries() {
        return $ENTRIES;
    }

    public final int getValue() {
        return this.value;
    }
}
