/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.room.fragment.RoomListMainFragment;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class RoomListMainFragment$a {
    private RoomListMainFragment$a() {
    }

    public /* synthetic */ RoomListMainFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final RoomListMainFragment a(boolean bl, int n8) {
        RoomListMainFragment roomListMainFragment = new RoomListMainFragment();
        Object object = bl;
        object = TuplesKt.a("is_select_room", object);
        Serializable serializable = n8;
        serializable = TuplesKt.a("index", serializable);
        Pair[] pairArray = new Pair[]{object, serializable};
        object = d.b(pairArray);
        roomListMainFragment.setArguments((Bundle)object);
        return roomListMainFragment;
    }
}

