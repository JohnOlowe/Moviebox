/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.base.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.transsion.shorttv_pugc.base.adapter.BaseBindingQuickAdapter$BindingHolder;
import g4.a;
import java.util.List;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public abstract class BaseBindingQuickAdapter
extends BaseQuickAdapter {
    public BaseBindingQuickAdapter() {
        this(null, 1, null);
    }

    public BaseBindingQuickAdapter(List list2) {
        super(0, list2);
    }

    public /* synthetic */ BaseBindingQuickAdapter(List list2, int n8, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n8 &= 1) != 0) {
            list2 = null;
        }
        this(list2);
    }

    protected void B1(BaseBindingQuickAdapter$BindingHolder object, Object object2) {
        Intrinsics.h(object, "holder");
        object = ((BaseBindingQuickAdapter$BindingHolder)object).f();
        this.F1((a)object, object2);
    }

    protected void C1(BaseBindingQuickAdapter$BindingHolder object, Object object2, List list2) {
        Intrinsics.h(object, "holder");
        Intrinsics.h(list2, "payloads");
        object = ((BaseBindingQuickAdapter$BindingHolder)object).f();
        this.G1((a)object, object2, list2);
    }

    protected BaseBindingQuickAdapter$BindingHolder D1(ViewGroup object, int n8) {
        Intrinsics.h(object, "parent");
        Object object2 = LayoutInflater.from(((View)object).getContext());
        Intrinsics.e(object2);
        object = this.E1((LayoutInflater)object2, (ViewGroup)object);
        object2 = new BaseBindingQuickAdapter$BindingHolder((a)object);
        return object2;
    }

    public abstract a E1(LayoutInflater var1, ViewGroup var2);

    public abstract void F1(a var1, Object var2);

    public void G1(a a9, Object object, List list2) {
        Intrinsics.h(a9, "binding");
        Intrinsics.h(list2, "payloads");
    }
}

