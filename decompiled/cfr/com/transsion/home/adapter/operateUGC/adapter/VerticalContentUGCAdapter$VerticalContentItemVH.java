/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.adapter.operateUGC.adapter;

import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.noober.background.view.BLConstraintLayout;
import gl.k0;
import kotlin.jvm.internal.Intrinsics;

public final class VerticalContentUGCAdapter$VerticalContentItemVH
extends BaseViewHolder {
    private final k0 a;

    public VerticalContentUGCAdapter$VerticalContentItemVH(k0 k02) {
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

