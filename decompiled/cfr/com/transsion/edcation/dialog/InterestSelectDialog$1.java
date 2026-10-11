/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.edcation.dialog;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import vk.a;

final class InterestSelectDialog$1
extends FunctionReferenceImpl
implements Function3 {
    public static final InterestSelectDialog$1 INSTANCE;

    static {
        InterestSelectDialog$1 interestSelectDialog$1;
        INSTANCE = interestSelectDialog$1 = new InterestSelectDialog$1();
    }

    InterestSelectDialog$1() {
        super(3, a.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/transsion/edcation/databinding/DialogInterestSelectBinding;", 0);
    }

    public final a invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean bl) {
        Intrinsics.h(layoutInflater, "p0");
        return a.c(layoutInflater, viewGroup, bl);
    }
}

