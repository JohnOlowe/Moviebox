/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.transsion.baseui.dialog.BaseDialog;
import g4.a;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

public abstract class BaseViewBindingDialog
extends BaseDialog {
    private a c;

    public abstract Function3 n0();

    protected final a o0() {
        return this.c;
    }

    public View onCreateView(LayoutInflater object, ViewGroup viewGroup, Bundle object2) {
        Intrinsics.h(object, "inflater");
        object2 = this.n0();
        Boolean bl = Boolean.FALSE;
        this.c = object = (a)object2.invoke(object, viewGroup, bl);
        object = object != null ? object.getRoot() : null;
        return object;
    }
}

