/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.version.update.dialog;

import android.os.Bundle;
import com.transsion.version.update.RemoteVersionInfo;
import com.transsion.version.update.dialog.UpdateDialog;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class UpdateDialog$a {
    private UpdateDialog$a() {
    }

    public /* synthetic */ UpdateDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final UpdateDialog a(RemoteVersionInfo remoteVersionInfo, boolean bl, Function1 function1) {
        String string2 = "remoteVersionInfo";
        Intrinsics.h(remoteVersionInfo, string2);
        Intrinsics.h(function1, "callback");
        UpdateDialog updateDialog = new UpdateDialog();
        Bundle bundle = new Bundle();
        bundle.putParcelable(string2, remoteVersionInfo);
        bundle.putBoolean("key_manual", bl);
        updateDialog.setArguments(bundle);
        updateDialog.u0(remoteVersionInfo, bl);
        updateDialog.t0(function1);
        return updateDialog;
    }
}

