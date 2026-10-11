package com.transsion.usercenter.profile.dialog;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import fw.e0;
import kotlin.Metadata;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
/* compiled from: source */
/* synthetic */ class ProfileCameraPermissionDialog$bindingInflater$1 extends FunctionReferenceImpl implements Function3<LayoutInflater, ViewGroup, Boolean, e0> {
    public static final ProfileCameraPermissionDialog$bindingInflater$1 INSTANCE = new ProfileCameraPermissionDialog$bindingInflater$1();

    ProfileCameraPermissionDialog$bindingInflater$1() {
        super(3, e0.class, "inflate", "inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)Lcom/transsion/usercenter/databinding/DialogProfileCameraPermissionBinding;", 0);
    }

    public final e0 invoke(LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z10) {
        Intrinsics.h(layoutInflater, "p0");
        return e0.c(layoutInflater, viewGroup, z10);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((LayoutInflater) obj, (ViewGroup) obj2, ((Boolean) obj3).booleanValue());
    }
}
