/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.dialog;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import fw.e0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

final class ProfileCameraPermissionDialog$bindingInflater$1
extends FunctionReferenceImpl
implements Function3 {
    public static final ProfileCameraPermissionDialog$bindingInflater$1 INSTANCE;

    static {
        ProfileCameraPermissionDialog$bindingInflater$1 profileCameraPermissionDialog$bindingInflater$1;
        INSTANCE = profileCameraPermissionDialog$bindingInflater$1 = new ProfileCameraPermissionDialog$bindingInflater$1();
    }

    ProfileCameraPermissionDialog$bindingInflater$1() {
        super(3, e0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/transsion/usercenter/databinding/DialogProfileCameraPermissionBinding;", 0);
    }

    public final e0 invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean bl) {
        Intrinsics.h(layoutInflater, "p0");
        return e0.c(layoutInflater, viewGroup, bl);
    }
}

