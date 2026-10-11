/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.subroom.ui;

import android.os.Bundle;
import com.transsion.subroom.ui.WarningMessageDialog;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class WarningMessageDialog$a {
    private WarningMessageDialog$a() {
    }

    public /* synthetic */ WarningMessageDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final WarningMessageDialog a(String string2, String string3) {
        String string4 = "message";
        Intrinsics.h(string2, string4);
        String string5 = "reason";
        Intrinsics.h(string3, string5);
        WarningMessageDialog warningMessageDialog = new WarningMessageDialog();
        Bundle bundle = new Bundle();
        bundle.putString(string4, string2);
        bundle.putString(string5, string3);
        warningMessageDialog.setArguments(bundle);
        return warningMessageDialog;
    }
}

