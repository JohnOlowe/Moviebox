/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.shorttv.base.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.transsion.shorttv.base.dialog.BaseDialog;
import g4.a;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

public abstract class BaseViewBindingDialog
extends BaseDialog {
    private a b;

    public abstract Function3 l0();

    protected final a m0() {
        return this.b;
    }

    public View onCreateView(LayoutInflater object, ViewGroup viewGroup, Bundle object2) {
        Intrinsics.h(object, "inflater");
        object2 = this.l0();
        Boolean bl = Boolean.FALSE;
        this.b = object = (a)object2.invoke(object, viewGroup, bl);
        object = object != null ? object.getRoot() : null;
        return object;
    }
}

