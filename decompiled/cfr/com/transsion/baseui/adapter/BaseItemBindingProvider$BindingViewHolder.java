/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.adapter;

import android.view.View;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import g4.a;
import kotlin.jvm.internal.Intrinsics;

public final class BaseItemBindingProvider$BindingViewHolder
extends BaseViewHolder {
    private final a a;

    public BaseItemBindingProvider$BindingViewHolder(a a9) {
        Intrinsics.h(a9, "binding");
        View view = a9.getRoot();
        Intrinsics.g(view, "getRoot(...)");
        super(view);
        this.a = a9;
    }

    public final a f() {
        return this.a;
    }
}

