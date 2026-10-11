/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.mbwidget.guide;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import tm.b;

final class AddWidgetDialog$1
extends FunctionReferenceImpl
implements Function3 {
    public static final AddWidgetDialog$1 INSTANCE;

    static {
        AddWidgetDialog$1 addWidgetDialog$1;
        INSTANCE = addWidgetDialog$1 = new AddWidgetDialog$1();
    }

    AddWidgetDialog$1() {
        super(3, b.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/transsion/mbwidget/databinding/DialogWidgetAddBinding;", 0);
    }

    public final b invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean bl) {
        Intrinsics.h(layoutInflater, "p0");
        return b.c(layoutInflater, viewGroup, bl);
    }
}

