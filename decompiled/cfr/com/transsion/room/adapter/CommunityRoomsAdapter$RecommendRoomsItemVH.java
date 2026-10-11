/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.adapter;

import androidx.constraintlayout.widget.ConstraintLayout;
import bq.v;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import kotlin.jvm.internal.Intrinsics;

public final class CommunityRoomsAdapter$RecommendRoomsItemVH
extends BaseViewHolder {
    private final v a;

    public CommunityRoomsAdapter$RecommendRoomsItemVH(v v8) {
        Intrinsics.h(v8, "viewBinding");
        ConstraintLayout constraintLayout = v8.b();
        Intrinsics.g(constraintLayout, "getRoot(...)");
        super(constraintLayout);
        this.a = v8;
    }

    public final v f() {
        return this.a;
    }
}

