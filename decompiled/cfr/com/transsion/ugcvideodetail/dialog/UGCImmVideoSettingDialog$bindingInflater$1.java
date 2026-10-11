/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.dialog;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import qv.c;

final class UGCImmVideoSettingDialog$bindingInflater$1
extends FunctionReferenceImpl
implements Function3 {
    public static final UGCImmVideoSettingDialog$bindingInflater$1 INSTANCE;

    static {
        UGCImmVideoSettingDialog$bindingInflater$1 uGCImmVideoSettingDialog$bindingInflater$1;
        INSTANCE = uGCImmVideoSettingDialog$bindingInflater$1 = new UGCImmVideoSettingDialog$bindingInflater$1();
    }

    UGCImmVideoSettingDialog$bindingInflater$1() {
        super(3, c.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/transsion/ugcvideodetail/databinding/DialogUgcImmVideoSettingBinding;", 0);
    }

    public final c invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean bl) {
        Intrinsics.h(layoutInflater, "p0");
        return c.c(layoutInflater, viewGroup, bl);
    }
}

