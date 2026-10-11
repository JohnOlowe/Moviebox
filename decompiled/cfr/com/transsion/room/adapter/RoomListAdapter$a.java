/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.adapter;

import com.transsion.room.adapter.RoomListFrom;

public abstract class RoomListAdapter$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        RoomListFrom roomListFrom;
        int n10 = RoomListFrom.values().length;
        int[] nArray = new int[n10];
        try {
            roomListFrom = RoomListFrom.MY_ROOM;
            n9 = roomListFrom.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            roomListFrom = RoomListFrom.ROOM_LIST;
            n9 = roomListFrom.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

