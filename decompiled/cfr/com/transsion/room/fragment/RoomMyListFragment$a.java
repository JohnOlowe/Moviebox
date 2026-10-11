/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.room.fragment.RoomMyListFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class RoomMyListFragment$a {
    private RoomMyListFragment$a() {
    }

    public /* synthetic */ RoomMyListFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final RoomMyListFragment a(boolean bl, String object) {
        RoomMyListFragment roomMyListFragment = new RoomMyListFragment();
        Object object2 = bl;
        object2 = TuplesKt.a("is_select_room", object2);
        object = TuplesKt.a("user_id", object);
        Pair[] pairArray = new Pair[]{object2, object};
        object2 = d.b(pairArray);
        roomMyListFragment.setArguments((Bundle)object2);
        return roomMyListFragment;
    }
}

