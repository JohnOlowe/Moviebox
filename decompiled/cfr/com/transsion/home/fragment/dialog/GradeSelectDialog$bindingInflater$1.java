/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.home.fragment.dialog;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import gl.g;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

final class GradeSelectDialog$bindingInflater$1
extends FunctionReferenceImpl
implements Function3 {
    public static final GradeSelectDialog$bindingInflater$1 INSTANCE;

    static {
        GradeSelectDialog$bindingInflater$1 gradeSelectDialog$bindingInflater$1;
        INSTANCE = gradeSelectDialog$bindingInflater$1 = new GradeSelectDialog$bindingInflater$1();
    }

    GradeSelectDialog$bindingInflater$1() {
        super(3, g.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/transsion/home/databinding/DialogGradeSelectBinding;", 0);
    }

    public final g invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean bl) {
        Intrinsics.h(layoutInflater, "p0");
        return g.c(layoutInflater, viewGroup, bl);
    }
}

