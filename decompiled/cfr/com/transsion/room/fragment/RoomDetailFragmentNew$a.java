/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.moviedetailapi.bean.RoomItem;
import com.transsion.room.fragment.RoomDetailFragmentNew;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class RoomDetailFragmentNew$a {
    private RoomDetailFragmentNew$a() {
    }

    public /* synthetic */ RoomDetailFragmentNew$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final RoomDetailFragmentNew a(RoomItem object, String object2, boolean bl) {
        RoomDetailFragmentNew roomDetailFragmentNew = new RoomDetailFragmentNew();
        object = TuplesKt.a("item", object);
        object2 = TuplesKt.a("id", object2);
        Serializable serializable = bl;
        serializable = TuplesKt.a("need_start_room_home", serializable);
        Pair[] pairArray = new Pair[]{object, object2, serializable};
        object = d.b(pairArray);
        roomDetailFragmentNew.setArguments((Bundle)object);
        return roomDetailFragmentNew;
    }
}

