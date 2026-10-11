/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.room.api.RoomHomeParentType;
import com.transsion.room.fragment.RoomHomeFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RoomHomeFragment$a {
    private RoomHomeFragment$a() {
    }

    public /* synthetic */ RoomHomeFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public static /* synthetic */ RoomHomeFragment b(RoomHomeFragment$a roomHomeFragment$a, RoomHomeParentType roomHomeParentType, String string2, String string3, int n8, Object object) {
        int n9 = n8 & 2;
        if (n9 != 0) {
            string2 = null;
        }
        if ((n8 &= 4) != 0) {
            string3 = null;
        }
        return roomHomeFragment$a.a(roomHomeParentType, string2, string3);
    }

    public final RoomHomeFragment a(RoomHomeParentType object, String object2, String object3) {
        Intrinsics.h(object, "parentType");
        RoomHomeFragment roomHomeFragment = new RoomHomeFragment();
        object2 = TuplesKt.a("post_id", object2);
        object3 = TuplesKt.a("ops", object3);
        object = object.name();
        object = TuplesKt.a("parent_type", object);
        Pair[] pairArray = new Pair[]{object2, object3, object};
        object = d.b(pairArray);
        roomHomeFragment.setArguments((Bundle)object);
        return roomHomeFragment;
    }
}

