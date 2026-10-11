/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.laboratory;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import fw.z;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

final class LabLocationDialog$bindingInflater$1
extends FunctionReferenceImpl
implements Function3 {
    public static final LabLocationDialog$bindingInflater$1 INSTANCE;

    static {
        LabLocationDialog$bindingInflater$1 labLocationDialog$bindingInflater$1;
        INSTANCE = labLocationDialog$bindingInflater$1 = new LabLocationDialog$bindingInflater$1();
    }

    LabLocationDialog$bindingInflater$1() {
        super(3, z.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/transsion/usercenter/databinding/DialogLabLocationBinding;", 0);
    }

    public final z invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean bl) {
        Intrinsics.h(layoutInflater, "p0");
        return z.c(layoutInflater, viewGroup, bl);
    }
}

