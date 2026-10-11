/*
 * Decompiled with CFR 0.152.
 */
package com.transsion.baseui.widget;

import android.view.GestureDetector;
import android.view.MotionEvent;
import com.transsion.baseui.widget.f;
import com.transsion.baseui.widget.f$a;
import kotlin.jvm.internal.Intrinsics;

public final class f$b
implements GestureDetector.OnDoubleTapListener {
    final /* synthetic */ f a;

    f$b(f f9) {
        this.a = f9;
    }

    public boolean onDoubleTap(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
        f$a f$a = f.b(this.a);
        if (f$a != null) {
            f$a.onDoubleTap(motionEvent);
        }
        return false;
    }

    public boolean onDoubleTapEvent(MotionEvent motionEvent) {
        Intrinsics.h(motionEvent, "e");
        return false;
    }

    public boolean onSingleTapConfirmed(MotionEvent object) {
        String string2 = "e";
        Intrinsics.h(object, string2);
        object = f.b(this.a);
        if (object != null) {
            object.a();
        }
        return false;
    }
}

