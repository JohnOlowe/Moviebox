/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.provider;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.noober.background.view.BLConstraintLayout;
import gl.k0;
import kotlin.jvm.internal.Intrinsics;

public final class RoomUGCProvider$PostAdapter$PostItemProvider$PostItemVH
extends BaseViewHolder {
    private final k0 a;

    public RoomUGCProvider$PostAdapter$PostItemProvider$PostItemVH(k0 k02) {
        Intrinsics.h(k02, "viewBinding");
        BLConstraintLayout bLConstraintLayout = k02.b();
        Intrinsics.g(bLConstraintLayout, "getRoot(...)");
        super(bLConstraintLayout);
        this.a = k02;
    }

    public final k0 f() {
        return this.a;
    }
}

