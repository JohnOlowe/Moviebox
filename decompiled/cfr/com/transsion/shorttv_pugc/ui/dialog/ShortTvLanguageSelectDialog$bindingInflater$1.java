/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv_pugc.ui.dialog;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ms.t;

final class ShortTvLanguageSelectDialog$bindingInflater$1
extends FunctionReferenceImpl
implements Function3 {
    public static final ShortTvLanguageSelectDialog$bindingInflater$1 INSTANCE;

    static {
        ShortTvLanguageSelectDialog$bindingInflater$1 shortTvLanguageSelectDialog$bindingInflater$1;
        INSTANCE = shortTvLanguageSelectDialog$bindingInflater$1 = new ShortTvLanguageSelectDialog$bindingInflater$1();
    }

    ShortTvLanguageSelectDialog$bindingInflater$1() {
        super(3, t.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/transsion/shorttv/databinding/ShortTvDialogLanguageListBinding;", 0);
    }

    public final t invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean bl) {
        Intrinsics.h(layoutInflater, "p0");
        return t.c(layoutInflater, viewGroup, bl);
    }
}

