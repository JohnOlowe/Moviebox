/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.ui.dialog;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ms.r;

final class ShortTvAlertDialog$bindingInflater$1
extends FunctionReferenceImpl
implements Function3 {
    public static final ShortTvAlertDialog$bindingInflater$1 INSTANCE;

    static {
        ShortTvAlertDialog$bindingInflater$1 shortTvAlertDialog$bindingInflater$1;
        INSTANCE = shortTvAlertDialog$bindingInflater$1 = new ShortTvAlertDialog$bindingInflater$1();
    }

    ShortTvAlertDialog$bindingInflater$1() {
        super(3, r.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/transsion/shorttv/databinding/ShortTvDialogAlertBinding;", 0);
    }

    public final r invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean bl) {
        Intrinsics.h(layoutInflater, "p0");
        return r.c(layoutInflater, viewGroup, bl);
    }
}

