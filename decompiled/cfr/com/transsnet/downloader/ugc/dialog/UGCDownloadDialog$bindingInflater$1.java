/*
 * Decompiled with CFR 0.152.
 */
package com.transsnet.downloader.ugc.dialog;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import py.c1;

final class UGCDownloadDialog$bindingInflater$1
extends FunctionReferenceImpl
implements Function3 {
    public static final UGCDownloadDialog$bindingInflater$1 INSTANCE;

    static {
        UGCDownloadDialog$bindingInflater$1 uGCDownloadDialog$bindingInflater$1;
        INSTANCE = uGCDownloadDialog$bindingInflater$1 = new UGCDownloadDialog$bindingInflater$1();
    }

    UGCDownloadDialog$bindingInflater$1() {
        super(3, c1.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/transsnet/downloader/databinding/UgcDialogDownloadPageBinding;", 0);
    }

    public final c1 invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean bl) {
        Intrinsics.h(layoutInflater, "p0");
        return c1.c(layoutInflater, viewGroup, bl);
    }
}

