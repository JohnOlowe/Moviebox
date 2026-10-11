/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.adapter;

import androidx.constraintlayout.widget.ConstraintLayout;
import bq.x;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import kotlin.jvm.internal.Intrinsics;

public final class RecommendRoomsAdapter$RecommendRoomsItemVH
extends BaseViewHolder {
    private final x a;

    public RecommendRoomsAdapter$RecommendRoomsItemVH(x x8) {
        Intrinsics.h(x8, "viewBinding");
        ConstraintLayout constraintLayout = x8.b();
        Intrinsics.g(constraintLayout, "getRoot(...)");
        super(constraintLayout);
        this.a = x8;
    }

    public final x f() {
        return this.a;
    }
}

