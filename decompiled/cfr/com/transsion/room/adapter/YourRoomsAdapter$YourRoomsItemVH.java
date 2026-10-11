/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.adapter;

import androidx.constraintlayout.widget.ConstraintLayout;
import bq.a0;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import kotlin.jvm.internal.Intrinsics;

public final class YourRoomsAdapter$YourRoomsItemVH
extends BaseViewHolder {
    private final a0 a;

    public YourRoomsAdapter$YourRoomsItemVH(a0 a02) {
        Intrinsics.h(a02, "viewBinding");
        ConstraintLayout constraintLayout = a02.b();
        Intrinsics.g(constraintLayout, "getRoot(...)");
        super(constraintLayout);
        this.a = a02;
    }

    public final a0 f() {
        return this.a;
    }
}

