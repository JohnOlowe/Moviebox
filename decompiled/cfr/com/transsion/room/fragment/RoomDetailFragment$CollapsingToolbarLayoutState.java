/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

final class RoomDetailFragment$CollapsingToolbarLayoutState
extends Enum {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ RoomDetailFragment$CollapsingToolbarLayoutState[] $VALUES;
    public static final /* enum */ RoomDetailFragment$CollapsingToolbarLayoutState APPBAR;
    public static final /* enum */ RoomDetailFragment$CollapsingToolbarLayoutState COLLAPSED;
    public static final /* enum */ RoomDetailFragment$CollapsingToolbarLayoutState EXPANDED;
    public static final /* enum */ RoomDetailFragment$CollapsingToolbarLayoutState INTERNEDIATE;
    public static final /* enum */ RoomDetailFragment$CollapsingToolbarLayoutState TOOLBAR;

    private static final /* synthetic */ RoomDetailFragment$CollapsingToolbarLayoutState[] $values() {
        RoomDetailFragment$CollapsingToolbarLayoutState roomDetailFragment$CollapsingToolbarLayoutState = EXPANDED;
        roomDetailFragment$CollapsingToolbarLayoutState = COLLAPSED;
        roomDetailFragment$CollapsingToolbarLayoutState = INTERNEDIATE;
        roomDetailFragment$CollapsingToolbarLayoutState = TOOLBAR;
        roomDetailFragment$CollapsingToolbarLayoutState = APPBAR;
        RoomDetailFragment$CollapsingToolbarLayoutState[] roomDetailFragment$CollapsingToolbarLayoutStateArray = new RoomDetailFragment$CollapsingToolbarLayoutState[]{roomDetailFragment$CollapsingToolbarLayoutState, roomDetailFragment$CollapsingToolbarLayoutState, roomDetailFragment$CollapsingToolbarLayoutState, roomDetailFragment$CollapsingToolbarLayoutState, roomDetailFragment$CollapsingToolbarLayoutState};
        return roomDetailFragment$CollapsingToolbarLayoutStateArray;
    }

    static {
        Enum[] enumArray = new RoomDetailFragment$CollapsingToolbarLayoutState("EXPANDED", 0);
        EXPANDED = enumArray;
        enumArray = new RoomDetailFragment$CollapsingToolbarLayoutState("COLLAPSED", 1);
        COLLAPSED = enumArray;
        enumArray = new RoomDetailFragment$CollapsingToolbarLayoutState("INTERNEDIATE", 2);
        INTERNEDIATE = enumArray;
        enumArray = new RoomDetailFragment$CollapsingToolbarLayoutState("TOOLBAR", 3);
        TOOLBAR = enumArray;
        enumArray = new RoomDetailFragment$CollapsingToolbarLayoutState("APPBAR", 4);
        APPBAR = enumArray;
        enumArray = RoomDetailFragment$CollapsingToolbarLayoutState.$values();
        $VALUES = enumArray;
        $ENTRIES = EnumEntriesKt.a(enumArray);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private RoomDetailFragment$CollapsingToolbarLayoutState() {
        void var2_-1;
        void var1_-1;
    }

    public static EnumEntries getEntries() {
        return $ENTRIES;
    }

    public static RoomDetailFragment$CollapsingToolbarLayoutState valueOf(String string2) {
        return Enum.valueOf(RoomDetailFragment$CollapsingToolbarLayoutState.class, string2);
    }

    public static RoomDetailFragment$CollapsingToolbarLayoutState[] values() {
        return (RoomDetailFragment$CollapsingToolbarLayoutState[])$VALUES.clone();
    }
}

