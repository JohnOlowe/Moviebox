/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.ugcvideodetail.dialog;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import qv.k;

final class UGCImmVideoPlayListDialog$bindingInflater$1
extends FunctionReferenceImpl
implements Function3 {
    public static final UGCImmVideoPlayListDialog$bindingInflater$1 INSTANCE;

    static {
        UGCImmVideoPlayListDialog$bindingInflater$1 uGCImmVideoPlayListDialog$bindingInflater$1;
        INSTANCE = uGCImmVideoPlayListDialog$bindingInflater$1 = new UGCImmVideoPlayListDialog$bindingInflater$1();
    }

    UGCImmVideoPlayListDialog$bindingInflater$1() {
        super(3, k.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/transsion/ugcvideodetail/databinding/FragmentUgcVideoDetailPlayListTabBinding;", 0);
    }

    public final k invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean bl) {
        Intrinsics.h(layoutInflater, "p0");
        return k.d(layoutInflater, viewGroup, bl);
    }
}

