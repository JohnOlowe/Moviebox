/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.web.share;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import ux.b;

final class ImageShareDialog$1
extends FunctionReferenceImpl
implements Function3 {
    public static final ImageShareDialog$1 INSTANCE;

    static {
        ImageShareDialog$1 imageShareDialog$1;
        INSTANCE = imageShareDialog$1 = new ImageShareDialog$1();
    }

    ImageShareDialog$1() {
        super(3, b.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/transsion/web/databinding/DialogImgeShareBinding;", 0);
    }

    public final b invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean bl) {
        Intrinsics.h(layoutInflater, "p0");
        return b.c(layoutInflater, viewGroup, bl);
    }
}

