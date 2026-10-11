/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.trending.provider;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.noober.background.view.BLConstraintLayout;
import gl.i0;
import kotlin.jvm.internal.Intrinsics;

public final class RoomProvider$PostAdapter$PostItemProvider$PostItemVH
extends BaseViewHolder {
    private final i0 a;

    public RoomProvider$PostAdapter$PostItemProvider$PostItemVH(i0 i02) {
        Intrinsics.h(i02, "viewBinding");
        BLConstraintLayout bLConstraintLayout = i02.b();
        Intrinsics.g(bLConstraintLayout, "getRoot(...)");
        super(bLConstraintLayout);
        this.a = i02;
    }

    public final i0 f() {
        return this.a;
    }
}

