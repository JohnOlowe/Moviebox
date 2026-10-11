/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import gl.h0;
import kotlin.jvm.internal.Intrinsics;

public final class RoomProvider$RoomAdapter$RoomItemVH
extends BaseViewHolder {
    private final h0 a;

    public RoomProvider$RoomAdapter$RoomItemVH(h0 h02) {
        Intrinsics.h(h02, "viewBinding");
        ConstraintLayout constraintLayout = h02.b();
        Intrinsics.g(constraintLayout, "getRoot(...)");
        super(constraintLayout);
        this.a = h02;
    }

    public final h0 f() {
        return this.a;
    }
}

