/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.publish.adapter;

import androidx.constraintlayout.widget.ConstraintLayout;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import hp.j;
import kotlin.jvm.internal.Intrinsics;

public final class SelectLocationAdapter$SelectLocationItemVH
extends BaseViewHolder {
    private final j a;

    public SelectLocationAdapter$SelectLocationItemVH(j j8) {
        Intrinsics.h(j8, "viewBinding");
        ConstraintLayout constraintLayout = j8.b();
        Intrinsics.g(constraintLayout, "getRoot(...)");
        super(constraintLayout);
        this.a = j8;
    }

    public final j f() {
        return this.a;
    }
}

