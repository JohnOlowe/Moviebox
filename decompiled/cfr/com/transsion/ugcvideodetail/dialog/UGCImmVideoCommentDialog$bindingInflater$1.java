/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.dialog;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import qv.b;

final class UGCImmVideoCommentDialog$bindingInflater$1
extends FunctionReferenceImpl
implements Function3 {
    public static final UGCImmVideoCommentDialog$bindingInflater$1 INSTANCE;

    static {
        UGCImmVideoCommentDialog$bindingInflater$1 uGCImmVideoCommentDialog$bindingInflater$1;
        INSTANCE = uGCImmVideoCommentDialog$bindingInflater$1 = new UGCImmVideoCommentDialog$bindingInflater$1();
    }

    UGCImmVideoCommentDialog$bindingInflater$1() {
        super(3, b.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/transsion/ugcvideodetail/databinding/DialogUgcImmVideoCommentBinding;", 0);
    }

    public final b invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean bl) {
        Intrinsics.h(layoutInflater, "p0");
        return b.c(layoutInflater, viewGroup, bl);
    }
}

