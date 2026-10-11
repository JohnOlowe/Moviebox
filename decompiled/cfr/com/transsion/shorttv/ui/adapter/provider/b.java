/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.adapter.provider;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.shorttv.R$layout;
import kotlin.jvm.internal.Intrinsics;
import xs.a;

public final class b
extends BaseItemProvider {
    public int l() {
        return -1;
    }

    public int m() {
        return R$layout.layout_view_container;
    }

    public void y(BaseViewHolder baseViewHolder, a a9) {
        Intrinsics.h(baseViewHolder, "helper");
        Intrinsics.h(a9, "item");
    }
}

