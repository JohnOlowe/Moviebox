/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.profile.dialog;

import android.os.Bundle;
import android.view.View;
import com.transsion.baseui.dialog.BaseViewBindingDialog;
import com.transsion.usercenter.R$style;
import com.transsion.usercenter.profile.dialog.ProfileCameraPermissionDialog$bindingInflater$1;
import com.transsion.usercenter.profile.dialog.e;
import com.transsion.usercenter.profile.dialog.f;
import fw.e0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

public final class ProfileCameraPermissionDialog
extends BaseViewBindingDialog {
    private Function1 d;

    public static /* synthetic */ void p0(ProfileCameraPermissionDialog profileCameraPermissionDialog, View view) {
        ProfileCameraPermissionDialog.s0(profileCameraPermissionDialog, view);
    }

    public static /* synthetic */ void q0(ProfileCameraPermissionDialog profileCameraPermissionDialog, View view) {
        ProfileCameraPermissionDialog.t0(profileCameraPermissionDialog, view);
    }

    private final void r0(View object) {
        View.OnClickListener onClickListener;
        object = (e0)this.o0();
        if (object != null && (object = ((e0)object).b) != null) {
            onClickListener = new e(this);
            ((View)object).setOnClickListener(onClickListener);
        }
        if ((object = (e0)this.o0()) != null && (object = ((e0)object).c) != null) {
            onClickListener = new f(this);
            ((View)object).setOnClickListener(onClickListener);
        }
    }

    private static final void s0(ProfileCameraPermissionDialog profileCameraPermissionDialog, View object) {
        object = profileCameraPermissionDialog.d;
        if (object != null) {
            Boolean bl = Boolean.FALSE;
            object.invoke(bl);
        }
        profileCameraPermissionDialog.dismissAllowingStateLoss();
    }

    private static final void t0(ProfileCameraPermissionDialog profileCameraPermissionDialog, View object) {
        object = profileCameraPermissionDialog.d;
        if (object != null) {
            Boolean bl = Boolean.TRUE;
            object.invoke(bl);
        }
        profileCameraPermissionDialog.dismissAllowingStateLoss();
    }

    public Function3 n0() {
        return ProfileCameraPermissionDialog$bindingInflater$1.INSTANCE;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int n8 = R$style.BaseDialogStyle;
        this.setStyle(0, n8);
    }

    public void onViewCreated(View view, Bundle bundle) {
        Intrinsics.h(view, "view");
        super.onViewCreated(view, bundle);
        this.r0(view);
    }

    public final void u0(Function1 function1) {
        Intrinsics.h(function1, "callback");
        this.d = function1;
    }
}

