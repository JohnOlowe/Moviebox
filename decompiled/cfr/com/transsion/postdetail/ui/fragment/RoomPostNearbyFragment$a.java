/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.postdetail.ui.fragment.RoomPostNearbyFragment;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;

public final class RoomPostNearbyFragment$a {
    private RoomPostNearbyFragment$a() {
    }

    public /* synthetic */ RoomPostNearbyFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final RoomPostNearbyFragment a(String object) {
        RoomPostNearbyFragment roomPostNearbyFragment = new RoomPostNearbyFragment();
        object = TuplesKt.a("parent_type", object);
        Pair[] pairArray = new Pair[]{object};
        object = d.b(pairArray);
        roomPostNearbyFragment.setArguments((Bundle)object);
        return roomPostNearbyFragment;
    }
}

