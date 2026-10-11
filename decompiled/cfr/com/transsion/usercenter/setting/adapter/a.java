/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.setting.adapter;

import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.usercenter.R$layout;
import kotlin.jvm.internal.Intrinsics;

public final class a
extends BaseItemProvider {
    private final int e;
    private final int f;

    public a() {
        int n8;
        this.e = 1;
        this.f = n8 = R$layout.dialog_locale_language_item_auto;
    }

    public int l() {
        return this.e;
    }

    public int m() {
        return this.f;
    }

    public void y(BaseViewHolder baseViewHolder, vw.a a9) {
        Intrinsics.h(baseViewHolder, "holder");
        Intrinsics.h(a9, "item");
    }
}

