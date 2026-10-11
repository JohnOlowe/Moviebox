/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.room.adapter;

import bq.z;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.noober.background.view.BLFrameLayout;
import kotlin.jvm.internal.Intrinsics;

public final class RoomFilterTabListAdapter$FilterTabListItemVH
extends BaseViewHolder {
    private final z a;

    public RoomFilterTabListAdapter$FilterTabListItemVH(z z8) {
        Intrinsics.h(z8, "viewBinding");
        BLFrameLayout bLFrameLayout = z8.b();
        Intrinsics.g(bLFrameLayout, "getRoot(...)");
        super(bLFrameLayout);
        this.a = z8;
    }

    public final z f() {
        return this.a;
    }
}

