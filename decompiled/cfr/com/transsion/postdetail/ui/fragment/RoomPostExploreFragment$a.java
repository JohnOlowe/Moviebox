/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.postdetail.ui.fragment.RoomPostExploreFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class RoomPostExploreFragment$a {
    private RoomPostExploreFragment$a() {
    }

    public /* synthetic */ RoomPostExploreFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final RoomPostExploreFragment a(String object, String object2, String object3) {
        RoomPostExploreFragment roomPostExploreFragment = new RoomPostExploreFragment();
        object2 = TuplesKt.a("post_id", object2);
        object3 = TuplesKt.a("ops", object3);
        object = TuplesKt.a("parent_type", object);
        Pair[] pairArray = new Pair[]{object2, object3, object};
        object = d.b(pairArray);
        roomPostExploreFragment.setArguments((Bundle)object);
        return roomPostExploreFragment;
    }
}

