/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.adapter;

import androidx.constraintlayout.widget.ConstraintLayout;
import bq.y;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import kotlin.jvm.internal.Intrinsics;

public final class RoomListAdapter$RoomListItemVH
extends BaseViewHolder {
    private final y a;

    public RoomListAdapter$RoomListItemVH(y y8) {
        Intrinsics.h(y8, "viewBinding");
        ConstraintLayout constraintLayout = y8.b();
        Intrinsics.g(constraintLayout, "getRoot(...)");
        super(constraintLayout);
        this.a = y8;
    }

    public final y f() {
        return this.a;
    }
}

