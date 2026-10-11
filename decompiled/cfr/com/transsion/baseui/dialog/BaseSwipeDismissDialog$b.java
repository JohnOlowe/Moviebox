/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.dialog;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.transsion.baseui.dialog.BaseSwipeDismissDialog;
import com.transsion.baseui.dialog.BaseSwipeDismissDialog$a;
import kotlin.jvm.internal.Intrinsics;

final class BaseSwipeDismissDialog$b
extends GestureDetector.SimpleOnGestureListener {
    final /* synthetic */ BaseSwipeDismissDialog a;

    public BaseSwipeDismissDialog$b(BaseSwipeDismissDialog baseSwipeDismissDialog) {
        this.a = baseSwipeDismissDialog;
    }

    public boolean onFling(MotionEvent object, MotionEvent motionEvent, float f9, float f10) {
        float f11;
        float f12;
        Intrinsics.h(motionEvent, "e2");
        object = this.a;
        int n8 = BaseSwipeDismissDialog.A0((BaseSwipeDismissDialog)object);
        if (n8 != 0 && (n8 = (f12 = f10 - (f11 = ((BaseSwipeDismissDialog$a)(object = this.a.X0())).d())) == 0.0f ? 0 : (f12 > 0.0f ? 1 : -1)) > 0) {
            BaseSwipeDismissDialog.x0(this.a);
            return true;
        }
        return false;
    }
}

