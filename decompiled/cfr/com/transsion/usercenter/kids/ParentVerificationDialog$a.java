/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.usercenter.kids;

import android.os.Bundle;
import com.transsion.usercenter.kids.ParentVerificationDialog;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

public final class ParentVerificationDialog$a {
    private ParentVerificationDialog$a() {
    }

    public /* synthetic */ ParentVerificationDialog$a(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public final ParentVerificationDialog a(String string2) {
        Intrinsics.h(string2, "kidsId");
        ParentVerificationDialog parentVerificationDialog = new ParentVerificationDialog();
        Bundle bundle = new Bundle();
        bundle.putString("arg_kids_id", string2);
        parentVerificationDialog.setArguments(bundle);
        return parentVerificationDialog;
    }
}

