/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.room.fragment.RoomListFragment;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class RoomListFragment$a {
    private RoomListFragment$a() {
    }

    public /* synthetic */ RoomListFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final RoomListFragment a(Integer object, boolean bl) {
        RoomListFragment roomListFragment = new RoomListFragment();
        object = TuplesKt.a("id", object);
        Serializable serializable = bl;
        serializable = TuplesKt.a("is_select_room", serializable);
        Pair[] pairArray = new Pair[]{object, serializable};
        object = d.b(pairArray);
        roomListFragment.setArguments((Bundle)object);
        return roomListFragment;
    }
}

