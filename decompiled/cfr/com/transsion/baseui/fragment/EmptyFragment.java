/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.fragment;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import bk.a;
import com.transsion.baseui.fragment.BaseFragment;
import kotlin.jvm.internal.Intrinsics;

public final class EmptyFragment
extends BaseFragment {
    public a a0(LayoutInflater object) {
        Intrinsics.h(object, "inflater");
        object = a.c((LayoutInflater)object);
        Intrinsics.g(object, "inflate(...)");
        return object;
    }

    public void initView(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
    }

    public void lazyLoadData() {
    }
}

