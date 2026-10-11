/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.provider.BaseItemProvider;
import com.chad.library.adapter.base.viewholder.BaseViewHolder;
import com.transsion.baseui.adapter.BaseItemBindingProvider$BindingViewHolder;
import g4.a;
import kotlin.jvm.internal.Intrinsics;

public abstract class BaseItemBindingProvider
extends BaseItemProvider {
    public static final int f = 8;
    private final int e;

    public void b(BaseViewHolder baseViewHolder, Object object) {
        Intrinsics.h(baseViewHolder, "helper");
        Object object2 = baseViewHolder;
        object2 = ((BaseItemBindingProvider$BindingViewHolder)baseViewHolder).f();
        this.y((a)object2, baseViewHolder, object);
    }

    public final int m() {
        return this.e;
    }

    public BaseViewHolder r(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        Object object2 = LayoutInflater.from(((View)object).getContext());
        Intrinsics.e(object2);
        object = this.z((LayoutInflater)object2, (ViewGroup)object);
        object2 = new BaseItemBindingProvider$BindingViewHolder((a)object);
        return object2;
    }

    public abstract void y(a var1, BaseViewHolder var2, Object var3);

    public abstract a z(LayoutInflater var1, ViewGroup var2);
}

