/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.tv;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import gl.i;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

final class TvCountrySelectDialog$bindingInflater$1
extends FunctionReferenceImpl
implements Function3 {
    public static final TvCountrySelectDialog$bindingInflater$1 INSTANCE;

    static {
        TvCountrySelectDialog$bindingInflater$1 tvCountrySelectDialog$bindingInflater$1;
        INSTANCE = tvCountrySelectDialog$bindingInflater$1 = new TvCountrySelectDialog$bindingInflater$1();
    }

    TvCountrySelectDialog$bindingInflater$1() {
        super(3, i.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/transsion/home/databinding/DialogTvCountrySelectBinding;", 0);
    }

    public final i invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean bl) {
        Intrinsics.h(layoutInflater, "p0");
        return i.c(layoutInflater, viewGroup, bl);
    }
}

