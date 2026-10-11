/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.room.fragment.RoomFilterListFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class RoomFilterListFragment$a {
    private RoomFilterListFragment$a() {
    }

    public /* synthetic */ RoomFilterListFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final RoomFilterListFragment a(boolean bl) {
        RoomFilterListFragment roomFilterListFragment = new RoomFilterListFragment();
        Object object = bl;
        object = TuplesKt.a("is_select_room", object);
        Pair[] pairArray = new Pair[]{object};
        object = d.b(pairArray);
        roomFilterListFragment.setArguments((Bundle)object);
        return roomFilterListFragment;
    }
}

