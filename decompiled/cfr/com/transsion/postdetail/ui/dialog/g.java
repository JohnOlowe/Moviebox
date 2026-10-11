/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.postdetail.ui.dialog;

import android.view.MotionEvent;
import android.view.View;
import com.transsion.postdetail.ui.dialog.h;
import kotlin.jvm.internal.Ref$FloatRef;

public final class g
implements View.OnTouchListener {
    public final /* synthetic */ Ref$FloatRef a;
    public final /* synthetic */ View b;
    public final /* synthetic */ float c;
    public final /* synthetic */ h d;

    public /* synthetic */ g(Ref$FloatRef ref$FloatRef, View view, float f9, h h9) {
        this.a = ref$FloatRef;
        this.b = view;
        this.c = f9;
        this.d = h9;
    }

    public final boolean onTouch(View view, MotionEvent motionEvent) {
        Ref$FloatRef ref$FloatRef = this.a;
        View view2 = this.b;
        float f9 = this.c;
        h h9 = this.d;
        return h.f(ref$FloatRef, view2, f9, h9, view, motionEvent);
    }
}

