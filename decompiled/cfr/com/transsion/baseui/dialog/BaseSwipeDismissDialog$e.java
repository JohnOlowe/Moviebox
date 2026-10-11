/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.dialog;

import android.view.MotionEvent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView$w;
import com.transsion.baseui.dialog.BaseSwipeDismissDialog;
import kotlin.jvm.internal.Intrinsics;

public final class BaseSwipeDismissDialog$e
extends RecyclerView$w {
    final /* synthetic */ BaseSwipeDismissDialog a;

    BaseSwipeDismissDialog$e(BaseSwipeDismissDialog baseSwipeDismissDialog) {
        this.a = baseSwipeDismissDialog;
    }

    public boolean b(RecyclerView object, MotionEvent motionEvent) {
        Intrinsics.h(object, "recyclerView");
        Intrinsics.h(motionEvent, "event");
        object = this.a;
        boolean bl = true;
        return BaseSwipeDismissDialog.z0((BaseSwipeDismissDialog)object, motionEvent, bl, false, bl);
    }
}

