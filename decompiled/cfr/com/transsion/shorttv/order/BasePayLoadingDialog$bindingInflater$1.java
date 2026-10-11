/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.order;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ms.a;

final class BasePayLoadingDialog$bindingInflater$1
extends FunctionReferenceImpl
implements Function3 {
    public static final BasePayLoadingDialog$bindingInflater$1 INSTANCE;

    static {
        BasePayLoadingDialog$bindingInflater$1 basePayLoadingDialog$bindingInflater$1;
        INSTANCE = basePayLoadingDialog$bindingInflater$1 = new BasePayLoadingDialog$bindingInflater$1();
    }

    BasePayLoadingDialog$bindingInflater$1() {
        super(3, a.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/transsion/shorttv/databinding/PayOrderIdDialogLoadingBinding;", 0);
    }

    public final a invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean bl) {
        Intrinsics.h(layoutInflater, "p0");
        return a.c(layoutInflater, viewGroup, bl);
    }
}

