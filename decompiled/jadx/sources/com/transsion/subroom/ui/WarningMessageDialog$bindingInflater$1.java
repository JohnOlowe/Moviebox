package com.transsion.subroom.ui;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import au.c;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
/* synthetic */ class WarningMessageDialog$bindingInflater$1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, c> {
    public static final WarningMessageDialog$bindingInflater$1 INSTANCE = new WarningMessageDialog$bindingInflater$1();

    WarningMessageDialog$bindingInflater$1() {
        super(3, c.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/transsion/subroom/databinding/DialogWarningMessageBinding;", 0);
    }

    public final c invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        Intrinsics.h(layoutInflater, "p0");
        return c.c(layoutInflater, viewGroup, z10);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
    }
}
