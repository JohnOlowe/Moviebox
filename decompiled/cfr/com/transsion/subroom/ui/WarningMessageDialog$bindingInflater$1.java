/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import au.c;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

final class WarningMessageDialog$bindingInflater$1
extends FunctionReferenceImpl
implements Function3 {
    public static final WarningMessageDialog$bindingInflater$1 INSTANCE;

    static {
        WarningMessageDialog$bindingInflater$1 warningMessageDialog$bindingInflater$1;
        INSTANCE = warningMessageDialog$bindingInflater$1 = new WarningMessageDialog$bindingInflater$1();
    }

    WarningMessageDialog$bindingInflater$1() {
        super(3, c.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/transsion/subroom/databinding/DialogWarningMessageBinding;", 0);
    }

    public final c invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean bl) {
        Intrinsics.h(layoutInflater, "p0");
        return c.c(layoutInflater, viewGroup, bl);
    }
}

