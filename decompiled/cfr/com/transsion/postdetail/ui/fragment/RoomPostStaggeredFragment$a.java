/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.moviedetailapi.bean.RoomTabItem;
import com.transsion.postdetail.ui.fragment.RoomPostStaggeredFragment;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RoomPostStaggeredFragment$a {
    private RoomPostStaggeredFragment$a() {
    }

    public /* synthetic */ RoomPostStaggeredFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final RoomPostStaggeredFragment a(String object, RoomTabItem serializable, int n8) {
        Intrinsics.h(serializable, "item");
        RoomPostStaggeredFragment roomPostStaggeredFragment = new RoomPostStaggeredFragment();
        serializable = TuplesKt.a("tab", serializable);
        Serializable serializable2 = n8;
        serializable2 = TuplesKt.a("index", serializable2);
        object = TuplesKt.a("parent_type", object);
        Pair[] pairArray = new Pair[]{serializable, serializable2, object};
        object = d.b(pairArray);
        roomPostStaggeredFragment.setArguments((Bundle)object);
        return roomPostStaggeredFragment;
    }
}

