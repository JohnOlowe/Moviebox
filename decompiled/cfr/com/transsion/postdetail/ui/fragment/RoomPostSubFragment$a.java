/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.fragment;

import android.os.Bundle;
import androidx.core.os.d;
import com.transsion.moviedetailapi.bean.RoomTabItem;
import com.transsion.postdetail.ui.fragment.RoomPostSubFragment;
import java.io.Serializable;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class RoomPostSubFragment$a {
    private RoomPostSubFragment$a() {
    }

    public /* synthetic */ RoomPostSubFragment$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final RoomPostSubFragment a(String object, RoomTabItem serializable, int n8) {
        Intrinsics.h(serializable, "item");
        RoomPostSubFragment roomPostSubFragment = new RoomPostSubFragment();
        serializable = TuplesKt.a("tab", serializable);
        Serializable serializable2 = n8;
        serializable2 = TuplesKt.a("index", serializable2);
        object = TuplesKt.a("parent_type", object);
        Pair[] pairArray = new Pair[]{serializable, serializable2, object};
        object = d.b(pairArray);
        roomPostSubFragment.setArguments((Bundle)object);
        return roomPostSubFragment;
    }
}

