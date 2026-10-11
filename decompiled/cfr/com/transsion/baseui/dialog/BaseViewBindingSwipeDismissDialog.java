/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.dialog;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.transsion.baseui.dialog.BaseSwipeDismissDialog;
import g4.a;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

public abstract class BaseViewBindingSwipeDismissDialog
extends BaseSwipeDismissDialog {
    private a o;

    public View onCreateView(LayoutInflater object, ViewGroup viewGroup, Bundle object2) {
        Intrinsics.h(object, "inflater");
        object2 = this.t1();
        Boolean bl = Boolean.FALSE;
        this.o = object = (a)object2.invoke(object, viewGroup, bl);
        object = object != null ? object.getRoot() : null;
        return object;
    }

    public void onDestroyView() {
        this.o = null;
        super.onDestroyView();
    }

    public abstract Function3 t1();
}

