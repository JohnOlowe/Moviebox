/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.adapter;

import com.transsion.room.api.RoomsViewType;

public abstract class RecommendRoomsAdapter$a {
    public static final /* synthetic */ int[] a;

    /*
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    static {
        int n8;
        int n9;
        RoomsViewType roomsViewType;
        int n10 = RoomsViewType.values().length;
        int[] nArray = new int[n10];
        try {
            roomsViewType = RoomsViewType.TYPE_ROOM_HOME;
            n9 = roomsViewType.ordinal();
            nArray[n9] = n8 = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            roomsViewType = RoomsViewType.TYPE_TRENDING;
            n9 = roomsViewType.ordinal();
            nArray[n9] = n8 = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        try {
            roomsViewType = RoomsViewType.TYPE_SUBJECT_DETAIL;
            n9 = roomsViewType.ordinal();
            nArray[n9] = n8 = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {}
        a = nArray;
    }
}

